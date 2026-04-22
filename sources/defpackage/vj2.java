package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vj2 extends zk2 {
    public static final vj2 c = new vj2(0, 2, 1);

    @Override // defpackage.zk2
    public final void a(y40 y40Var, il ilVar, rn3 rn3Var, x43 x43Var, al2 al2Var) {
        am1 am1Var = (am1) y40Var.e(1);
        int i = am1Var != null ? am1Var.a : 0;
        h10 h10Var = (h10) y40Var.e(0);
        if (i > 0) {
            yt ytVar = new yt();
            ytVar.c = ilVar;
            ytVar.a = i;
            ilVar = ytVar;
        }
        h10Var.G(ilVar, rn3Var, x43Var, al2Var != null ? new l92(9, al2Var, rn3Var) : null);
    }
}
