package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class aq3 extends Drawable implements ValueAnimator.AnimatorUpdateListener, Animatable, Drawable.Callback {
    public static final zp3 A;
    public static final Rect s = new Rect();
    public static final zp3 t = new zp3("rotateX", 1);
    public static final zp3 u = new zp3("rotate", 2);
    public static final zp3 v = new zp3("rotateY", 3);
    public static final yp3 w;
    public static final yp3 x;
    public static final yp3 y;
    public static final yp3 z;
    public float d;
    public float e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public float l;
    public float m;
    public ValueAnimator n;
    public float a = 1.0f;
    public float b = 1.0f;
    public float c = 1.0f;
    public int o = 255;
    public Rect p = s;
    public final Camera q = new Camera();
    public final Matrix r = new Matrix();

    static {
        new zp3("translateX", 4);
        new zp3("translateY", 5);
        w = new yp3("translateXPercentage", 1);
        x = new yp3("translateYPercentage", 2);
        new yp3("scaleX", 3);
        y = new yp3("scaleY", 4);
        z = new yp3("scale", 0);
        A = new zp3("alpha", 0);
    }

    public static Rect a(Rect rect) {
        int iMin = Math.min(rect.width(), rect.height());
        int iCenterX = rect.centerX();
        int iCenterY = rect.centerY();
        int i = iMin / 2;
        return new Rect(iCenterX - i, iCenterY - i, iCenterX + i, iCenterY + i);
    }

    public abstract void b(Canvas canvas);

    public abstract int c();

    public abstract ValueAnimator d();

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iWidth = this.i;
        if (iWidth == 0) {
            iWidth = (int) (getBounds().width() * this.l);
        }
        int iHeight = this.j;
        if (iHeight == 0) {
            iHeight = (int) (getBounds().height() * this.m);
        }
        canvas.translate(iWidth, iHeight);
        canvas.scale(this.b, this.c, this.d, this.e);
        canvas.rotate(this.k, this.d, this.e);
        if (this.g != 0 || this.h != 0) {
            Camera camera = this.q;
            camera.save();
            camera.rotateX(this.g);
            camera.rotateY(this.h);
            Matrix matrix = this.r;
            camera.getMatrix(matrix);
            matrix.preTranslate(-this.d, -this.e);
            matrix.postTranslate(this.d, this.e);
            camera.restore();
            canvas.concat(matrix);
        }
        b(canvas);
    }

    public abstract void e(int i);

    public final void f(int i, int i2, int i3, int i4) {
        this.p = new Rect(i, i2, i3, i4);
        this.d = r0.centerX();
        this.e = this.p.centerY();
    }

    public final void g(float f) {
        this.a = f;
        this.b = f;
        this.c = f;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        ValueAnimator valueAnimator = this.n;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.o = i;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator == null || !valueAnimator.isStarted()) {
            if (this.n == null) {
                this.n = d();
            }
            ValueAnimator valueAnimator2 = this.n;
            if (valueAnimator2 != null) {
                valueAnimator2.addUpdateListener(this);
                this.n.setStartDelay(this.f);
            }
            ValueAnimator valueAnimator3 = this.n;
            this.n = valueAnimator3;
            if (valueAnimator3 == null) {
                return;
            }
            if (!valueAnimator3.isStarted()) {
                valueAnimator3.start();
            }
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator == null || !valueAnimator.isStarted()) {
            return;
        }
        this.n.removeAllUpdateListeners();
        this.n.end();
        this.a = 1.0f;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0.0f;
        this.m = 0.0f;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }
}
