package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vy0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public boolean b;
    public final /* synthetic */ Object c;

    public vy0(ez0 ez0Var) {
        this.a = 1;
        this.c = ez0Var;
        this.b = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                this.b = true;
                break;
            case 2:
                this.b = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                if (!this.b) {
                    ((View) obj).setVisibility(4);
                }
                break;
            case 1:
                ez0 ez0Var = (ez0) obj;
                if (this.b) {
                    this.b = false;
                } else if (((Float) ez0Var.z.getAnimatedValue()).floatValue() != 0.0f) {
                    ez0Var.A = 2;
                    ez0Var.s.invalidate();
                } else {
                    ez0Var.A = 0;
                    ez0Var.l(0);
                }
                break;
            default:
                e31 e31Var = (e31) obj;
                e31Var.r = 0;
                e31Var.m = null;
                if (!this.b) {
                    e31Var.s.a(4, false);
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                if (this.b) {
                    ((View) obj).setVisibility(0);
                }
                break;
            case 1:
            default:
                super.onAnimationStart(animator);
                break;
            case 2:
                e31 e31Var = (e31) obj;
                e31Var.s.a(0, false);
                e31Var.r = 1;
                e31Var.m = animator;
                this.b = false;
                break;
        }
    }

    public vy0(e31 e31Var) {
        this.a = 2;
        this.c = e31Var;
    }

    public vy0(View view, boolean z) {
        this.a = 0;
        this.b = z;
        this.c = view;
    }
}
