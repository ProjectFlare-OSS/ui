package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uk2 extends zk2 {
    public static final uk2 c = new uk2(1, 0, 2);

    @Override // defpackage.zk2
    public final void a(y40 y40Var, il ilVar, rn3 rn3Var, x43 x43Var, al2 al2Var) {
        int iD = y40Var.d(0);
        int i = rn3Var.v;
        int iM = rn3Var.M(rn3Var.b, rn3Var.r(i));
        int iG = rn3Var.g(rn3Var.b, rn3Var.r(i + 1));
        for (int iMax = Math.max(iM, iG - iD); iMax < iG; iMax++) {
            Object obj = rn3Var.c[rn3Var.h(iMax)];
            if (obj instanceof z43) {
                x43Var.f((z43) obj);
            } else if (obj instanceof x13) {
                ((x13) obj).c();
            }
        }
        if (iD <= 0) {
            s90.a("Check failed");
        }
        int i2 = rn3Var.v;
        int iM2 = rn3Var.M(rn3Var.b, rn3Var.r(i2));
        int iG2 = rn3Var.g(rn3Var.b, rn3Var.r(i2 + 1)) - iD;
        if (iG2 < iM2) {
            s90.a("Check failed");
        }
        rn3Var.I(iG2, iD, i2);
        int i3 = rn3Var.i;
        if (i3 >= iM2) {
            rn3Var.i = i3 - iD;
        }
    }
}
