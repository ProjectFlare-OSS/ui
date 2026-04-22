package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ij3 implements vd0 {
    public final String a;
    public final int b;
    public final cg c;
    public final boolean d;

    public ij3(String str, int i, cg cgVar, boolean z) {
        this.a = str;
        this.b = i;
        this.c = cgVar;
        this.d = z;
    }

    @Override // defpackage.vd0
    public final md0 a(u12 u12Var, f12 f12Var, pr prVar) {
        return new ri3(u12Var, prVar, this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapePath{name=");
        sb.append(this.a);
        sb.append(", index=");
        return s82.s(sb, this.b, '}');
    }
}
