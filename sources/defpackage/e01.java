package defpackage;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e01 extends aa2 {
    public final ip0 a;

    public e01(ip0 ip0Var) {
        this.a = ip0Var;
    }

    @Override // defpackage.aa2
    public final w92 d() {
        g01 g01Var = new g01();
        g01Var.p = this.a;
        g01Var.q = 1.0f;
        return g01Var;
    }

    @Override // defpackage.aa2
    public final void e(w92 w92Var) {
        g01 g01Var = (g01) w92Var;
        g01Var.p = this.a;
        g01Var.q = 1.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e01) {
            return this.a == ((e01) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + (this.a.hashCode() * 31);
    }
}
