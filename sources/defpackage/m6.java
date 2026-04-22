package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m6 {

    @wg3("width")
    public final int a;

    @wg3("height")
    public final int b;

    @wg3("is_fluid_height")
    public final boolean c;

    public m6(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m6)) {
            return false;
        }
        m6 m6Var = (m6) obj;
        return this.a == m6Var.a && this.b == m6Var.b && this.c == m6Var.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final int hashCode() {
        int iB = as4.b(this.b, Integer.hashCode(this.a) * 31);
        boolean z = this.c;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return iB + r2;
    }

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        return s82.u(s82.v(i, i2, "AdSizeBundle(width=", ", height=", ", isFluid="), this.c, ")");
    }
}
