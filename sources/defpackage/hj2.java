package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hj2 {
    public final int a;
    public final int b;
    public final int c;
    public final float d;
    public final float e;

    public hj2(int i, int i2, int i3, float f, float f2) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        this.e = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hj2)) {
            return false;
        }
        hj2 hj2Var = (hj2) obj;
        return this.a == hj2Var.a && this.b == hj2Var.b && this.c == hj2Var.c && Float.compare(this.d, hj2Var.d) == 0 && Float.compare(this.e, hj2Var.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + s82.j(pk4.e(this.c, pk4.e(this.b, Integer.hashCode(this.a) * 31, 31), 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sbV = s82.v(this.a, this.b, "ThemeConfig(textColor=", ", accentColor=", ", backgroundColor=");
        sbV.append(this.c);
        sbV.append(", cornerRadius=");
        sbV.append(this.d);
        sbV.append(", elevation=");
        sbV.append(this.e);
        sbV.append(")");
        return sbV.toString();
    }
}
