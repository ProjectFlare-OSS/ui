package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zz3 extends wz3 {
    public float a;
    public final long b;
    public final Interpolator c;
    public final String d;
    public ValueAnimator e;

    public zz3(int i, float f) {
        long j = (i & 2) != 0 ? 150L : 300L;
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        this.a = f;
        this.b = j;
        this.c = accelerateDecelerateInterpolator;
        this.d = "scale";
    }

    @Override // defpackage.wz3
    public final String a() {
        return this.d;
    }

    @Override // defpackage.wz3
    public final void b(sz3 sz3Var) {
        sz3Var.getClass();
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.e;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.e;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(sz3Var.b, this.a);
        valueAnimatorOfFloat.setDuration(this.b);
        valueAnimatorOfFloat.setInterpolator(this.c);
        valueAnimatorOfFloat.addUpdateListener(new yz3(sz3Var, valueAnimatorOfFloat, 1));
        valueAnimatorOfFloat.start();
        this.e = valueAnimatorOfFloat;
    }

    @Override // defpackage.wz3
    public final void c(sz3 sz3Var) {
        sz3Var.getClass();
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.e;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.e;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(sz3Var.b, 1.0f);
        valueAnimatorOfFloat.setDuration(this.b);
        valueAnimatorOfFloat.setInterpolator(this.c);
        valueAnimatorOfFloat.addUpdateListener(new yz3(sz3Var, valueAnimatorOfFloat, 0));
        valueAnimatorOfFloat.start();
        this.e = valueAnimatorOfFloat;
    }
}
