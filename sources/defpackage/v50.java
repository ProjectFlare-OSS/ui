package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v50 {
    public tt3 a;
    public int b;
    public final ec1 c;

    public v50(tt3 tt3Var, int i, ec1 ec1Var) {
        this.a = tt3Var;
        this.b = i;
        this.c = ec1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v50)) {
            return false;
        }
        v50 v50Var = (v50) obj;
        return this.a == v50Var.a && this.b == v50Var.b && this.c.equals(v50Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + pk4.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ColorData(colorType=" + this.a + ", primaryAccentColor=" + this.b + ", gradientData=" + this.c + ")";
    }
}
