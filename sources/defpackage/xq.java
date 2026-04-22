package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xq {
    public final bk1 b;
    public long a = 350;
    public Animator c = a();

    public xq(bk1 bk1Var) {
        this.b = bk1Var;
    }

    public abstract Animator a();

    public final void b(long j) {
        this.a = j;
        Animator animator = this.c;
        if (animator instanceof ValueAnimator) {
            animator.setDuration(j);
        }
    }

    public final void c() {
        Animator animator = this.c;
        if (animator == null || animator.isRunning()) {
            return;
        }
        this.c.start();
    }
}
