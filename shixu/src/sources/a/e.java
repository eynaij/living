package a;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.view.View;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.TimePicker;
import com.shixu.MainActivity;
import java.io.Serializable;
import java.util.Calendar;

/* compiled from: r8-map-id-790666a31611a70fe615b3a441ad78ab7f23fec2fb671a8723b9882d6283de30 */
/* loaded from: /workspace/shixu/apk/classes.dex */
public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8a = 1;
    public final /* synthetic */ MainActivity b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e(MainActivity mainActivity, String str, z zVar) {
        this.b = mainActivity;
        this.c = str;
        this.d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f8a;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                final long[] jArr = (long[]) obj2;
                final TextView textView = (TextView) obj;
                final Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(jArr[0]);
                final MainActivity mainActivity = this.b;
                new DatePickerDialog(mainActivity, new DatePickerDialog.OnDateSetListener() { // from class: a.h
                    @Override // android.app.DatePickerDialog.OnDateSetListener
                    public final void onDateSet(DatePicker datePicker, int i2, int i3, int i4) {
                        final Calendar calendar2 = Calendar.getInstance();
                        final long[] jArr2 = jArr;
                        calendar2.setTimeInMillis(jArr2[0]);
                        calendar2.set(i2, i3, i4);
                        final TextView textView2 = textView;
                        TimePickerDialog.OnTimeSetListener onTimeSetListener = new TimePickerDialog.OnTimeSetListener() { // from class: a.i
                            @Override // android.app.TimePickerDialog.OnTimeSetListener
                            public final void onTimeSet(TimePicker timePicker, int i5, int i6) {
                                Calendar calendar3 = calendar2;
                                calendar3.set(11, i5);
                                calendar3.set(12, i6);
                                calendar3.set(13, 0);
                                calendar3.set(14, 0);
                                long timeInMillis = calendar3.getTimeInMillis();
                                jArr2[0] = timeInMillis;
                                textView2.setText(d0.h(timeInMillis));
                            }
                        };
                        Calendar calendar3 = calendar;
                        new TimePickerDialog(mainActivity, onTimeSetListener, calendar3.get(11), calendar3.get(12), true).show();
                    }
                }, calendar.get(1), calendar.get(2), calendar.get(5)).show();
                break;
            default:
                int i2 = MainActivity.k;
                String str = ((z) obj).f28a;
                w wVar = new w();
                wVar.f25a = (String) obj2;
                wVar.b = str;
                long currentTimeMillis = System.currentTimeMillis();
                wVar.c = currentTimeMillis;
                wVar.e = currentTimeMillis;
                wVar.f = true;
                MainActivity mainActivity2 = this.b;
                mainActivity2.f29a.j(wVar);
                mainActivity2.b();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ e(long[] jArr, MainActivity mainActivity, TextView textView) {
        this.c = jArr;
        this.b = mainActivity;
        this.d = textView;
    }
}
