package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uj2 extends zk2 {
    public static final uj2 c = new uj2(0, 2, 1);

    @Override // defpackage.zk2
    public final void a(y40 y40Var, il ilVar, rn3 rn3Var, x43 x43Var, al2 al2Var) {
        pb pbVar = (pb) y40Var.e(0);
        Object objE = y40Var.e(1);
        if (objE instanceof z43) {
            z43 z43Var = (z43) objE;
            ((wc2) x43Var.d).b(z43Var);
            ((mc2) x43Var.g).a(z43Var);
        }
        if (rn3Var.n != 0) {
            s90.a("Can only append a slot if not current inserting");
        }
        int i = rn3Var.i;
        int i2 = rn3Var.j;
        int iC = rn3Var.c(pbVar);
        int iG = rn3Var.g(rn3Var.b, rn3Var.r(iC + 1));
        rn3Var.i = iG;
        rn3Var.j = iG;
        rn3Var.x(1, iC);
        if (i >= iG) {
            i++;
            i2++;
        }
        rn3Var.c[iG] = objE;
        rn3Var.i = i;
        rn3Var.j = i2;
    }
}
