package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cg1 implements ap3 {
    public final r61 a;
    public boolean b;
    public final /* synthetic */ ig1 c;

    public cg1(ig1 ig1Var) {
        this.c = ig1Var;
        this.a = new r61(ig1Var.c.j());
    }

    @Override // defpackage.ap3
    public long J(ex exVar, long j) throws IOException {
        ig1 ig1Var = this.c;
        exVar.getClass();
        try {
            return ig1Var.c.J(exVar, j);
        } catch (IOException e) {
            ig1Var.b.k();
            this.b();
            throw e;
        }
    }

    public final void b() {
        ig1 ig1Var = this.c;
        int i = ig1Var.e;
        if (i == 6) {
            return;
        }
        if (i != 5) {
            zz0.e(ig1Var.e, "state: ");
            return;
        }
        r61 r61Var = this.a;
        h04 h04Var = r61Var.e;
        r61Var.e = h04.d;
        h04Var.a();
        h04Var.b();
        ig1Var.e = 6;
    }

    @Override // defpackage.ap3
    public final h04 j() {
        return this.a;
    }
}
