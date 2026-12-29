package a;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-790666a31611a70fe615b3a441ad78ab7f23fec2fb671a8723b9882d6283de30 */
/* loaded from: /workspace/shixu/apk/classes.dex */
public final class a0 {
    public static a0 c;

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f1a;
    public final JSONObject b;

    public a0(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("shixu_local_data", 0);
        this.f1a = sharedPreferences;
        try {
            this.b = new JSONObject(sharedPreferences.getString("data", "{}"));
        } catch (JSONException unused) {
            this.b = new JSONObject();
        }
        if (this.b.has("goals")) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            this.b = jSONObject;
            jSONObject.put("goals", new JSONArray());
            this.b.put("entries", new JSONArray());
            this.b.put("reviews", new JSONObject());
            l(d("growth", "自我成长", "#6C5CE7", 420L, "阅读学习", "课程精进", "复盘思考"));
            l(d("career", "事业突破", "#2D9CDB", 2100L, "深度工作", "项目推进", "沟通协作"));
            l(d("health", "健康活力", "#20B486", 300L, "运动锻炼", "规律作息", "健康饮食"));
            l(d("relationship", "关系陪伴", "#F2994A", 420L, "家人陪伴", "朋友相聚", "亲密关系"));
            l(d("life", "生活美学", "#E56B6F", 180L, "整理居所", "兴趣创作", "放松娱乐"));
            i();
        } catch (JSONException unused2) {
        }
    }

    public static z d(String str, String str2, String str3, long j, String... strArr) {
        z zVar = new z();
        zVar.f28a = str;
        zVar.b = str2;
        zVar.c = Color.parseColor(str3);
        zVar.d = j;
        Collections.addAll(zVar.e, strArr);
        return zVar;
    }

    public static long h(y yVar, long j, long j2) {
        return Math.max(0L, Math.min(j2, Math.max(0L, yVar.e) + yVar.d) - Math.max(j, yVar.d));
    }

    public final synchronized w a() {
        JSONObject optJSONObject = this.b.optJSONObject("active");
        if (optJSONObject == null) {
            return null;
        }
        w wVar = new w();
        wVar.f25a = optJSONObject.optString("title");
        wVar.b = optJSONObject.optString("goalId");
        wVar.c = optJSONObject.optLong("startedAt");
        wVar.d = optJSONObject.optLong("accumulated");
        wVar.e = optJSONObject.optLong("resumedAt");
        wVar.f = optJSONObject.optBoolean("running", true);
        return wVar;
    }

    public final synchronized ArrayList b() {
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray optJSONArray = this.b.optJSONArray("entries");
            if (optJSONArray == null) {
                return arrayList;
            }
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    y yVar = new y();
                    yVar.f27a = optJSONObject.optString("id");
                    yVar.b = optJSONObject.optString("title");
                    yVar.c = optJSONObject.optString("goalId");
                    yVar.d = optJSONObject.optLong("start");
                    yVar.e = optJSONObject.optLong("duration");
                    yVar.f = optJSONObject.optString("note", "");
                    arrayList.add(yVar);
                }
            }
            Collections.sort(arrayList, new v(1));
            return arrayList;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized ArrayList c(long j, long j2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ArrayList b = b();
        int size = b.size();
        int i = 0;
        while (i < size) {
            Object obj = b.get(i);
            i++;
            y yVar = (y) obj;
            long j3 = yVar.d;
            if (j3 >= j && j3 < j2) {
                arrayList.add(yVar);
            }
        }
        return arrayList;
    }

    public final synchronized z e(String str) {
        ArrayList f = f();
        int size = f.size();
        int i = 0;
        while (i < size) {
            Object obj = f.get(i);
            i++;
            z zVar = (z) obj;
            if (zVar.f28a.equals(str)) {
                return zVar;
            }
        }
        return null;
    }

    public final synchronized ArrayList f() {
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray optJSONArray = this.b.optJSONArray("goals");
            if (optJSONArray == null) {
                return arrayList;
            }
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    z zVar = new z();
                    zVar.f28a = optJSONObject.optString("id");
                    zVar.b = optJSONObject.optString("name");
                    zVar.c = optJSONObject.optInt("color", Color.parseColor("#176B5B"));
                    zVar.d = optJSONObject.optLong("target", 0L);
                    JSONArray optJSONArray2 = optJSONObject.optJSONArray("activities");
                    if (optJSONArray2 != null) {
                        for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                            String trim = optJSONArray2.optString(i2).trim();
                            if (!trim.isEmpty()) {
                                zVar.e.add(trim);
                            }
                        }
                    }
                    arrayList.add(zVar);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean g(String str) {
        ArrayList b = b();
        int size = b.size();
        int i = 0;
        while (i < size) {
            Object obj = b.get(i);
            i++;
            if (str.equals(((y) obj).c)) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        this.f1a.edit().putString("data", this.b.toString()).apply();
    }

    public final synchronized void j(w wVar) {
        try {
            if (wVar == null) {
                this.b.remove("active");
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("title", wVar.f25a);
                jSONObject.put("goalId", wVar.b);
                jSONObject.put("startedAt", wVar.c);
                jSONObject.put("accumulated", wVar.d);
                jSONObject.put("resumedAt", wVar.e);
                jSONObject.put("running", wVar.f);
                this.b.put("active", jSONObject);
            }
            i();
        } catch (JSONException unused) {
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023 A[Catch: all -> 0x000c, JSONException -> 0x0091, TryCatch #2 {JSONException -> 0x0091, all -> 0x000c, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x0019, B:10:0x0023, B:11:0x002f, B:14:0x005f, B:15:0x0063, B:17:0x0069, B:19:0x006f, B:22:0x007d, B:30:0x0088, B:33:0x000f), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0069 A[Catch: all -> 0x000c, JSONException -> 0x0091, TryCatch #2 {JSONException -> 0x0091, all -> 0x000c, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x0019, B:10:0x0023, B:11:0x002f, B:14:0x005f, B:15:0x0063, B:17:0x0069, B:19:0x006f, B:22:0x007d, B:30:0x0088, B:33:0x000f), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void k(a.y r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.lang.String r0 = r7.f27a     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            if (r0 == 0) goto Lf
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            if (r0 == 0) goto L19
            goto Lf
        Lc:
            r7 = move-exception
            goto L8f
        Lf:
            java.util.UUID r0 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            r7.f27a = r0     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
        L19:
            org.json.JSONObject r0 = r6.b     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            java.lang.String r1 = "entries"
            org.json.JSONArray r0 = r0.optJSONArray(r1)     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            if (r0 != 0) goto L2f
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            r0.<init>()     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            org.json.JSONObject r1 = r6.b     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            java.lang.String r2 = "entries"
            r1.put(r2, r0)     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
        L2f:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            r1.<init>()     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            java.lang.String r2 = "id"
            java.lang.String r3 = r7.f27a     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            r1.put(r2, r3)     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            java.lang.String r2 = "title"
            java.lang.String r3 = r7.b     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            r1.put(r2, r3)     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            java.lang.String r2 = "goalId"
            java.lang.String r3 = r7.c     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            r1.put(r2, r3)     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            java.lang.String r2 = "start"
            long r3 = r7.d     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            r1.put(r2, r3)     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            java.lang.String r2 = "duration"
            long r3 = r7.e     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            r1.put(r2, r3)     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            java.lang.String r2 = "note"
            java.lang.String r3 = r7.f     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            if (r3 != 0) goto L5f
            java.lang.String r3 = ""
        L5f:
            r1.put(r2, r3)     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            r2 = 0
        L63:
            int r3 = r0.length()     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            if (r2 >= r3) goto L88
            org.json.JSONObject r3 = r0.optJSONObject(r2)     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            if (r3 == 0) goto L85
            java.lang.String r4 = r7.f27a     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            java.lang.String r5 = "id"
            java.lang.String r3 = r3.optString(r5)     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            boolean r3 = r4.equals(r3)     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            if (r3 == 0) goto L85
            r0.put(r2, r1)     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            r6.i()     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            monitor-exit(r6)
            return
        L85:
            int r2 = r2 + 1
            goto L63
        L88:
            r0.put(r1)     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            r6.i()     // Catch: java.lang.Throwable -> Lc org.json.JSONException -> L91
            goto L91
        L8f:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lc
            throw r7
        L91:
            monitor-exit(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a.a0.k(a.y):void");
    }

    public final void l(z zVar) {
        try {
            JSONArray optJSONArray = this.b.optJSONArray("goals");
            if (optJSONArray == null) {
                optJSONArray = new JSONArray();
                this.b.put("goals", optJSONArray);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", zVar.f28a);
            jSONObject.put("name", zVar.b);
            jSONObject.put("color", zVar.c);
            jSONObject.put("target", zVar.d);
            jSONObject.put("activities", new JSONArray((Collection) zVar.e));
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null && zVar.f28a.equals(optJSONObject.optString("id"))) {
                    optJSONArray.put(i, jSONObject);
                    return;
                }
            }
            optJSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
    }

    public final synchronized long m(long j, long j2) {
        long j3;
        ArrayList b = b();
        int size = b.size();
        j3 = 0;
        int i = 0;
        while (i < size) {
            Object obj = b.get(i);
            i++;
            j3 += h((y) obj, j, j2);
        }
        return j3;
    }

    public final synchronized long n(String str, long j, long j2) {
        long j3;
        ArrayList b = b();
        int size = b.size();
        j3 = 0;
        int i = 0;
        while (i < size) {
            Object obj = b.get(i);
            i++;
            y yVar = (y) obj;
            if (str.equals(yVar.c)) {
                j3 += h(yVar, j, j2);
            }
        }
        return j3;
    }
}
