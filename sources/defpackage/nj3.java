package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nj3 implements vd0 {
    public final int a;
    public final dg b;
    public final dg c;
    public final dg d;
    public final boolean e;

    public nj3(String str, int i, dg dgVar, dg dgVar2, dg dgVar3, boolean z) {
        this.a = i;
        this.b = dgVar;
        this.c = dgVar2;
        this.d = dgVar3;
        this.e = z;
    }

    @Override // defpackage.vd0
    public final md0 a(u12 u12Var, f12 f12Var, pr prVar) {
        return new o34(prVar, this);
    }

    public final String toString() {
        return "Trim Path: {start: " + this.b + ", end: " + this.c + ", offset: " + this.d + "}";
    }
}
