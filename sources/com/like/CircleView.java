package com.like;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.View;
import defpackage.c10;
import defpackage.cf1;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class CircleView extends View {
    public static final c10 m = new c10(Float.class, "innerCircleRadiusProgress", 5);
    public static final c10 n = new c10(Float.class, "outerCircleRadiusProgress", 6);
    public int a;
    public int b;
    public final ArgbEvaluator c;
    public final Paint d;
    public final Paint e;
    public Bitmap f;
    public Canvas g;
    public float h;
    public float i;
    public int j;
    public int k;
    public int l;

    public CircleView(Context context) {
        super(context);
        this.a = -43230;
        this.b = -16121;
        this.c = new ArgbEvaluator();
        this.d = new Paint();
        this.e = new Paint();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0;
        this.k = 0;
        a();
    }

    public final void a() {
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.d;
        paint.setStyle(style);
        paint.setAntiAlias(true);
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        Paint paint2 = this.e;
        paint2.setXfermode(porterDuffXfermode);
        paint2.setAntiAlias(true);
    }

    public float getInnerCircleRadiusProgress() {
        return this.i;
    }

    public float getOuterCircleRadiusProgress() {
        return this.h;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.g.drawColor(16777215, PorterDuff.Mode.CLEAR);
        this.g.drawCircle(getWidth() / 2, getHeight() / 2, this.h * this.l, this.d);
        this.g.drawCircle(getWidth() / 2, getHeight() / 2, (this.i * this.l) + 1.0f, this.e);
        canvas.drawBitmap(this.f, 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int i4 = this.j;
        if (i4 == 0 || (i3 = this.k) == 0) {
            return;
        }
        setMeasuredDimension(i4, i3);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.l = i / 2;
        this.f = Bitmap.createBitmap(getWidth(), getWidth(), Bitmap.Config.ARGB_8888);
        this.g = new Canvas(this.f);
    }

    public void setEndColor(int i) {
        this.b = i;
        invalidate();
    }

    public void setInnerCircleRadiusProgress(float f) {
        this.i = f;
        postInvalidate();
    }

    public void setOuterCircleRadiusProgress(float f) {
        this.h = f;
        this.d.setColor(((Integer) this.c.evaluate((float) cf1.C((float) Math.min(Math.max(f, 0.5d), 1.0d), 0.5d, 1.0d, 0.0d, 1.0d), Integer.valueOf(this.a), Integer.valueOf(this.b))).intValue());
        postInvalidate();
    }

    public void setStartColor(int i) {
        this.a = i;
        invalidate();
    }

    public CircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -43230;
        this.b = -16121;
        this.c = new ArgbEvaluator();
        this.d = new Paint();
        this.e = new Paint();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0;
        this.k = 0;
        a();
    }

    public CircleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = -43230;
        this.b = -16121;
        this.c = new ArgbEvaluator();
        this.d = new Paint();
        this.e = new Paint();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0;
        this.k = 0;
        a();
    }
}
