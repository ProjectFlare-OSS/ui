package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pn1 implements Animator.AnimatorListener {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final o33 e;
    public final int f;
    public final ValueAnimator g;
    public boolean h;
    public float i;
    public float j;
    public boolean k = false;
    public boolean l = false;
    public float m;
    public final /* synthetic */ int n;
    public final /* synthetic */ o33 o;
    public final /* synthetic */ sn1 p;

    public pn1(sn1 sn1Var, o33 o33Var, int i, float f, float f2, float f3, float f4, int i2, o33 o33Var2) {
        this.p = sn1Var;
        this.n = i2;
        this.o = o33Var2;
        this.f = i;
        this.e = o33Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.g = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new fv(6, this));
        valueAnimatorOfFloat.setTarget(o33Var.a);
        valueAnimatorOfFloat.addListener(this);
        this.m = 0.0f;
    }

    public final void a(Animator animator) {
        if (!this.l) {
            this.e.p(true);
        }
        this.l = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.m = 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a(animator);
        if (this.k) {
            return;
        }
        int i = this.n;
        o33 o33Var = this.o;
        sn1 sn1Var = this.p;
        if (i <= 0) {
            sn1Var.m.b(sn1Var.r, o33Var);
        } else {
            sn1Var.a.add(o33Var.a);
            this.h = true;
            if (i > 0) {
                sn1Var.r.post(new t91(sn1Var, this, i));
            }
        }
        View view = sn1Var.w;
        View view2 = o33Var.a;
        if (view == view2 && view2 == view) {
            sn1Var.w = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
