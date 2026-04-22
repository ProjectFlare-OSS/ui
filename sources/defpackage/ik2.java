package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ik2 extends zk2 {
    public static final ik2 c = new ik2(0, 3, 1);

    @Override // defpackage.zk2
    public final void a(y40 y40Var, il ilVar, rn3 rn3Var, x43 x43Var, al2 al2Var) {
        l92 l92Var;
        on3 on3Var = (on3) y40Var.e(1);
        pb pbVar = (pb) y40Var.e(0);
        a21 a21Var = (a21) y40Var.e(2);
        rn3 rn3VarD = on3Var.d();
        if (al2Var != null) {
            try {
                l92Var = new l92(9, al2Var, rn3Var);
            } catch (Throwable th) {
                rn3VarD.e(false);
                throw th;
            }
        } else {
            l92Var = null;
        }
        if (!a21Var.p.I()) {
            s90.a("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        a21Var.o.H(ilVar, rn3VarD, x43Var, l92Var);
        rn3VarD.e(true);
        rn3Var.d();
        pbVar.getClass();
        rn3Var.z(on3Var, on3Var.a(pbVar));
        rn3Var.k();
    }
}
