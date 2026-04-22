package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vt3 {
    public final int a;
    public final Integer b;
    public final boolean c;

    public /* synthetic */ vt3(int i, Integer num, int i2) {
        this(i, (i2 & 2) != 0 ? null : num, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vt3)) {
            return false;
        }
        vt3 vt3Var = (vt3) obj;
        return this.a == vt3Var.a && um1.d(this.b, vt3Var.b) && this.c == vt3Var.c;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Integer num = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StyleLogoData(logo=");
        sb.append(this.a);
        sb.append(", color=");
        sb.append(this.b);
        sb.append(", tintLogo=");
        return s82.u(sb, this.c, ")");
    }

    public vt3(int i, Integer num, boolean z) {
        this.a = i;
        this.b = num;
        this.c = z;
    }
}
