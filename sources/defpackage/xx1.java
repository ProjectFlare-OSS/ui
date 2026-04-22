package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xx1 {
    public final ys3 a;
    public final kh0 b;
    public final xs3 c;

    public xx1(ys3 ys3Var, kh0 kh0Var, xs3 xs3Var) {
        kh0Var.getClass();
        this.a = ys3Var;
        this.b = kh0Var;
        this.c = xs3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xx1)) {
            return false;
        }
        xx1 xx1Var = (xx1) obj;
        return this.a.equals(xx1Var.a) && um1.d(this.b, xx1Var.b) && this.c == xx1Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ListItemDataCustomStyle(styleDataEntityResponse=" + this.a + ", itemClickListener=" + this.b + ", premiumType=" + this.c + ")";
    }
}
