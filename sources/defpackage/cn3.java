package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cn3 extends um3 {
    public float b;
    public float c;
    public final long d;
    public final Interpolator e;
    public final String f;
    public ValueAnimator g;

    public cn3(float f, float f2, int i) {
        f2 = (i & 2) != 0 ? 1.0f : f2;
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        this.b = f;
        this.c = f2;
        this.d = 300L;
        this.e = accelerateDecelerateInterpolator;
        this.f = "thickness";
    }

    @Override // defpackage.um3
    public final String a() {
        return this.f;
    }

    @Override // defpackage.um3
    public final void c() {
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
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(b().getSliderThickness(), this.c);
        valueAnimatorOfFloat.setDuration(this.d);
        valueAnimatorOfFloat.setInterpolator(this.e);
        valueAnimatorOfFloat.addUpdateListener(new bn3(this, valueAnimatorOfFloat, 0));
        valueAnimatorOfFloat.start();
        this.g = valueAnimatorOfFloat;
    }

    @Override // defpackage.um3
    public final void d() {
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
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(b().getSliderThickness(), this.b);
        valueAnimatorOfFloat.setDuration(this.d);
        valueAnimatorOfFloat.setInterpolator(this.e);
        valueAnimatorOfFloat.addUpdateListener(new bn3(this, valueAnimatorOfFloat, 1));
        valueAnimatorOfFloat.start();
        this.g = valueAnimatorOfFloat;
    }
}
