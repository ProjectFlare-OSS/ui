package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bx1 extends dx1 {
    public final String a;
    public final oy3 b;

    public bx1(String str, oy3 oy3Var) {
        this.a = str;
        this.b = oy3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bx1)) {
            return false;
        }
        bx1 bx1Var = (bx1) obj;
        return this.a.equals(bx1Var.a) && um1.d(this.b, bx1Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        oy3 oy3Var = this.b;
        return (iHashCode + (oy3Var != null ? oy3Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return s82.t(new StringBuilder("LinkAnnotation.Clickable(tag="), this.a, ')');
    }
}
