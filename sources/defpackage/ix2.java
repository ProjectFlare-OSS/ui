package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ix2 {
    public static final hx2 Companion = new hx2();
    public final int a;
    public final String b;

    public /* synthetic */ ix2(int i, String str, int i2) {
        if (3 != (i & 3)) {
            q74.Y(i, 3, gx2.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ix2)) {
            return false;
        }
        ix2 ix2Var = (ix2) obj;
        return this.a == ix2Var.a && um1.d(this.b, ix2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProcessData(pid=");
        sb.append(this.a);
        sb.append(", uuid=");
        return s82.t(sb, this.b, ')');
    }

    public ix2(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
