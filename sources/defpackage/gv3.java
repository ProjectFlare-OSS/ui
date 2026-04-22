package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gv3 extends qn1 {
    public final dh4 d;
    public int e = -1;

    public gv3(dh4 dh4Var) {
        this.d = dh4Var;
    }

    @Override // defpackage.qn1
    public final boolean a(RecyclerView recyclerView, o33 o33Var, o33 o33Var2) {
        recyclerView.getClass();
        o33Var.getClass();
        o33Var2.getClass();
        p23 adapter = recyclerView.getAdapter();
        adapter.getClass();
        Object obj = ((fh4) ((dh4) adapter).d.get(o33Var2.c())).a;
        return ((obj instanceof eh4) && obj == eh4.a) ? false : true;
    }

    @Override // defpackage.qn1
    public final void b(RecyclerView recyclerView, o33 o33Var) {
        recyclerView.getClass();
        o33Var.getClass();
        super.b(recyclerView, o33Var);
        this.e = -1;
    }

    @Override // defpackage.qn1
    public final int f(RecyclerView recyclerView, o33 o33Var) {
        recyclerView.getClass();
        o33Var.getClass();
        return o33Var.f == 1 ? 0 : 196611;
    }

    @Override // defpackage.qn1
    public final void r(RecyclerView recyclerView, o33 o33Var, o33 o33Var2) {
        recyclerView.getClass();
        o33Var.getClass();
        int iC = o33Var.c();
        int iC2 = o33Var2.c();
        if (this.e == -1) {
            this.e = iC;
        }
        this.d.r(iC, iC2);
    }

    @Override // defpackage.qn1
    public final void u(o33 o33Var) {
        o33Var.getClass();
        int iC = o33Var.c();
        this.d.r(iC, r1.d.size() - 1);
    }
}
