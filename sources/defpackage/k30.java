package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k30 implements vd0 {
    public final String a;
    public final mg b;
    public final cg c;
    public final boolean d;
    public final boolean e;

    public k30(String str, mg mgVar, cg cgVar, boolean z, boolean z2) {
        this.a = str;
        this.b = mgVar;
        this.c = cgVar;
        this.d = z;
        this.e = z2;
    }

    @Override // defpackage.vd0
    public final md0 a(u12 u12Var, f12 f12Var, pr prVar) {
        return new ru0(u12Var, prVar, this);
    }
}
