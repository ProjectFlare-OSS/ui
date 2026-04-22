package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vg4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ xg4 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ wg4 c;

    public vg4(wg4 wg4Var, xg4 xg4Var, boolean z) {
        this.c = wg4Var;
        this.a = xg4Var;
        this.b = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        wg4 wg4Var = this.c;
        boolean z = wg4Var.g;
        xg4 xg4Var = this.a;
        boolean z2 = this.b;
        if (z) {
            if (z2) {
                xg4Var.a = iIntValue;
            } else {
                xg4Var.b = iIntValue;
            }
        } else if (z2) {
            xg4Var.b = iIntValue;
        } else {
            xg4Var.a = iIntValue;
        }
        bk1 bk1Var = wg4Var.b;
        if (bk1Var != null) {
            bk1Var.w(xg4Var);
        }
    }
}
