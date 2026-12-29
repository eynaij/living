package a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.shixu.MainActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* compiled from: r8-map-id-790666a31611a70fe615b3a441ad78ab7f23fec2fb671a8723b9882d6283de30 */
/* loaded from: /workspace/shixu/apk/classes.dex */
public abstract class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final int f7a = Color.parseColor("#F5F6F2");
    public static final int b = Color.parseColor("#17352F");
    public static final int c = Color.parseColor("#788680");
    public static final int d = Color.parseColor("#176B5B");
    public static final int e = Color.parseColor("#E5F1EC");
    public static final int f = Color.parseColor("#E8ECE8");
    public static final int g = Color.parseColor("#F2B84B");

    public static void a(LinearLayout linearLayout, View view, int i, int i2, int i3, int i4, int i5, int i6) {
        if (i2 >= 0) {
            i2 = i(linearLayout.getContext(), i2);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i2);
        layoutParams.setMargins(i(linearLayout.getContext(), i3), i(linearLayout.getContext(), i4), i(linearLayout.getContext(), i5), i(linearLayout.getContext(), i6));
        linearLayout.addView(view, layoutParams);
    }

    public static TextView b(Context context, String str, float f2, int i) {
        TextView p = p(context, str, f2, i);
        p.setTypeface(Typeface.create("sans-serif", 1));
        return p;
    }

    public static TextView c(MainActivity mainActivity, String str, int i, int i2) {
        TextView b2 = b(mainActivity, str, 15.0f, i2);
        b2.setGravity(17);
        b2.setMinHeight(i(mainActivity, 48.0f));
        b2.setPadding(i(mainActivity, 18.0f), 0, i(mainActivity, 18.0f), 0);
        b2.setBackground(new RippleDrawable(ColorStateList.valueOf(587202559), m(i, 14.0f, mainActivity), null));
        b2.setClickable(true);
        b2.setFocusable(true);
        return b2;
    }

    public static LinearLayout d(MainActivity mainActivity) {
        LinearLayout g2 = g(mainActivity);
        int i = i(mainActivity, 18.0f);
        g2.setPadding(i, i, i, i);
        g2.setBackground(m(-1, 20.0f, mainActivity));
        g2.setElevation(i(mainActivity, 1.0f));
        return g2;
    }

    public static TextView e(MainActivity mainActivity, String str, int i) {
        TextView p = p(mainActivity, str, 12.0f, i);
        p.setGravity(17);
        p.setSingleLine(true);
        p.setPadding(i(mainActivity, 11.0f), i(mainActivity, 7.0f), i(mainActivity, 11.0f), i(mainActivity, 7.0f));
        p.setBackground(m(r(i, 0.1f), 30.0f, mainActivity));
        return p;
    }

    public static String f(long j) {
        long max = Math.max(0L, j / 1000);
        return String.format(Locale.US, "%02d:%02d:%02d", Long.valueOf(max / 3600), Long.valueOf((max / 60) % 60), Long.valueOf(max % 60));
    }

    public static LinearLayout g(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        return linearLayout;
    }

    public static String h(long j) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.CHINA).format(new Date(j));
    }

    public static int i(Context context, float f2) {
        return Math.round(f2 * context.getResources().getDisplayMetrics().density);
    }

    public static String j(long j) {
        long j2 = j / 60000;
        if (j2 <= 0) {
            return j > 0 ? "不足1分钟" : "0分钟";
        }
        long j3 = j2 / 60;
        long j4 = j2 % 60;
        if (j3 == 0) {
            return j4 + "分钟";
        }
        if (j4 == 0) {
            return j3 + "小时";
        }
        return j3 + "小时" + j4 + "分";
    }

    public static EditText k(MainActivity mainActivity, String str) {
        EditText editText = new EditText(mainActivity);
        editText.setTextSize(15.0f);
        editText.setTextColor(b);
        editText.setHintTextColor(Color.parseColor("#9AA59F"));
        editText.setHint(str);
        editText.setSingleLine(true);
        editText.setPadding(i(mainActivity, 14.0f), 0, i(mainActivity, 14.0f), 0);
        editText.setBackground(m(Color.parseColor("#F4F6F3"), 12.0f, mainActivity));
        editText.setMinHeight(i(mainActivity, 50.0f));
        return editText;
    }

    public static EditText l(MainActivity mainActivity, String str) {
        EditText k = k(mainActivity, str);
        k.setSingleLine(false);
        k.setMinLines(4);
        k.setMaxLines(8);
        k.setGravity(8388659);
        k.setPadding(i(mainActivity, 14.0f), i(mainActivity, 14.0f), i(mainActivity, 14.0f), i(mainActivity, 14.0f));
        k.setInputType(131073);
        return k;
    }

    public static GradientDrawable m(int i, float f2, Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(i(context, f2));
        return gradientDrawable;
    }

    public static LinearLayout n(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        return linearLayout;
    }

    public static String o(long j) {
        long j2 = j / 60000;
        if (j2 >= 60) {
            return String.format(Locale.CHINA, "%.1f小时", Double.valueOf(j2 / 60.0d));
        }
        return j2 + "分钟";
    }

    public static TextView p(Context context, String str, float f2, int i) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(f2);
        textView.setTextColor(i);
        textView.setGravity(16);
        textView.setLineSpacing(0.0f, 1.12f);
        return textView;
    }

    public static void q(Context context, String str) {
        Toast.makeText(context, str, 0).show();
    }

    public static int r(int i, float f2) {
        return Color.argb(Math.round(f2 * 255.0f), Color.red(i), Color.green(i), Color.blue(i));
    }
}
