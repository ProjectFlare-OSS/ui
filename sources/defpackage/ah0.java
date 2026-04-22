package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ah0 extends AppCompatTextView implements ni1 {
    public String h;
    public String i;
    public ForegroundColorSpan j;
    public ForegroundColorSpan k;
    public final RelativeSizeSpan l;

    public ah0(Context context) {
        super(context, null, 0);
        this.h = "";
        this.i = "";
        this.j = new ForegroundColorSpan(0);
        this.k = new ForegroundColorSpan(0);
        this.l = new RelativeSizeSpan(0.7f);
        setGravity(17);
        setTextSize(13.0f);
    }

    public static void g(ah0 ah0Var, String str, String str2, int i) {
        if ((i & 1) != 0) {
            str = ah0Var.h;
        }
        if ((i & 2) != 0) {
            str2 = ah0Var.i;
        }
        boolean z = (i & 4) == 0;
        ah0Var.getClass();
        str.getClass();
        str2.getClass();
        if (str.equals(ah0Var.h) && str2.equals(ah0Var.i) && !z) {
            return;
        }
        ah0Var.h = str;
        ah0Var.i = str2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString(ah0Var.h);
        spannableString.setSpan(ah0Var.j, 0, ah0Var.h.length(), 0);
        spannableStringBuilder.append((CharSequence) spannableString);
        String strConcat = " /".concat(str2);
        int length = strConcat.length();
        SpannableString spannableString2 = new SpannableString(strConcat);
        spannableString2.setSpan(ah0Var.k, 0, length, 0);
        spannableString2.setSpan(ah0Var.l, 0, length, 0);
        spannableStringBuilder.append((CharSequence) spannableString2);
        ah0Var.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
    }

    @Override // defpackage.ni1
    public int getItemParamsHeight() {
        Context context = getContext();
        return nm4.f(context, 28, context);
    }

    @Override // defpackage.ni1
    public void setAccentColor(int i) {
        this.j = new ForegroundColorSpan(i);
        this.k = new ForegroundColorSpan(Build.VERSION.SDK_INT >= 26 ? Color.argb(0.6f, Color.red(i) / 255.0f, Color.green(i) / 255.0f, Color.blue(i) / 255.0f) : Color.argb(153, Color.red(i), Color.green(i), Color.blue(i)));
        g(this, null, null, 3);
    }
}
