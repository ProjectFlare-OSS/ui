package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yy0 extends AnimatorListenerAdapter implements c24 {
    public final View a;
    public boolean b = false;

    public yy0(View view) {
        this.a = view;
    }

    @Override // defpackage.c24
    public final void a(d24 d24Var) {
    }

    @Override // defpackage.c24
    public final void b(d24 d24Var) {
        this.a.setTag(R.id.transition_pause_alpha, null);
    }

    @Override // defpackage.c24
    public final void c(d24 d24Var) {
    }

    @Override // defpackage.c24
    public final void d(d24 d24Var) {
    }

    @Override // defpackage.c24
    public final void e(d24 d24Var) {
        View view = this.a;
        view.setTag(R.id.transition_pause_alpha, Float.valueOf(view.getVisibility() == 0 ? sb4.a.A(view) : 0.0f));
    }

    @Override // defpackage.c24
    public final void f(d24 d24Var) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        sb4.a.V(this.a, 1.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        boolean z2 = this.b;
        View view = this.a;
        if (z2) {
            view.setLayerType(0, null);
        }
        if (z) {
            return;
        }
        vb4 vb4Var = sb4.a;
        vb4Var.V(view, 1.0f);
        vb4Var.getClass();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.a;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.b = true;
            view.setLayerType(2, null);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }
}
