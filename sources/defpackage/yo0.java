package defpackage;

import android.animation.Animator;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yo0 implements tl3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ o14 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yo0(o14 o14Var, Object obj, int i) {
        this.a = i;
        this.b = o14Var;
        this.c = obj;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        Object obj = this.c;
        o14 o14Var = this.b;
        animator.getClass();
        switch (i) {
            case 0:
                ((Handler) o14Var.e).postDelayed((mm0) obj, 300L);
                break;
            default:
                Handler handler = (Handler) o14Var.e;
                Object obj2 = ((v33) obj).a;
                obj2.getClass();
                handler.postDelayed((Runnable) obj2, 300L);
                break;
        }
    }
}
