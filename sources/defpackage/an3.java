package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class an3 extends um3 {
    public float b;
    public final long c;
    public final Interpolator d;
    public final String e;
    public ValueAnimator f;

    public an3(int i, float f) {
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        this.b = f;
        this.c = 300L;
        this.d = accelerateDecelerateInterpolator;
        this.e = "scale";
    }

    @Override // defpackage.um3
    public final String a() {
        return this.e;
    }

    @Override // defpackage.um3
    public final void c() {
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.f;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.f;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(b().getScaleX(), this.b);
        valueAnimatorOfFloat.setDuration(this.c);
        valueAnimatorOfFloat.setInterpolator(this.d);
        valueAnimatorOfFloat.addUpdateListener(new zm3(valueAnimatorOfFloat, this, 0));
        valueAnimatorOfFloat.start();
        this.f = valueAnimatorOfFloat;
    }

    @Override // defpackage.um3
    public final void d() {
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.f;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.f;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(b().getScaleX(), 1.0f);
        valueAnimatorOfFloat.setDuration(this.c);
        valueAnimatorOfFloat.setInterpolator(this.d);
        valueAnimatorOfFloat.addUpdateListener(new zm3(valueAnimatorOfFloat, this, 1));
        valueAnimatorOfFloat.start();
        this.f = valueAnimatorOfFloat;
    }
}
