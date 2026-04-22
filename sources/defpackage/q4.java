package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q4 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;

    public q4(boolean z, int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q4)) {
            return false;
        }
        q4 q4Var = (q4) obj;
        return this.a == q4Var.a && this.b == q4Var.b && this.c == q4Var.c && this.d == q4Var.d && this.e == q4Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + pk4.e(this.d, pk4.e(this.c, pk4.e(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbV = s82.v(this.a, this.b, "ActionListData(type=", ", textRes=", ", iconRes=");
        sbV.append(this.c);
        sbV.append(", minApi=");
        sbV.append(this.d);
        sbV.append(", requiresPremium=");
        return s82.u(sbV, this.e, ")");
    }
}
