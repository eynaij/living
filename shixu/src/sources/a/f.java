package a;

import android.app.AlertDialog;
import android.content.DialogInterface;
import com.shixu.MainActivity;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-790666a31611a70fe615b3a441ad78ab7f23fec2fb671a8723b9882d6283de30 */
/* loaded from: /workspace/shixu/apk/classes.dex */
public final /* synthetic */ class f implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9a;
    public final /* synthetic */ MainActivity b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f(MainActivity mainActivity, Object obj, int i) {
        this.f9a = i;
        this.b = mainActivity;
        this.c = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f9a) {
            case 0:
                MainActivity mainActivity = this.b;
                y yVar = (y) this.c;
                new AlertDialog.Builder(mainActivity).setTitle("删除这条记录？").setMessage("“" + yVar.b + "”的 " + d0.j(yVar.e) + " 将被移除。").setNegativeButton("取消", (DialogInterface.OnClickListener) null).setPositiveButton("删除", new f(mainActivity, yVar, 1)).show();
                return;
            case 1:
                MainActivity mainActivity2 = this.b;
                y yVar2 = (y) this.c;
                a0 a0Var = mainActivity2.f29a;
                String str = yVar2.f27a;
                synchronized (a0Var) {
                    try {
                        JSONArray optJSONArray = a0Var.b.optJSONArray("entries");
                        if (optJSONArray != null) {
                            JSONArray jSONArray = new JSONArray();
                            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                                JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                                if (optJSONObject == null || !str.equals(optJSONObject.optString("id"))) {
                                    jSONArray.put(optJSONObject);
                                }
                            }
                            try {
                                a0Var.b.put("entries", jSONArray);
                                a0Var.i();
                            } catch (JSONException unused) {
                            }
                        }
                    } finally {
                    }
                }
                mainActivity2.b();
                d0.q(mainActivity2, "记录已删除");
                return;
            default:
                MainActivity mainActivity3 = this.b;
                z zVar = (z) this.c;
                a0 a0Var2 = mainActivity3.f29a;
                String str2 = zVar.f28a;
                synchronized (a0Var2) {
                    if (!a0Var2.g(str2)) {
                        w a2 = a0Var2.a();
                        if (a2 == null || !str2.equals(a2.b)) {
                            JSONArray optJSONArray2 = a0Var2.b.optJSONArray("goals");
                            if (optJSONArray2 != null) {
                                JSONArray jSONArray2 = new JSONArray();
                                for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                                    JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i3);
                                    if (optJSONObject2 == null || !str2.equals(optJSONObject2.optString("id"))) {
                                        jSONArray2.put(optJSONObject2);
                                    }
                                }
                                try {
                                    a0Var2.b.put("goals", jSONArray2);
                                    a0Var2.i();
                                } catch (JSONException unused2) {
                                }
                            }
                        }
                    }
                    d0.q(mainActivity3, "该目标正在使用，无法删除");
                }
                mainActivity3.b();
                return;
        }
    }
}
