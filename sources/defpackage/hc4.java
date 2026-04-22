package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hc4 implements j31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ jc4 b;

    public /* synthetic */ hc4(jc4 jc4Var, int i) {
        this.a = i;
        this.b = jc4Var;
    }

    @Override // defpackage.j31
    public final Object emit(Object obj, ee0 ee0Var) throws Throwable {
        int i = this.a;
        y44 y44Var = y44.a;
        jc4 jc4Var = this.b;
        switch (i) {
            case 0:
                ((st) jc4Var.a.b).d = ((Boolean) obj).booleanValue();
                return y44Var;
            default:
                nm0 nm0Var = pp0.a;
                Object objP0 = mk5.p0(v22.a, new fl((et) obj, jc4Var, null, 17), ee0Var);
                return objP0 == lf0.a ? objP0 : y44Var;
        }
    }
}
