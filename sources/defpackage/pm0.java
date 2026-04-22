package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pm0 extends AnimatorListenerAdapter {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ View b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ kp3 d;
    public final /* synthetic */ rm0 e;

    public pm0(ViewGroup viewGroup, View view, boolean z, kp3 kp3Var, rm0 rm0Var) {
        this.a = viewGroup;
        this.b = view;
        this.c = z;
        this.d = kp3Var;
        this.e = rm0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.a;
        View view = this.b;
        viewGroup.endViewTransition(view);
        boolean z = this.c;
        kp3 kp3Var = this.d;
        if (z) {
            s82.a(view, kp3Var.a);
        }
        this.e.d();
        if (m71.H(2)) {
            Log.v("FragmentManager", "Animator from operation " + kp3Var + " has ended.");
        }
    }
}
