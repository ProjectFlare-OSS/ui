package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n30 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ p30 a;
    public final /* synthetic */ q30 b;

    public n30(q30 q30Var, p30 p30Var) {
        this.b = q30Var;
        this.a = p30Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        p30 p30Var = this.a;
        q30.d(fFloatValue, p30Var);
        q30 q30Var = this.b;
        q30Var.a(fFloatValue, p30Var, false);
        q30Var.invalidateSelf();
    }
}
