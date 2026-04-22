package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g01 extends w92 implements vt1 {
    public ip0 p;
    public float q;

    @Override // defpackage.vt1
    public final s02 l(t02 t02Var, p52 p52Var, long j) {
        int iG;
        int iE;
        int iD;
        int i;
        int i2 = (int) (j & 3);
        if (!((((1 << (((((i2 & 2) >> 1) * 3) + ((i2 & 1) << 1)) + 13)) - 1) & ((int) (j >> 33))) != 0) || this.p == ip0.a) {
            iG = dd0.g(j);
            iE = dd0.e(j);
        } else {
            int iRound = Math.round(dd0.e(j) * this.q);
            int iG2 = dd0.g(j);
            iG = dd0.e(j);
            if (iRound < iG2) {
                iRound = iG2;
            }
            if (iRound <= iG) {
                iG = iRound;
            }
            iE = iG;
        }
        int i3 = (int) (3 & j);
        int i4 = (((i3 & 2) >> 1) * 3) + ((i3 & 1) << 1);
        if (!((((int) (j >> (i4 + 46))) & ((1 << (18 - i4)) - 1)) != 0) || this.p == ip0.b) {
            int iF = dd0.f(j);
            int iD2 = dd0.d(j);
            iD = iF;
            i = iD2;
        } else {
            int iRound2 = Math.round(dd0.d(j) * this.q);
            int iF2 = dd0.f(j);
            iD = dd0.d(j);
            if (iRound2 < iF2) {
                iRound2 = iF2;
            }
            if (iRound2 <= iD) {
                iD = iRound2;
            }
            i = iD;
        }
        rs2 rs2VarP = p52Var.p(gd0.a(iG, iE, iD, i));
        return t02Var.k0(rs2VarP.b, rs2VarP.c, dw0.a, new f01(rs2VarP, 0));
    }
}
