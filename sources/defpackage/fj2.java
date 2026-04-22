package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fj2 {
    public final hj2 a;
    public final ij2 b;

    public fj2(hj2 hj2Var, ij2 ij2Var) {
        this.a = hj2Var;
        this.b = ij2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fj2)) {
            return false;
        }
        fj2 fj2Var = (fj2) obj;
        return this.a.equals(fj2Var.a) && this.b.equals(fj2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Config(themeConfig=" + this.a + ", windowConfig=" + this.b + ")";
    }
}
