package defpackage;

import android.animation.Animator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wv3 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ xv3 b;

    public /* synthetic */ wv3(xv3 xv3Var, int i) {
        this.a = i;
        this.b = xv3Var;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    private final void f(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.setOnClickOffset(0.0f);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                break;
            default:
                xv3 xv3Var = this.b;
                q81 listener = xv3Var.getListener();
                if (listener != null) {
                    listener.invoke(Boolean.valueOf(xv3Var.f));
                }
                break;
        }
    }
}
