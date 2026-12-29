package a;

import android.R;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import com.shixu.MainActivity;
import java.util.ArrayList;

/* compiled from: r8-map-id-790666a31611a70fe615b3a441ad78ab7f23fec2fb671a8723b9882d6283de30 */
/* loaded from: /workspace/shixu/apk/classes.dex */
public final class q implements AdapterView.OnItemSelectedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f19a;
    public final /* synthetic */ AutoCompleteTextView b;
    public final /* synthetic */ MainActivity c;

    public q(MainActivity mainActivity, ArrayList arrayList, AutoCompleteTextView autoCompleteTextView) {
        this.c = mainActivity;
        this.f19a = arrayList;
        this.b = autoCompleteTextView;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        ArrayList arrayList;
        if (this.f19a.isEmpty()) {
            return;
        }
        MainActivity mainActivity = this.c;
        a0 a0Var = mainActivity.f29a;
        String str = ((z) this.f19a.get(i)).f28a;
        synchronized (a0Var) {
            try {
                arrayList = new ArrayList();
                z e = a0Var.e(str);
                int i2 = 0;
                if (e != null) {
                    ArrayList arrayList2 = e.e;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        String str2 = (String) obj;
                        if (!arrayList.contains(str2)) {
                            arrayList.add(str2);
                        }
                    }
                }
                ArrayList b = a0Var.b();
                int size2 = b.size();
                while (i2 < size2) {
                    Object obj2 = b.get(i2);
                    i2++;
                    y yVar = (y) obj2;
                    if (str.equals(yVar.c) && !arrayList.contains(yVar.b)) {
                        arrayList.add(yVar.b);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.b.setAdapter(new ArrayAdapter(mainActivity, R.layout.simple_dropdown_item_1line, arrayList));
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
