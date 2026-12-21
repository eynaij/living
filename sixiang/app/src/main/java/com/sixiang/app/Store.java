package com.sixiang.app;

import android.content.Context;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

public final class Store {
    public static final String LABEL_PUSH = "推进";
    public static final String LABEL_BELONG = "属于";

    private final Context context;
    private final File file;
    private final AppData data = new AppData();
    private long idSeq = 0L;

    public Store(Context context) {
        this.context = context.getApplicationContext();
        this.file = new File(this.context.getFilesDir(), "sixiang_data.json");
    }

    public List<TaskItem> tasks() {
        return data.tasks;
    }

    public List<Goal> goals() {
        return data.goals;
    }

    public List<LinkItem> links() {
        return data.links;
    }

    public void load() {
        if (!file.exists()) {
            seed();
            save();
            return;
        }
        try {
            String raw = readAll(file);
            JSONObject root = new JSONObject(raw);
            data.tasks.clear();
            data.goals.clear();
            data.links.clear();
            JSONArray ta = root.optJSONArray("tasks");
            if (ta != null) {
                for (int i = 0; i < ta.length(); i++) {
                    JSONObject o = ta.optJSONObject(i);
                    if (o != null) {
                        TaskItem t = TaskItem.fromJson(o);
                        if (!t.title.isEmpty()) {
                            data.tasks.add(t);
                        }
                    }
                }
            }
            JSONArray ga = root.optJSONArray("goals");
            if (ga != null) {
                for (int i = 0; i < ga.length(); i++) {
                    JSONObject o = ga.optJSONObject(i);
                    if (o != null) {
                        Goal g = Goal.fromJson(o);
                        if (!g.title.isEmpty()) {
                            data.goals.add(g);
                        }
                    }
                }
            }
            JSONArray la = root.optJSONArray("links");
            if (la != null) {
                for (int i = 0; i < la.length(); i++) {
                    JSONObject o = la.optJSONObject(i);
                    if (o != null) {
                        LinkItem l = LinkItem.fromJson(o);
                        if (nodeExists(l.fromId) && nodeExists(l.toId) && !l.fromId.equals(l.toId)) {
                            data.links.add(l);
                        }
                    }
                }
            }
        } catch (Exception e) {
            data.tasks.clear();
            data.goals.clear();
            data.links.clear();
            seed();
            save();
        }
    }

    private JSONObject toJson() throws Exception {
        JSONObject root = new JSONObject();
        root.put("version", 1);
        JSONArray ta = new JSONArray();
        for (TaskItem t : data.tasks) {
            ta.put(t.toJson());
        }
        JSONArray ga = new JSONArray();
        for (Goal g : data.goals) {
            ga.put(g.toJson());
        }
        JSONArray la = new JSONArray();
        for (LinkItem l : data.links) {
            la.put(l.toJson());
        }
        root.put("tasks", ta);
        root.put("goals", ga);
        root.put("links", la);
        return root;
    }

    public String exportData() {
        try {
            return toJson().toString(2);
        } catch (Exception e) {
            return "{}";
        }
    }

    public void save() {
        try {
            byte[] bytes = toJson().toString(2).getBytes(StandardCharsets.UTF_8);
            FileOutputStream out = new FileOutputStream(file);
            try {
                out.write(bytes);
                out.flush();
            } finally {
                out.close();
            }
        } catch (Exception ignored) {
            // 存储失败时保留内存数据，下次变更会再次尝试写入。
        }
    }

    private String readAll(File f) throws Exception {
        FileInputStream in = new FileInputStream(f);
        try {
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            byte[] buf = new byte[4096];
            int n;
            while ((n = in.read(buf)) != -1) {
                bos.write(buf, 0, n);
            }
            return new String(bos.toByteArray(), StandardCharsets.UTF_8);
        } finally {
            in.close();
        }
    }

    public String newId() {
        idSeq++;
        return UUID.randomUUID().toString().replace("-", "").substring(0, 10) + idSeq;
    }

    public boolean nodeExists(String id) {
        return findTask(id) != null || findGoal(id) != null;
    }

    public TaskItem findTask(String id) {
        if (id == null) {
            return null;
        }
        for (TaskItem t : data.tasks) {
            if (id.equals(t.id)) {
                return t;
            }
        }
        return null;
    }

    public Goal findGoal(String id) {
        if (id == null) {
            return null;
        }
        for (Goal g : data.goals) {
            if (id.equals(g.id)) {
                return g;
            }
        }
        return null;
    }

    public String titleOf(String id) {
        TaskItem t = findTask(id);
        if (t != null) {
            return t.title;
        }
        Goal g = findGoal(id);
        return g != null ? g.title : "";
    }

    public String kindOf(String id) {
        if (findTask(id) != null) {
            return "task";
        }
        Goal g = findGoal(id);
        if (g != null) {
            return g.type == Goal.LONG ? "long" : "short";
        }
        return "";
    }

    public List<LinkItem> linksOf(String nodeId) {
        List<LinkItem> result = new ArrayList<>();
        for (LinkItem l : data.links) {
            if (l.fromId.equals(nodeId) || l.toId.equals(nodeId)) {
                result.add(l);
            }
        }
        return result;
    }

    public List<Goal> goalsLinkedToTask(String taskId) {
        List<Goal> result = new ArrayList<>();
        for (LinkItem l : data.links) {
            if (l.fromId.equals(taskId) && LABEL_PUSH.equals(l.label)) {
                Goal g = findGoal(l.toId);
                if (g != null && !result.contains(g)) {
                    result.add(g);
                }
            }
        }
        return result;
    }

    public String parentGoalOf(String goalId) {
        for (LinkItem l : data.links) {
            if (l.fromId.equals(goalId) && LABEL_BELONG.equals(l.label)) {
                Goal g = findGoal(l.toId);
                if (g != null && g.type == Goal.LONG) {
                    return g.id;
                }
            }
        }
        return "";
    }

    public void addTask(TaskItem t) {
        if (t.id == null || t.id.isEmpty()) {
            t.id = newId();
        }
        if (t.createdAt == 0L) {
            t.createdAt = System.currentTimeMillis();
        }
        data.tasks.add(t);
        save();
    }

    public void updateTask(TaskItem t) {
        save();
    }

    public void toggleTask(TaskItem t) {
        t.done = !t.done;
        t.completedAt = t.done ? System.currentTimeMillis() : 0L;
        save();
    }

    public void deleteTask(String taskId) {
        data.tasks.removeIf(t -> taskId.equals(t.id));
        removeLinksTouching(taskId);
        save();
    }

    public void addGoal(Goal g) {
        if (g.id == null || g.id.isEmpty()) {
            g.id = newId();
        }
        if (g.createdAt == 0L) {
            g.createdAt = System.currentTimeMillis();
        }
        data.goals.add(g);
        save();
    }

    public void updateGoal(Goal g) {
        save();
    }

    public void deleteGoal(String goalId) {
        data.goals.removeIf(g -> goalId.equals(g.id));
        removeLinksTouching(goalId);
        save();
    }

    public boolean recordProgress(Goal g, double delta, String note) {
        double next = g.current + delta;
        if (next < 0) {
            next = 0;
        }
        double actual = next - g.current;
        if (Math.abs(actual) < 1e-9) {
            return false;
        }
        g.current = next;
        ProgressLog log = new ProgressLog();
        log.id = newId();
        log.delta = actual;
        log.after = next;
        log.note = note == null ? "" : note.trim();
        log.time = System.currentTimeMillis();
        g.logs.add(log);
        save();
        return true;
    }

    public boolean addLink(String fromId, String toId, String label) {
        if (fromId == null || toId == null || fromId.equals(toId)) {
            return false;
        }
        if (!nodeExists(fromId) || !nodeExists(toId)) {
            return false;
        }
        String clean = label == null ? "" : label.trim();
        if (clean.isEmpty()) {
            clean = "关联";
        }
        for (LinkItem l : data.links) {
            if (l.fromId.equals(fromId) && l.toId.equals(toId) && l.label.equals(clean)) {
                return false;
            }
        }
        LinkItem link = new LinkItem();
        link.id = newId();
        link.fromId = fromId;
        link.toId = toId;
        link.label = clean;
        link.createdAt = System.currentTimeMillis();
        data.links.add(link);
        save();
        return true;
    }

    public void deleteLink(String linkId) {
        data.links.removeIf(l -> linkId.equals(l.id));
        save();
    }

    private void removeLinksTouching(String nodeId) {
        data.links.removeIf(l -> nodeId.equals(l.fromId) || nodeId.equals(l.toId));
    }

    public void setTaskGoals(String taskId, Set<String> goalIds) {
        Set<String> keep = new HashSet<>();
        Iterator<LinkItem> it = data.links.iterator();
        while (it.hasNext()) {
            LinkItem l = it.next();
            if (l.fromId.equals(taskId) && LABEL_PUSH.equals(l.label)) {
                if (goalIds.contains(l.toId)) {
                    keep.add(l.toId);
                } else {
                    it.remove();
                }
            }
        }
        for (String gid : goalIds) {
            if (keep.contains(gid) || !nodeExists(gid) || gid.equals(taskId)) {
                continue;
            }
            LinkItem link = new LinkItem();
            link.id = newId();
            link.fromId = taskId;
            link.toId = gid;
            link.label = LABEL_PUSH;
            link.createdAt = System.currentTimeMillis();
            data.links.add(link);
        }
        save();
    }

    public void clearBelongLinksTargeting(String goalId) {
        data.links.removeIf(l -> LABEL_BELONG.equals(l.label) && goalId.equals(l.toId));
        save();
    }

    public void setGoalParent(String goalId, String parentId) {
        Iterator<LinkItem> it = data.links.iterator();
        while (it.hasNext()) {
            LinkItem l = it.next();
            if (l.fromId.equals(goalId) && LABEL_BELONG.equals(l.label)) {
                it.remove();
            }
        }
        if (parentId != null && !parentId.isEmpty() && !parentId.equals(goalId)) {
            Goal parent = findGoal(parentId);
            if (parent != null && parent.type == Goal.LONG) {
                LinkItem link = new LinkItem();
                link.id = newId();
                link.fromId = goalId;
                link.toId = parentId;
                link.label = LABEL_BELONG;
                link.createdAt = System.currentTimeMillis();
                data.links.add(link);
            }
        }
        save();
    }

    public static String dateAfterDays(int days) {
        Calendar c = Calendar.getInstance();
        c.add(Calendar.DAY_OF_YEAR, days);
        return new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(c.getTime());
    }

    private void seed() {
        long now = System.currentTimeMillis();
        long day = 24L * 60 * 60 * 1000L;

        Goal g1 = new Goal();
        g1.id = newId();
        g1.title = "考研上岸";
        g1.desc = "专业课与公共课全面达标，把大目标拆成每一天的小步。";
        g1.type = Goal.LONG;
        g1.target = 20;
        g1.current = 6;
        g1.unit = "章";
        g1.deadline = dateAfterDays(360);
        g1.createdAt = now - 20 * day;
        addSeedLog(g1, 2, 2, "英语长难句专项练习", now - 5 * day, newId());
        addSeedLog(g1, 4, 6, "完成高数第一章梳理", now - 2 * day, newId());

        Goal g2 = new Goal();
        g2.id = newId();
        g2.title = "保持健康体魄";
        g2.desc = "规律运动与作息，为长期目标提供稳定精力。";
        g2.type = Goal.LONG;
        g2.target = 100;
        g2.current = 18;
        g2.unit = "次";
        g2.deadline = dateAfterDays(180);
        g2.createdAt = now - 15 * day;
        addSeedLog(g2, 3, 18, "本周完成三次 5 公里", now - 1 * day, newId());

        Goal g3 = new Goal();
        g3.id = newId();
        g3.title = "本月完成高数一轮";
        g3.desc = "覆盖极限、导数、积分三大板块。";
        g3.type = Goal.SHORT;
        g3.target = 12;
        g3.current = 4;
        g3.unit = "章";
        g3.deadline = dateAfterDays(11);
        g3.createdAt = now - 8 * day;
        addSeedLog(g3, 1, 4, "极限章节刷题完成", now - 1 * day, newId());

        Goal g4 = new Goal();
        g4.id = newId();
        g4.title = "每周跑步三次";
        g4.desc = "每次不少于 3 公里，重在坚持。";
        g4.type = Goal.SHORT;
        g4.target = 12;
        g4.current = 5;
        g4.unit = "次";
        g4.deadline = dateAfterDays(42);
        g4.createdAt = now - 6 * day;
        addSeedLog(g4, 1, 5, "晨跑 4 公里", now - 2 * day, newId());

        data.goals.add(g1);
        data.goals.add(g2);
        data.goals.add(g3);
        data.goals.add(g4);

        TaskItem t1 = seedTask("整理本周复习错题", "重点复盘高数错题与英语阅读", 0, dateAfterDays(1), false, now - 2 * day, newId());
        TaskItem t2 = seedTask("提交课程论文初稿", "先完成框架与前三节", 0, dateAfterDays(0), false, now - 3 * day, newId());
        TaskItem t3 = seedTask("每天背 50 个单词", "", 1, dateAfterDays(7), false, now - 4 * day, newId());
        TaskItem t4 = seedTask("预约年度体检", "", 1, dateAfterDays(14), false, now - 5 * day, newId());
        TaskItem t5 = seedTask("回复社团报名消息", "", 2, dateAfterDays(1), false, now - 1 * day, newId());
        TaskItem t6 = seedTask("整理手机相册", "有空再处理", 3, "", false, now - 6 * day, newId());
        TaskItem t7 = seedTask("买考研真题", "", 1, "", true, now - 7 * day, newId());
        t7.completedAt = now - 3 * day;
        data.tasks.add(t1);
        data.tasks.add(t2);
        data.tasks.add(t3);
        data.tasks.add(t4);
        data.tasks.add(t5);
        data.tasks.add(t6);
        data.tasks.add(t7);

        addSeedLink(g3.id, g1.id, LABEL_BELONG, now);
        addSeedLink(g4.id, g2.id, LABEL_BELONG, now);
        addSeedLink(g4.id, g1.id, "支撑", now);
        addSeedLink(t1.id, g1.id, LABEL_PUSH, now);
        addSeedLink(t3.id, g1.id, LABEL_PUSH, now);
        addSeedLink(t4.id, g2.id, LABEL_PUSH, now);
        addSeedLink(t7.id, g1.id, LABEL_PUSH, now);
    }

    private void addSeedLog(Goal g, double delta, double after, String note, long time, String id) {
        ProgressLog l = new ProgressLog();
        l.id = id;
        l.delta = delta;
        l.after = after;
        l.note = note;
        l.time = time;
        g.logs.add(l);
    }

    private TaskItem seedTask(String title, String note, int quadrant, String due, boolean done, long created, String id) {
        TaskItem t = new TaskItem();
        t.id = id;
        t.title = title;
        t.note = note;
        t.quadrant = quadrant;
        t.dueDate = due;
        t.done = done;
        t.createdAt = created;
        return t;
    }

    private void addSeedLink(String from, String to, String label, long time) {
        LinkItem l = new LinkItem();
        l.id = newId();
        l.fromId = from;
        l.toId = to;
        l.label = label;
        l.createdAt = time;
        data.links.add(l);
    }
}
