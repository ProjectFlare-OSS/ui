package com.hanks.htextview.evaporate;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import defpackage.d20;
import defpackage.fv;
import defpackage.gj;
import defpackage.gx0;
import defpackage.hx0;
import defpackage.md1;
import defpackage.nm4;
import defpackage.wg;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class EvaporateTextView extends md1 {
    public final hx0 a;

    public EvaporateTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        hx0 hx0Var = new hx0();
        hx0Var.f = new ArrayList();
        hx0Var.g = new ArrayList();
        hx0Var.j = 0.0f;
        hx0Var.k = 300.0f;
        hx0Var.l = 20;
        hx0Var.n = new ArrayList();
        this.a = hx0Var;
        hx0Var.e = this;
        hx0Var.b = "";
        hx0Var.a = getText();
        hx0Var.h = 1.0f;
        hx0Var.c = new TextPaint(1);
        hx0Var.d = new TextPaint(hx0Var.c);
        hx0Var.e.getViewTreeObserver().addOnGlobalLayoutListener(new gj(4, hx0Var));
        hx0Var.a();
        ValueAnimator valueAnimator = new ValueAnimator();
        hx0Var.p = valueAnimator;
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        hx0Var.p.addListener(new gx0());
        hx0Var.p.addUpdateListener(new fv(3, hx0Var));
        hx0Var.o = (long) ((15.0f * ((hx0Var.a.length() <= 0 ? 1 : r6) - 1)) + 300.0f);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        String str;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3;
        hx0 hx0Var = this.a;
        ArrayList arrayList3 = hx0Var.n;
        ArrayList arrayList4 = hx0Var.g;
        ArrayList arrayList5 = hx0Var.f;
        int i4 = hx0Var.l;
        float f = hx0Var.k;
        float lineLeft = hx0Var.e.getLayout().getLineLeft(0);
        float baseline = hx0Var.e.getBaseline();
        float fFloatValue = hx0Var.j;
        float fFloatValue2 = lineLeft;
        int i5 = 0;
        for (int iMax = Math.max(hx0Var.a.length(), hx0Var.b.length()); i5 < iMax; iMax = i) {
            if (i5 < hx0Var.b.length()) {
                float f2 = fFloatValue;
                float length = (hx0Var.h * hx0Var.o) / (((f / i4) * (hx0Var.a.length() - 1)) + f);
                hx0Var.d.setTextSize(hx0Var.i);
                int size = arrayList3.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        i3 = -1;
                        break;
                    }
                    Object obj = arrayList3.get(i6);
                    i6++;
                    d20 d20Var = (d20) obj;
                    if (d20Var.a == i5) {
                        i3 = d20Var.b;
                        break;
                    }
                }
                TextPaint textPaint = hx0Var.d;
                if (i3 != -1) {
                    textPaint.setAlpha(255);
                    float f3 = length * 2.0f;
                    float f4 = f3 <= 1.0f ? f3 : 1.0f;
                    float fFloatValue3 = hx0Var.j;
                    float fFloatValue4 = lineLeft;
                    for (int i7 = 0; i7 < i3; i7++) {
                        fFloatValue4 = ((Float) arrayList5.get(i7)).floatValue() + fFloatValue4;
                    }
                    for (int i8 = 0; i8 < i5; i8++) {
                        fFloatValue3 += ((Float) arrayList4.get(i8)).floatValue();
                    }
                    str = "";
                    i = iMax;
                    canvas.drawText(hx0Var.b.charAt(i5) + "", 0, 1, nm4.d(fFloatValue4, fFloatValue3, f4, fFloatValue3), baseline, (Paint) hx0Var.d);
                    i2 = i5;
                } else {
                    i = iMax;
                    i2 = i5;
                    str = "";
                    textPaint.setAlpha((int) ((1.0f - length) * 255.0f));
                    canvas.drawText(hx0Var.b.charAt(i2) + str, 0, 1, ((((Float) arrayList4.get(i2)).floatValue() - hx0Var.d.measureText(hx0Var.b.charAt(i2) + str)) / 2.0f) + f2, baseline - (length * hx0Var.m), (Paint) hx0Var.d);
                }
                fFloatValue = ((Float) arrayList4.get(i2)).floatValue() + f2;
            } else {
                i = iMax;
                i2 = i5;
                str = "";
            }
            if (i2 < hx0Var.a.length()) {
                int size2 = arrayList3.size();
                int i9 = 0;
                while (true) {
                    if (i9 < size2) {
                        Object obj2 = arrayList3.get(i9);
                        i9++;
                        if (((d20) obj2).b == i2) {
                            arrayList = arrayList3;
                            arrayList2 = arrayList4;
                            break;
                        }
                    } else {
                        float f5 = i4;
                        int i10 = (int) (((hx0Var.h * hx0Var.o) - ((i2 * f) / f5)) * (255.0f / f));
                        int i11 = i10 <= 255 ? i10 : 255;
                        if (i11 < 0) {
                            i11 = 0;
                        }
                        hx0Var.c.setAlpha(i11);
                        hx0Var.c.setTextSize(hx0Var.i);
                        arrayList = arrayList3;
                        arrayList2 = arrayList4;
                        float length2 = (hx0Var.h * hx0Var.o) / (((f / f5) * (hx0Var.a.length() - 1)) + f);
                        float f6 = hx0Var.m;
                        canvas.drawText(hx0Var.a.charAt(i2) + str, 0, 1, ((((Float) arrayList5.get(i2)).floatValue() - hx0Var.c.measureText(hx0Var.a.charAt(i2) + str)) / 2.0f) + fFloatValue2, (f6 + baseline) - (length2 * f6), (Paint) hx0Var.c);
                    }
                }
                fFloatValue2 = ((Float) arrayList5.get(i2)).floatValue() + fFloatValue2;
            } else {
                arrayList = arrayList3;
                arrayList2 = arrayList4;
            }
            i5 = i2 + 1;
            arrayList3 = arrayList;
            arrayList4 = arrayList2;
        }
    }

    @Override // defpackage.md1
    public void setAnimationListener(wg wgVar) {
        this.a.getClass();
    }

    @Override // defpackage.md1
    public void setProgress(float f) {
        hx0 hx0Var = this.a;
        hx0Var.h = f;
        hx0Var.e.invalidate();
    }

    public EvaporateTextView(Context context) {
        this(context, null);
    }

    public EvaporateTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
