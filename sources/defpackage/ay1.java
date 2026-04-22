package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ay1 {
    public final int a;
    public final xx1 b;
    public final zx1 c;
    public final yx1 d;
    public pd2 e;

    public ay1(int i, xx1 xx1Var, zx1 zx1Var, yx1 yx1Var, pd2 pd2Var, int i2) {
        xx1Var = (i2 & 2) != 0 ? null : xx1Var;
        zx1Var = (i2 & 4) != 0 ? null : zx1Var;
        yx1Var = (i2 & 8) != 0 ? null : yx1Var;
        pd2Var = (i2 & 16) != 0 ? null : pd2Var;
        this.a = i;
        this.b = xx1Var;
        this.c = zx1Var;
        this.d = yx1Var;
        this.e = pd2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ay1)) {
            return false;
        }
        ay1 ay1Var = (ay1) obj;
        return this.a == ay1Var.a && um1.d(this.b, ay1Var.b) && um1.d(this.c, ay1Var.c) && um1.d(this.d, ay1Var.d) && um1.d(this.e, ay1Var.e);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        xx1 xx1Var = this.b;
        int iHashCode2 = (iHashCode + (xx1Var == null ? 0 : xx1Var.hashCode())) * 31;
        zx1 zx1Var = this.c;
        int iHashCode3 = (iHashCode2 + (zx1Var == null ? 0 : zx1Var.hashCode())) * 31;
        yx1 yx1Var = this.d;
        int iHashCode4 = (iHashCode3 + (yx1Var == null ? 0 : yx1Var.a.hashCode())) * 31;
        pd2 pd2Var = this.e;
        return iHashCode4 + (pd2Var != null ? pd2Var.hashCode() : 0);
    }

    public final String toString() {
        return "ListItemDataStyle(viewType=" + this.a + ", customStyleListItemData=" + this.b + ", sortFilterListItemData=" + this.c + ", loadFailedListItemData=" + this.d + ", adData=" + this.e + ")";
    }
}
