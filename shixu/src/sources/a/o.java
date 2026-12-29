package a;

import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.shixu.MainActivity;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-790666a31611a70fe615b3a441ad78ab7f23fec2fb671a8723b9882d6283de30 */
/* loaded from: /workspace/shixu/apk/classes.dex */
public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17a = 1;
    public final /* synthetic */ MainActivity b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ View e;

    public /* synthetic */ o(a0 a0Var, c0 c0Var, EditText editText, MainActivity mainActivity) {
        this.c = a0Var;
        this.d = c0Var;
        this.e = editText;
        this.b = mainActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f17a) {
            case 0:
                MainActivity mainActivity = this.b;
                ArrayList arrayList = (ArrayList) this.c;
                AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) this.d;
                Spinner spinner = (Spinner) this.e;
                int i = MainActivity.k;
                if (arrayList.isEmpty()) {
                    d0.q(mainActivity, "请先创建一个目标");
                    return;
                }
                String trim = autoCompleteTextView.getText().toString().trim();
                if (trim.isEmpty()) {
                    autoCompleteTextView.setError("请填写正在做的事情");
                    return;
                }
                String str = ((z) arrayList.get(spinner.getSelectedItemPosition())).f28a;
                w wVar = new w();
                wVar.f25a = trim;
                wVar.b = str;
                long currentTimeMillis = System.currentTimeMillis();
                wVar.c = currentTimeMillis;
                wVar.e = currentTimeMillis;
                wVar.f = true;
                mainActivity.f29a.j(wVar);
                mainActivity.b();
                return;
            default:
                a0 a0Var = (a0) this.c;
                c0 c0Var = (c0) this.d;
                EditText editText = (EditText) this.e;
                MainActivity mainActivity2 = this.b;
                String str2 = c0Var.f;
                String trim2 = editText.getText().toString().trim();
                synchronized (a0Var) {
                    try {
                        JSONObject optJSONObject = a0Var.b.optJSONObject("reviews");
                        if (optJSONObject == null) {
                            optJSONObject = new JSONObject();
                        }
                        if (trim2 == null) {
                            trim2 = "";
                        }
                        optJSONObject.put(str2, trim2);
                        a0Var.b.put("reviews", optJSONObject);
                        a0Var.i();
                    } catch (JSONException unused) {
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                d0.q(mainActivity2, "本期复盘已保存");
                return;
        }
    }

    public /* synthetic */ o(MainActivity mainActivity, ArrayList arrayList, AutoCompleteTextView autoCompleteTextView, Spinner spinner) {
        this.b = mainActivity;
        this.c = arrayList;
        this.d = autoCompleteTextView;
        this.e = spinner;
    }
}
