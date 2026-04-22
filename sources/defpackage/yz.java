package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yz {
    public un0 a;
    public ut1 b;
    public xz c;
    public long d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yz) {
            yz yzVar = (yz) obj;
            return um1.d(this.a, yzVar.a) && this.b == yzVar.b && um1.d(this.c, yzVar.c) && this.d == yzVar.d;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("DrawParams(density=");
        sb.append(this.a);
        sb.append(", layoutDirection=");
        sb.append(this.b);
        sb.append(", canvas=");
        sb.append(this.c);
        sb.append(", size=");
        long j = this.d;
        if (j != 9205357640488583168L) {
            str = "Size(" + d55.E(Float.intBitsToFloat((int) (j >> 32))) + ", " + d55.E(Float.intBitsToFloat((int) (j & 4294967295L))) + ')';
        } else {
            str = "Size.Unspecified";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
