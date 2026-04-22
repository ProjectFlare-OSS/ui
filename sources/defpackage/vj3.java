package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vj3 extends r2 {
    public long a;
    public rz b;

    @Override // defpackage.r2
    public final boolean a(q2 q2Var) {
        uj3 uj3Var = (uj3) q2Var;
        if (this.a >= 0) {
            return false;
        }
        long j = uj3Var.i;
        if (j < uj3Var.j) {
            uj3Var.j = j;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.r2
    public final ee0[] b(q2 q2Var) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((uj3) q2Var).u(j);
    }
}
