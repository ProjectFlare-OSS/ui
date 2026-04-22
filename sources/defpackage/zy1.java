package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zy1 extends q74 {
    public final yy1 k;
    public final String l;
    public final e73 m;

    public zy1(yy1 yy1Var, String str, e73 e73Var) {
        yy1Var.getClass();
        str.getClass();
        this.k = yy1Var;
        this.l = str;
        this.m = e73Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zy1)) {
            return false;
        }
        zy1 zy1Var = (zy1) obj;
        return this.k == zy1Var.k && um1.d(this.l, zy1Var.l) && um1.d(this.m, zy1Var.m);
    }

    public final int hashCode() {
        int iC = rd.c(this.l, this.k.hashCode() * 31);
        e73 e73Var = this.m;
        return iC + (e73Var == null ? 0 : e73Var.hashCode());
    }

    public final String toString() {
        return "LoadAdError(code=" + this.k + ", message=" + this.l + ", responseInfo=" + this.m + ")";
    }
}
