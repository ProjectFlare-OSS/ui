package defpackage;

import android.animation.Animator;
import com.tombayley.volumepanel.service.ui.panels.PanelIOS;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o30 implements Animator.AnimatorListener {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public o30(en2 en2Var, PanelIOS panelIOS) {
        this.b = en2Var;
        this.c = panelIOS;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                break;
            default:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                break;
            default:
                animator.getClass();
                en2 en2Var = (en2) this.b;
                if (en2Var == en2.c || en2Var == en2.b) {
                    PanelIOS panelIOS = (PanelIOS) this.c;
                    int i = PanelIOS.n0;
                    panelIOS.R(en2.a);
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.a) {
            case 0:
                q30 q30Var = (q30) this.c;
                p30 p30Var = (p30) this.b;
                q30Var.a(1.0f, p30Var, true);
                p30Var.k = p30Var.e;
                p30Var.l = p30Var.f;
                p30Var.m = p30Var.g;
                p30Var.a((p30Var.j + 1) % p30Var.i.length);
                if (!q30Var.f) {
                    q30Var.e += 1.0f;
                } else {
                    q30Var.f = false;
                    animator.cancel();
                    animator.setDuration(1332L);
                    animator.start();
                    if (p30Var.n) {
                        p30Var.n = false;
                    }
                }
                break;
            default:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ((q30) this.c).e = 0.0f;
                break;
            default:
                animator.getClass();
                break;
        }
    }

    public o30(q30 q30Var, p30 p30Var) {
        this.c = q30Var;
        this.b = p30Var;
    }
}
