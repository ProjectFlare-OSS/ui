package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q30 extends Drawable implements Animatable {
    public static final LinearInterpolator g = new LinearInterpolator();
    public static final bz0 h = new bz0(1);
    public static final int[] i = {-16777216};
    public final p30 a;
    public float b;
    public final Resources c;
    public final ValueAnimator d;
    public float e;
    public boolean f;

    public q30(Context context) {
        context.getClass();
        this.c = context.getResources();
        p30 p30Var = new p30();
        this.a = p30Var;
        p30Var.i = i;
        p30Var.a(0);
        p30Var.h = 2.5f;
        p30Var.b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new n30(this, p30Var));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(g);
        valueAnimatorOfFloat.addListener(new o30(this, p30Var));
        this.d = valueAnimatorOfFloat;
    }

    public static void d(float f, p30 p30Var) {
        if (f <= 0.75f) {
            p30Var.u = p30Var.i[p30Var.j];
            return;
        }
        float f2 = (f - 0.75f) / 0.25f;
        int[] iArr = p30Var.i;
        int i2 = p30Var.j;
        int i3 = iArr[i2];
        int i4 = iArr[(i2 + 1) % iArr.length];
        p30Var.u = ((((i3 >> 24) & 255) + ((int) ((((i4 >> 24) & 255) - r1) * f2))) << 24) | ((((i3 >> 16) & 255) + ((int) ((((i4 >> 16) & 255) - r3) * f2))) << 16) | ((((i3 >> 8) & 255) + ((int) ((((i4 >> 8) & 255) - r4) * f2))) << 8) | ((i3 & 255) + ((int) (f2 * ((i4 & 255) - r2))));
    }

    public final void a(float f, p30 p30Var, boolean z) {
        float interpolation;
        if (this.f) {
            d(f, p30Var);
            float fFloor = (float) (Math.floor(p30Var.m / 0.8f) + 1.0d);
            float f2 = p30Var.k;
            float f3 = p30Var.l;
            p30Var.e = (((f3 - 0.01f) - f2) * f) + f2;
            p30Var.f = f3;
            float f4 = p30Var.m;
            p30Var.g = nm4.d(fFloor, f4, f, f4);
            return;
        }
        if (f != 1.0f || z) {
            float f5 = p30Var.m;
            float interpolation2 = p30Var.k;
            bz0 bz0Var = h;
            if (f < 0.5f) {
                interpolation = (bz0Var.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + interpolation2;
            } else {
                float f6 = interpolation2 + 0.79f;
                interpolation2 = f6 - (((1.0f - bz0Var.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation = f6;
            }
            float f7 = (0.20999998f * f) + f5;
            float f8 = (f + this.e) * 216.0f;
            p30Var.e = interpolation2;
            p30Var.f = interpolation;
            p30Var.g = f7;
            this.b = f8;
        }
    }

    public final void b(float f, float f2, float f3, float f4) {
        float f5 = this.c.getDisplayMetrics().density;
        float f6 = f2 * f5;
        p30 p30Var = this.a;
        p30Var.h = f6;
        p30Var.b.setStrokeWidth(f6);
        p30Var.q = f * f5;
        p30Var.a(0);
        p30Var.r = (int) (f3 * f5);
        p30Var.s = (int) (f4 * f5);
    }

    public final void c(int i2) {
        if (i2 == 0) {
            b(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            b(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.b, bounds.exactCenterX(), bounds.exactCenterY());
        p30 p30Var = this.a;
        Paint paint = p30Var.b;
        RectF rectF = p30Var.a;
        float f = p30Var.q;
        float fMin = (p30Var.h / 2.0f) + f;
        if (f <= 0.0f) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((p30Var.r * p30Var.p) / 2.0f, p30Var.h / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f2 = p30Var.e;
        float f3 = p30Var.g;
        float f4 = (f2 + f3) * 360.0f;
        float f5 = ((p30Var.f + f3) * 360.0f) - f4;
        paint.setColor(p30Var.u);
        paint.setAlpha(p30Var.t);
        float f6 = p30Var.h / 2.0f;
        rectF.inset(f6, f6);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, p30Var.d);
        float f7 = -f6;
        rectF.inset(f7, f7);
        canvas.drawArc(rectF, f4, f5, false, paint);
        Paint paint2 = p30Var.c;
        if (p30Var.n) {
            Path path = p30Var.o;
            if (path == null) {
                Path path2 = new Path();
                p30Var.o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f8 = (p30Var.r * p30Var.p) / 2.0f;
            p30Var.o.moveTo(0.0f, 0.0f);
            p30Var.o.lineTo(p30Var.r * p30Var.p, 0.0f);
            Path path3 = p30Var.o;
            float f9 = p30Var.r;
            float f10 = p30Var.p;
            path3.lineTo((f9 * f10) / 2.0f, p30Var.s * f10);
            p30Var.o.offset((rectF.centerX() + fMin2) - f8, (p30Var.h / 2.0f) + rectF.centerY());
            p30Var.o.close();
            paint2.setColor(p30Var.u);
            paint2.setAlpha(p30Var.t);
            canvas.save();
            canvas.rotate(f4 + f5, rectF.centerX(), rectF.centerY());
            canvas.drawPath(p30Var.o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.a.t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.a.t = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator = this.d;
        valueAnimator.cancel();
        p30 p30Var = this.a;
        float f = p30Var.e;
        p30Var.k = f;
        float f2 = p30Var.f;
        p30Var.l = f2;
        p30Var.m = p30Var.g;
        if (f2 != f) {
            this.f = true;
            valueAnimator.setDuration(666L);
            valueAnimator.start();
            return;
        }
        p30Var.a(0);
        p30Var.k = 0.0f;
        p30Var.l = 0.0f;
        p30Var.m = 0.0f;
        p30Var.e = 0.0f;
        p30Var.f = 0.0f;
        p30Var.g = 0.0f;
        valueAnimator.setDuration(1332L);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.d.cancel();
        this.b = 0.0f;
        p30 p30Var = this.a;
        if (p30Var.n) {
            p30Var.n = false;
        }
        p30Var.a(0);
        p30Var.k = 0.0f;
        p30Var.l = 0.0f;
        p30Var.m = 0.0f;
        p30Var.e = 0.0f;
        p30Var.f = 0.0f;
        p30Var.g = 0.0f;
        invalidateSelf();
    }
}
