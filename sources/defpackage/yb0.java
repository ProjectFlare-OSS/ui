package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yb0 extends zb0 {
    public final f83 e;
    public final f83 f;
    public final float[] g;

    public yb0(f83 f83Var, f83 f83Var2) {
        float[] fArrX;
        super(f83Var2, f83Var, f83Var2, null);
        this.e = f83Var;
        this.f = f83Var2;
        float[] fArr = (float[]) b93.e.b;
        md4 md4Var = f83Var.d;
        float[] fArr2 = f83Var.i;
        md4 md4Var2 = f83Var2.d;
        float[] fArr3 = f83Var2.j;
        if (d55.k(md4Var, md4Var2)) {
            fArrX = d55.x(fArr3, fArr2);
        } else {
            float[] fArrA = md4Var.a();
            float[] fArrA2 = md4Var2.a();
            md4 md4Var3 = rd.h;
            fArrX = d55.x(d55.k(md4Var2, md4Var3) ? fArr3 : d55.w(d55.x(d55.j(fArr, fArrA2, new float[]{0.964212f, 1.0f, 0.825188f}), f83Var2.i)), d55.k(md4Var, md4Var3) ? fArr2 : d55.x(d55.j(fArr, fArrA, new float[]{0.964212f, 1.0f, 0.825188f}), fArr2));
        }
        this.g = fArrX;
    }

    @Override // defpackage.zb0
    public final long a(long j) {
        float fH = s50.h(j);
        float fG = s50.g(j);
        float fE = s50.e(j);
        float fD = s50.d(j);
        b83 b83Var = this.e.n;
        float fE2 = (float) b83Var.e(fH);
        float fE3 = (float) b83Var.e(fG);
        float fE4 = (float) b83Var.e(fE);
        float[] fArr = this.g;
        float f = (fArr[6] * fE4) + (fArr[3] * fE3) + (fArr[0] * fE2);
        float f2 = (fArr[7] * fE4) + (fArr[4] * fE3) + (fArr[1] * fE2);
        float f3 = (fArr[8] * fE4) + (fArr[5] * fE3) + (fArr[2] * fE2);
        f83 f83Var = this.f;
        float fE5 = (float) f83Var.l.e(f);
        b83 b83Var2 = f83Var.l;
        return wx4.a(fE5, (float) b83Var2.e(f2), (float) b83Var2.e(f3), fD, f83Var);
    }
}
