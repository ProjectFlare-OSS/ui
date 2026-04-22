package defpackage;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p23 {
    public final q23 a = new q23();
    public boolean b = false;
    public final int c = 1;

    public abstract int a();

    public long b(int i) {
        return -1L;
    }

    public int c(int i) {
        return 0;
    }

    public final void d() {
        this.a.b();
    }

    public final void e(int i) {
        this.a.d(i, 1, null);
    }

    public final void f(int i) {
        this.a.e(i, 1);
    }

    public final void g(int i, int i2) {
        this.a.c(i, i2);
    }

    public final void h(int i) {
        this.a.f(i, 1);
    }

    public void i(RecyclerView recyclerView) {
    }

    public abstract void j(o33 o33Var, int i);

    public abstract o33 k(ViewGroup viewGroup, int i);

    public void l(RecyclerView recyclerView) {
    }

    public boolean m(o33 o33Var) {
        return false;
    }

    public void n(o33 o33Var) {
    }

    public void o(o33 o33Var) {
    }

    public final void p(r23 r23Var) {
        this.a.registerObserver(r23Var);
    }

    public final void q(boolean z) {
        if (this.a.a()) {
            xw.p("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        } else {
            this.b = z;
        }
    }
}
