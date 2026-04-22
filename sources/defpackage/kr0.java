package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kr0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ lr0 b;

    public kr0(lr0 lr0Var, int i) {
        this.b = lr0Var;
        this.a = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        lr0 lr0Var = this.b;
        mr0 mr0Var = lr0Var.i;
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        int iQ = nm4.q(this.a);
        if (iQ == 0) {
            mr0Var.a = iIntValue;
        } else if (iQ == 1) {
            mr0Var.b = iIntValue;
        } else if (iQ == 2) {
            mr0Var.c = iIntValue;
        }
        bk1 bk1Var = lr0Var.b;
        if (bk1Var != null) {
            bk1Var.w(mr0Var);
        }
    }
}
