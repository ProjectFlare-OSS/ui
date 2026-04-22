package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b71 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public b71(c71 c71Var, w71 w71Var) {
        this.a = 0;
        this.c = c71Var;
        this.b = w71Var;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                w71 w71Var = (w71) obj2;
                w61 w61Var = w71Var.c;
                w71Var.k();
                tm0.f((ViewGroup) w61Var.E.getParent(), ((c71) obj).a.F()).e();
                return;
            case 1:
                i0 i0Var = (i0) obj2;
                bw1 bw1VarJ = um1.j(i0Var);
                if (bw1VarJ != null) {
                    ((v33) obj).a = dk0.e(i0Var, bw1VarJ.getLifecycle());
                    i0Var.removeOnAttachStateChangeListener(this);
                    return;
                } else {
                    mk1.c("View tree for " + i0Var + " has no ViewTreeLifecycleOwner");
                    throw new x70();
                }
            default:
                return;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ((View) this.b).removeOnAttachStateChangeListener(this);
                ((d23) this.c).t();
                break;
        }
    }

    public /* synthetic */ b71(View view, Object obj, int i) {
        this.a = i;
        this.b = view;
        this.c = obj;
    }
}
