package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a24 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public a24(de4 de4Var, View view) {
        this.b = de4Var;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((xl) obj2).remove(animator);
                ((d24) obj).n.remove(animator);
                break;
            default:
                de4 de4Var = (de4) obj2;
                de4Var.a.e(1.0f);
                zd4.f(de4Var, (View) obj);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ((d24) this.c).n.add(animator);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public a24(d24 d24Var, xl xlVar) {
        this.c = d24Var;
        this.b = xlVar;
    }
}
