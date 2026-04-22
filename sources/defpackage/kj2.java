package defpackage;

import android.animation.Animator;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kj2 implements Animator.AnimatorListener {
    public final /* synthetic */ int a = 1;
    public boolean b;
    public final /* synthetic */ Object c;

    public kj2(boolean z, mj2 mj2Var) {
        this.b = z;
        this.c = mj2Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.a;
        animator.getClass();
        switch (i) {
            case 0:
                break;
            default:
                this.b = true;
                animator.removeAllListeners();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                mj2 mj2Var = (mj2) obj;
                animator.getClass();
                if (this.b) {
                    return;
                }
                s42 s42Var = mj2.J;
                if (s42Var != null) {
                    eo2 eo2Var = (eo2) s42Var.b;
                    mj2 mj2Var2 = eo2Var.y;
                    if (mj2Var2 != null) {
                        mj2Var2.b();
                    }
                    eo2Var.y = null;
                }
                FrameLayout frameLayout = mj2Var.A;
                if (frameLayout == null) {
                    um1.w("outputChooserFrame");
                    throw null;
                }
                if (frameLayout.getParent() != null) {
                    WindowManager windowManager = mj2Var.b;
                    FrameLayout frameLayout2 = mj2Var.A;
                    if (frameLayout2 != null) {
                        windowManager.removeView(frameLayout2);
                        return;
                    } else {
                        um1.w("outputChooserFrame");
                        throw null;
                    }
                }
                return;
            default:
                animator.getClass();
                if (this.b) {
                    return;
                }
                ((on2) obj).run();
                return;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i = this.a;
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.a;
        animator.getClass();
    }

    public kj2(on2 on2Var) {
        this.c = on2Var;
    }
}
