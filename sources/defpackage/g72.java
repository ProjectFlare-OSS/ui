package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g72 extends q74 {
    public final int k;
    public final String l;
    public final String m;

    public g72(int i, String str, String str2) {
        str.getClass();
        this.k = i;
        this.l = str;
        this.m = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g72)) {
            return false;
        }
        g72 g72Var = (g72) obj;
        return this.k == g72Var.k && um1.d(this.l, g72Var.l) && this.m.equals(g72Var.m);
    }

    public final int hashCode() {
        return this.m.hashCode() + rd.c(this.l, Integer.hashCode(this.k) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediationAdError(code=");
        sb.append(this.k);
        sb.append(", message=");
        sb.append(this.l);
        sb.append(", domain=");
        return pk4.p(sb, this.m, ")");
    }
}
