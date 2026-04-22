package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ym3 extends um3 {
    public final float b;
    public final long c;
    public final Interpolator d;
    public xm3 e;
    public final String f;
    public ValueAnimator g;
    public wm3 h;

    public ym3(float f) {
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        this.b = f;
        this.c = 300L;
        this.d = accelerateDecelerateInterpolator;
        this.e = xm3.b;
        this.f = "collapse";
        this.h = wm3.a;
    }

    @Override // defpackage.um3
    public final String a() {
        return this.f;
    }

    @Override // defpackage.um3
    public final void c() {
    }

    @Override // defpackage.um3
    public final void d() {
    }

    public final void e() {
        wm3 wm3Var = this.h;
        wm3 wm3Var2 = wm3.a;
        if (wm3Var == wm3Var2) {
            return;
        }
        this.h = wm3Var2;
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.g;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.g;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        float width = b().getWidth();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(b().getSliderThickness(), width);
        valueAnimatorOfFloat.setDuration(this.c);
        valueAnimatorOfFloat.setInterpolator(this.d);
        valueAnimatorOfFloat.addUpdateListener(new vm3(valueAnimatorOfFloat, this, width, 0));
        valueAnimatorOfFloat.start();
        this.g = valueAnimatorOfFloat;
    }
}
