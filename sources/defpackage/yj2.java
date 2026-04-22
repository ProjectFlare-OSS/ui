package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yj2 extends zk2 {
    public static final yj2 c = new yj2(0, 2, 1);

    @Override // defpackage.zk2
    public final void a(y40 y40Var, il ilVar, rn3 rn3Var, x43 x43Var, al2 al2Var) {
        int i;
        am1 am1Var = (am1) y40Var.e(0);
        int iC = rn3Var.c((pb) y40Var.e(1));
        if (rn3Var.t >= iC) {
            s90.a("Check failed");
        }
        cf1.G(rn3Var, ilVar, iC);
        int i2 = rn3Var.t;
        int iD = rn3Var.v;
        while (iD >= 0 && !rn3Var.y(iD)) {
            iD = rn3Var.D(rn3Var.b, iD);
        }
        int iU = iD + 1;
        int iK = 0;
        while (iU < i2) {
            if (rn3Var.v(i2, iU)) {
                if (rn3Var.y(iU)) {
                    iK = 0;
                }
                iU++;
            } else {
                iK += rn3Var.y(iU) ? 1 : rn3Var.b[(rn3Var.r(iU) * 5) + 1] & 67108863;
                iU += rn3Var.u(iU);
            }
        }
        while (true) {
            i = rn3Var.t;
            if (i >= iC) {
                break;
            }
            if (rn3Var.v(iC, i)) {
                int i3 = rn3Var.t;
                if (i3 < rn3Var.u && (rn3Var.b[(rn3Var.r(i3) * 5) + 1] & 1073741824) != 0) {
                    ilVar.b(rn3Var.C(rn3Var.t));
                    iK = 0;
                }
                rn3Var.O();
            } else {
                iK += rn3Var.K();
            }
        }
        if (i != iC) {
            s90.a("Check failed");
        }
        am1Var.a = iK;
    }
}
