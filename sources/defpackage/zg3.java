package defpackage;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zg3 implements Runnable {
    public final /* synthetic */ int a = 1;
    public boolean b;
    public final Object c;
    public final Object d;

    public zg3(dw1 dw1Var, rv1 rv1Var) {
        dw1Var.getClass();
        rv1Var.getClass();
        this.c = dw1Var;
        this.d = rv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b93 b93Var;
        int i = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                if (!this.b) {
                    ((dw1) obj2).e((rv1) obj);
                    this.b = true;
                }
                break;
            default:
                View view = (View) obj2;
                SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) obj;
                y94 y94Var = swipeDismissBehavior.a;
                if (y94Var != null && y94Var.f()) {
                    view.postOnAnimation(this);
                    break;
                } else if (this.b && (b93Var = swipeDismissBehavior.b) != null) {
                    b93Var.t(view);
                    break;
                }
                break;
        }
    }

    public zg3(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z) {
        this.d = swipeDismissBehavior;
        this.c = view;
        this.b = z;
    }
}
