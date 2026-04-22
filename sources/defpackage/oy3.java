package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oy3 {
    public final gp3 a;
    public final gp3 b;
    public final gp3 c;
    public final gp3 d;

    public oy3(gp3 gp3Var, gp3 gp3Var2, gp3 gp3Var3, gp3 gp3Var4) {
        this.a = gp3Var;
        this.b = gp3Var2;
        this.c = gp3Var3;
        this.d = gp3Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof oy3)) {
            return false;
        }
        oy3 oy3Var = (oy3) obj;
        return um1.d(this.a, oy3Var.a) && um1.d(this.b, oy3Var.b) && um1.d(this.c, oy3Var.c) && um1.d(this.d, oy3Var.d);
    }

    public final int hashCode() {
        gp3 gp3Var = this.a;
        int iHashCode = (gp3Var != null ? gp3Var.hashCode() : 0) * 31;
        gp3 gp3Var2 = this.b;
        int iHashCode2 = (iHashCode + (gp3Var2 != null ? gp3Var2.hashCode() : 0)) * 31;
        gp3 gp3Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (gp3Var3 != null ? gp3Var3.hashCode() : 0)) * 31;
        gp3 gp3Var4 = this.d;
        return iHashCode3 + (gp3Var4 != null ? gp3Var4.hashCode() : 0);
    }
}
