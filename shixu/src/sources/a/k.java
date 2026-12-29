package a;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import com.shixu.MainActivity;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.Locale;

/* compiled from: r8-map-id-790666a31611a70fe615b3a441ad78ab7f23fec2fb671a8723b9882d6283de30 */
/* loaded from: /workspace/shixu/apk/classes.dex */
public final /* synthetic */ class k implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ k(KeyEvent.Callback callback, int i) {
        this.f13a = i;
        this.b = callback;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f13a;
        KeyEvent.Callback callback = this.b;
        switch (i) {
            case 0:
                MainActivity mainActivity = (MainActivity) callback;
                int i2 = MainActivity.k;
                mainActivity.getClass();
                j.c(mainActivity, null);
                break;
            case 1:
                final MainActivity mainActivity2 = (MainActivity) callback;
                int i3 = MainActivity.k;
                new AlertDialog.Builder(mainActivity2).setTitle("放弃本次计时？").setMessage("本次经过的时间将不会保存。").setNegativeButton("继续记录", (DialogInterface.OnClickListener) null).setPositiveButton("放弃", new DialogInterface.OnClickListener() { // from class: a.l
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i4) {
                        MainActivity mainActivity3 = MainActivity.this;
                        mainActivity3.f29a.j(null);
                        mainActivity3.b();
                    }
                }).show();
                break;
            case 2:
                MainActivity mainActivity3 = (MainActivity) callback;
                int i4 = MainActivity.k;
                mainActivity3.getClass();
                j.b(mainActivity3, null);
                break;
            case 3:
                MainActivity mainActivity4 = (MainActivity) callback;
                w a2 = mainActivity4.f29a.a();
                if (a2 != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (a2.f) {
                        a2.d = a2.a(currentTimeMillis);
                        a2.f = false;
                    } else {
                        a2.e = currentTimeMillis;
                        a2.f = true;
                    }
                    mainActivity4.f29a.j(a2);
                    mainActivity4.b();
                    break;
                }
                break;
            case 4:
                MainActivity mainActivity5 = (MainActivity) callback;
                w a3 = mainActivity5.f29a.a();
                if (a3 != null) {
                    long a4 = a3.a(System.currentTimeMillis());
                    if (a4 >= 1000) {
                        y yVar = new y();
                        yVar.b = a3.f25a;
                        yVar.c = a3.b;
                        yVar.d = a3.c;
                        yVar.e = a4;
                        mainActivity5.f29a.k(yVar);
                        mainActivity5.f29a.j(null);
                        d0.q(mainActivity5, "已保存 " + d0.j(a4));
                        mainActivity5.b();
                        break;
                    } else {
                        d0.q(mainActivity5, "记录不足 1 秒，请稍后再保存");
                        break;
                    }
                }
                break;
            case 5:
                MainActivity mainActivity6 = (MainActivity) callback;
                mainActivity6.c = LocalDate.now();
                mainActivity6.b();
                break;
            case 6:
                MainActivity mainActivity7 = (MainActivity) callback;
                mainActivity7.getClass();
                Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
                intent.addCategory("android.intent.category.OPENABLE");
                intent.setType("application/json");
                intent.putExtra("android.intent.extra.TITLE", "shixu-backup-" + new SimpleDateFormat("yyyyMMdd-HHmm", Locale.CHINA).format(new Date()) + ".json");
                try {
                    mainActivity7.startActivityForResult(intent, 4101);
                    break;
                } catch (Exception unused) {
                    d0.q(mainActivity7, "无法打开文件选择器");
                    return;
                }
            default:
                u uVar = (u) callback;
                int i5 = MainActivity.k;
                uVar.g = null;
                uVar.d();
                uVar.e();
                break;
        }
    }
}
