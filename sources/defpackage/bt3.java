package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bt3 {
    public pd2 a;
    public ay1 b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bt3)) {
            return false;
        }
        bt3 bt3Var = (bt3) obj;
        return um1.d(this.a, bt3Var.a) && um1.d(this.b, bt3Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ay1 ay1Var = this.b;
        return iHashCode + (ay1Var == null ? 0 : ay1Var.hashCode());
    }

    public final String toString() {
        return "AdPlacement(adData=" + this.a + ", listItemData=" + this.b + ")";
    }
}
