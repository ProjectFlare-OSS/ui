package com.like;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import defpackage.c10;
import defpackage.cf1;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class DotsView extends View {
    public static final c10 s = new c10(Float.class, "dotsProgress", 7);
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public final Paint[] g;
    public int h;
    public int i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public final ArgbEvaluator r;

    public DotsView(Context context) {
        super(context);
        this.a = -16121;
        this.b = -26624;
        this.c = -43230;
        this.d = -769226;
        this.e = 0;
        this.f = 0;
        this.g = new Paint[4];
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0.0f;
        this.q = 0.0f;
        this.r = new ArgbEvaluator();
        a();
    }

    public final void a() {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.g;
            if (i >= paintArr.length) {
                return;
            }
            paintArr[i] = new Paint();
            paintArr[i].setStyle(Paint.Style.FILL);
            paintArr[i].setAntiAlias(true);
            i++;
        }
    }

    public float getCurrentProgress() {
        return this.m;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint[] paintArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            paintArr = this.g;
            if (i2 >= 7) {
                break;
            }
            double d = (((double) (i2 * 51)) * 3.141592653589793d) / 180.0d;
            canvas.drawCircle((int) ((Math.cos(d) * ((double) this.n)) + ((double) this.h)), (int) ((Math.sin(d) * ((double) this.n)) + ((double) this.i)), this.o, paintArr[i2 % paintArr.length]);
            i2++;
        }
        while (i < 7) {
            double d2 = (((double) ((i * 51) - 10)) * 3.141592653589793d) / 180.0d;
            i++;
            canvas.drawCircle((int) ((Math.cos(d2) * ((double) this.q)) + ((double) this.h)), (int) ((Math.sin(d2) * ((double) this.q)) + ((double) this.i)), this.p, paintArr[i % paintArr.length]);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int i4 = this.e;
        if (i4 == 0 || (i3 = this.f) == 0) {
            return;
        }
        setMeasuredDimension(i4, i3);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = i / 2;
        this.h = i5;
        this.i = i2 / 2;
        this.l = 5.0f;
        float f = i5 - (5.0f * 2.0f);
        this.j = f;
        this.k = f * 0.8f;
    }

    public void setCurrentProgress(float f) {
        this.m = f;
        float f2 = this.k;
        if (f < 0.3f) {
            this.q = (float) cf1.C(f, 0.0d, 0.30000001192092896d, 0.0d, f2);
        } else {
            this.q = f2;
        }
        float f3 = this.m;
        if (f3 == 0.0f) {
            this.p = 0.0f;
        } else {
            double d = f3;
            float f4 = this.l;
            if (d < 0.2d) {
                this.p = f4;
            } else if (d < 0.5d) {
                double d2 = f4;
                this.p = (float) cf1.C(d, 0.20000000298023224d, 0.5d, d2, d2 * 0.3d);
            } else {
                this.p = (float) cf1.C(d, 0.5d, 1.0d, f4 * 0.3f, 0.0d);
            }
        }
        float f5 = this.m;
        float f6 = this.j;
        if (f5 < 0.3f) {
            this.n = (float) cf1.C(f5, 0.0d, 0.30000001192092896d, 0.0d, f6 * 0.8f);
        } else {
            this.n = (float) cf1.C(f5, 0.30000001192092896d, 1.0d, 0.8f * f6, f6);
        }
        float f7 = this.m;
        if (f7 == 0.0f) {
            this.o = 0.0f;
        } else {
            double d3 = f7;
            float f8 = this.l;
            if (d3 < 0.7d) {
                this.o = f8;
            } else {
                this.o = (float) cf1.C(d3, 0.699999988079071d, 1.0d, f8, 0.0d);
            }
        }
        float f9 = this.m;
        Paint[] paintArr = this.g;
        ArgbEvaluator argbEvaluator = this.r;
        if (f9 < 0.5f) {
            float fC = (float) cf1.C(f9, 0.0d, 0.5d, 0.0d, 1.0d);
            paintArr[0].setColor(((Integer) argbEvaluator.evaluate(fC, Integer.valueOf(this.a), Integer.valueOf(this.b))).intValue());
            paintArr[1].setColor(((Integer) argbEvaluator.evaluate(fC, Integer.valueOf(this.b), Integer.valueOf(this.c))).intValue());
            paintArr[2].setColor(((Integer) argbEvaluator.evaluate(fC, Integer.valueOf(this.c), Integer.valueOf(this.d))).intValue());
            paintArr[3].setColor(((Integer) argbEvaluator.evaluate(fC, Integer.valueOf(this.d), Integer.valueOf(this.a))).intValue());
        } else {
            float fC2 = (float) cf1.C(f9, 0.5d, 1.0d, 0.0d, 1.0d);
            paintArr[0].setColor(((Integer) argbEvaluator.evaluate(fC2, Integer.valueOf(this.b), Integer.valueOf(this.c))).intValue());
            paintArr[1].setColor(((Integer) argbEvaluator.evaluate(fC2, Integer.valueOf(this.c), Integer.valueOf(this.d))).intValue());
            paintArr[2].setColor(((Integer) argbEvaluator.evaluate(fC2, Integer.valueOf(this.d), Integer.valueOf(this.a))).intValue());
            paintArr[3].setColor(((Integer) argbEvaluator.evaluate(fC2, Integer.valueOf(this.a), Integer.valueOf(this.b))).intValue());
        }
        int iC = (int) cf1.C((float) Math.min(Math.max(this.m, 0.6000000238418579d), 1.0d), 0.6000000238418579d, 1.0d, 255.0d, 0.0d);
        paintArr[0].setAlpha(iC);
        paintArr[1].setAlpha(iC);
        paintArr[2].setAlpha(iC);
        paintArr[3].setAlpha(iC);
        postInvalidate();
    }

    public DotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -16121;
        this.b = -26624;
        this.c = -43230;
        this.d = -769226;
        this.e = 0;
        this.f = 0;
        this.g = new Paint[4];
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0.0f;
        this.q = 0.0f;
        this.r = new ArgbEvaluator();
        a();
    }

    public DotsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = -16121;
        this.b = -26624;
        this.c = -43230;
        this.d = -769226;
        this.e = 0;
        this.f = 0;
        this.g = new Paint[4];
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0.0f;
        this.q = 0.0f;
        this.r = new ArgbEvaluator();
        a();
    }
}
