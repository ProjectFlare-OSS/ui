package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class iv3 extends qn1 {
    public final mn3 d;
    public int e = -1;
    public int f = -1;

    public iv3(mn3 mn3Var) {
        this.d = mn3Var;
    }

    @Override // defpackage.qn1
    public final boolean a(RecyclerView recyclerView, o33 o33Var, o33 o33Var2) {
        recyclerView.getClass();
        o33Var.getClass();
        o33Var2.getClass();
        p23 adapter = recyclerView.getAdapter();
        adapter.getClass();
        Enum r0 = ((ln3) ((mn3) adapter).d.get(o33Var2.c())).a;
        return ((r0 instanceof dn3) && r0 == dn3.a) ? false : true;
    }

    @Override // defpackage.qn1
    public final void b(RecyclerView recyclerView, o33 o33Var) {
        int i;
        recyclerView.getClass();
        o33Var.getClass();
        super.b(recyclerView, o33Var);
        int i2 = this.e;
        if (i2 != -1 && (i = this.f) != -1 && i2 != i) {
            mn3 mn3Var = this.d;
            dn3 dn3Var = dn3.a;
            int i3 = 0;
            dn3 dn3Var2 = dn3Var;
            int i4 = 0;
            for (Object obj : mn3Var.d) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    ei4.A();
                    throw null;
                }
                ln3 ln3Var = (ln3) obj;
                if (mn3Var.c(i4) == 1) {
                    dn3Var2 = ln3Var.c;
                } else if (dn3Var2 == dn3Var) {
                    i3++;
                }
                i4 = i5;
            }
            if (i3 == 0) {
                mn3Var.r(2, 1);
            }
        }
        this.f = -1;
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
        this.f = iC2;
        this.d.r(iC, iC2);
    }

    @Override // defpackage.qn1
    public final void u(o33 o33Var) {
        o33Var.getClass();
        int iC = o33Var.c();
        this.d.r(iC, r1.d.size() - 1);
    }
}
