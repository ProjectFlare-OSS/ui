package com.tombayley.volumepanel.service.ui.views;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import defpackage.pl0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WindowsPhoneValueMaxTitleView extends AppCompatTextView {
    public String h;
    public String i;
    public String j;
    public ForegroundColorSpan k;
    public ForegroundColorSpan l;
    public final RelativeSizeSpan m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowsPhoneValueMaxTitleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = new ForegroundColorSpan(0);
        this.l = new ForegroundColorSpan(0);
        this.m = new RelativeSizeSpan(0.6f);
        setGravity(8388611);
        setTextSize(24.0f);
    }

    public static void g(WindowsPhoneValueMaxTitleView windowsPhoneValueMaxTitleView, String str, String str2, String str3, int i) {
        if ((i & 1) != 0) {
            str = windowsPhoneValueMaxTitleView.h;
        }
        if ((i & 2) != 0) {
            str2 = windowsPhoneValueMaxTitleView.i;
        }
        if ((i & 4) != 0) {
            str3 = windowsPhoneValueMaxTitleView.j;
        }
        boolean z = (i & 8) == 0;
        windowsPhoneValueMaxTitleView.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        if (str.equals(windowsPhoneValueMaxTitleView.h) && str2.equals(windowsPhoneValueMaxTitleView.i) && str3.equals(windowsPhoneValueMaxTitleView.j) && !z) {
            return;
        }
        windowsPhoneValueMaxTitleView.h = str;
        windowsPhoneValueMaxTitleView.i = str2;
        windowsPhoneValueMaxTitleView.j = str3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString(windowsPhoneValueMaxTitleView.h);
        spannableString.setSpan(windowsPhoneValueMaxTitleView.k, 0, windowsPhoneValueMaxTitleView.h.length(), 0);
        spannableStringBuilder.append((CharSequence) spannableString);
        String str4 = " /" + windowsPhoneValueMaxTitleView.i + "    " + windowsPhoneValueMaxTitleView.j;
        int length = str4.length();
        SpannableString spannableString2 = new SpannableString(str4);
        spannableString2.setSpan(windowsPhoneValueMaxTitleView.l, 0, length, 0);
        spannableString2.setSpan(windowsPhoneValueMaxTitleView.m, 0, length, 0);
        spannableStringBuilder.append((CharSequence) spannableString2);
        windowsPhoneValueMaxTitleView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WindowsPhoneValueMaxTitleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WindowsPhoneValueMaxTitleView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ WindowsPhoneValueMaxTitleView(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
