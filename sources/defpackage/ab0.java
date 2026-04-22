package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ab0 {

    @wg3("app_id")
    public final String a;

    @wg3("ad_unit_id")
    public final String b;

    @wg3("is_init")
    public final boolean c;

    @wg3("pn")
    public final String d;

    @wg3("version")
    public final Integer e;

    @wg3("js")
    public final String f;

    @wg3("experiment_ids")
    public final String g;

    public ab0(String str, String str2, boolean z, String str3, Integer num, String str4, String str5) {
        str.getClass();
        str4.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = str3;
        this.e = num;
        this.f = str4;
        this.g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ab0)) {
            return false;
        }
        ab0 ab0Var = (ab0) obj;
        return um1.d(this.a, ab0Var.a) && um1.d(this.b, ab0Var.b) && this.c == ab0Var.c && um1.d(this.d, ab0Var.d) && um1.d(this.e, ab0Var.e) && um1.d(this.f, ab0Var.f) && um1.d(this.g, ab0Var.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z = this.c;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int iC = rd.c(this.d, (iHashCode2 + r1) * 31);
        Integer num = this.e;
        return this.g.hashCode() + rd.c(this.f, (iC + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        boolean z = this.c;
        String str3 = this.d;
        Integer num = this.e;
        String str4 = this.f;
        String str5 = this.g;
        StringBuilder sbT = pk4.t("ConfigLoaderRequest(appId=", str, ", adUnitId=", str2, ", isCalledFromInit=");
        sbT.append(z);
        sbT.append(", packageName=");
        sbT.append(str3);
        sbT.append(", versionCode=");
        sbT.append(num);
        sbT.append(", afmaVersion=");
        sbT.append(str4);
        sbT.append(", experimentIds=");
        return pk4.p(sbT, str5, ")");
    }
}
