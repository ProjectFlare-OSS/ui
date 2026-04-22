package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cm0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ o33 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;
    public final /* synthetic */ hm0 e;

    public cm0(hm0 hm0Var, o33 o33Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = hm0Var;
        this.b = o33Var;
        this.d = viewPropertyAnimator;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                this.c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        o33 o33Var = this.b;
        hm0 hm0Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (i) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                hm0Var.c(o33Var);
                hm0Var.q.remove(o33Var);
                hm0Var.i();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                hm0Var.c(o33Var);
                hm0Var.o.remove(o33Var);
                hm0Var.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                this.e.getClass();
                break;
            default:
                this.e.getClass();
                break;
        }
    }

    public cm0(hm0 hm0Var, o33 o33Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = hm0Var;
        this.b = o33Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }
}
