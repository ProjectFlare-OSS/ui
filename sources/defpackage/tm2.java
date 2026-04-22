package defpackage;

import android.animation.Animator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tm2 implements tl3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ on2 b;

    public /* synthetic */ tm2(on2 on2Var, int i) {
        this.a = i;
        this.b = on2Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        on2 on2Var = this.b;
        animator.getClass();
        switch (i) {
            case 0:
                on2Var.run();
                break;
            case 1:
                on2Var.run();
                break;
            default:
                on2Var.run();
                break;
        }
    }
}
