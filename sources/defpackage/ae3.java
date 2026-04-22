package defpackage;

import android.animation.Animator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ae3 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Animator.AnimatorListener b;

    public /* synthetic */ ae3(Animator.AnimatorListener animatorListener, int i) {
        this.a = i;
        this.b = animatorListener;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.a;
        Animator.AnimatorListener animatorListener = this.b;
        animator.getClass();
        switch (i) {
            case 0:
                animator.removeAllListeners();
                animatorListener.onAnimationCancel(animator);
                break;
            case 1:
                animator.removeAllListeners();
                animatorListener.onAnimationCancel(animator);
                break;
            case 2:
                animator.removeAllListeners();
                animatorListener.onAnimationCancel(animator);
                break;
            default:
                animator.removeAllListeners();
                animatorListener.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        Animator.AnimatorListener animatorListener = this.b;
        animator.getClass();
        switch (i) {
            case 0:
                animatorListener.onAnimationEnd(animator);
                break;
            case 1:
                animatorListener.onAnimationEnd(animator);
                break;
            case 2:
                animatorListener.onAnimationEnd(animator);
                break;
            default:
                animatorListener.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i = this.a;
        Animator.AnimatorListener animatorListener = this.b;
        animator.getClass();
        switch (i) {
            case 0:
                animatorListener.onAnimationRepeat(animator);
                break;
            case 1:
                animatorListener.onAnimationRepeat(animator);
                break;
            case 2:
                animatorListener.onAnimationRepeat(animator);
                break;
            default:
                animatorListener.onAnimationRepeat(animator);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.a;
        Animator.AnimatorListener animatorListener = this.b;
        animator.getClass();
        switch (i) {
            case 0:
                animatorListener.onAnimationStart(animator);
                break;
            case 1:
                animatorListener.onAnimationStart(animator);
                break;
            case 2:
                animatorListener.onAnimationStart(animator);
                break;
            default:
                animatorListener.onAnimationStart(animator);
                break;
        }
    }
}
