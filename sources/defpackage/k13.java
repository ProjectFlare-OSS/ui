package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k13 implements xq3, i31, r91 {
    public final /* synthetic */ zq3 a;

    public k13(zq3 zq3Var) {
        this.a = zq3Var;
    }

    @Override // defpackage.r91
    public final i31 a(ye0 ye0Var, int i, gx gxVar) {
        return (((i < 0 || i >= 2) && i != -2) || gxVar != gx.b) ? vl5.p(this, ye0Var, i, gxVar) : this;
    }

    @Override // defpackage.i31
    public final Object collect(j31 j31Var, ee0 ee0Var) throws Throwable {
        this.a.collect(j31Var, ee0Var);
        return lf0.a;
    }

    @Override // defpackage.xq3
    public final Object getValue() {
        return this.a.getValue();
    }
}
