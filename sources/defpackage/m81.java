package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m81 extends q74 {
    public final int k;
    public final String l;

    public m81(int i, String str) {
        if (i == 0) {
            throw null;
        }
        this.k = i;
        this.l = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m81)) {
            return false;
        }
        m81 m81Var = (m81) obj;
        return this.k == m81Var.k && this.l.equals(m81Var.l);
    }

    public final int hashCode() {
        return s82.k(nm4.q(this.k) * 31, this.l, 31);
    }

    public final String toString() {
        return "FullScreenContentError(code=" + nm4.r(this.k) + ", message=" + this.l + ", mediationAdError=null)";
    }
}
