package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wn2 {
    public final String a;
    public final defpackage.fq1 b;

    public wn2(defpackage.fq1 fq1Var, String str) {
        str.getClass();
        this.a = str;
        this.b = fq1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wn2)) {
            return false;
        }
        wn2 wn2Var = (wn2) obj;
        return defpackage.um1.d(this.a, wn2Var.a) && defpackage.um1.d(this.b, wn2Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        defpackage.fq1 fq1Var = this.b;
        return iHashCode + (fq1Var == null ? 0 : fq1Var.a.hashCode());
    }

    public final String toString() {
        return "Action(name=" + this.a + ", info=" + this.b + ")";
    }
}
