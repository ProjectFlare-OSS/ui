package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bh4 {
    public int a;
    public int b;
    public int c;
    public int d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bh4)) {
            return false;
        }
        bh4 bh4Var = (bh4) obj;
        return this.a == bh4Var.a && this.b == bh4Var.b && this.c == bh4Var.c && this.d == bh4Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + pk4.e(this.c, pk4.e(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        StringBuilder sbV = s82.v(i, i2, "CachedState(currentValue=", ", maxValue=", ", valuePct=");
        sbV.append(i3);
        sbV.append(", iconRes=");
        sbV.append(i4);
        sbV.append(")");
        return sbV.toString();
    }
}
