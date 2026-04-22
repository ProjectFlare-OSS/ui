package ads_mobile_sdk;

import defpackage.pk4;
import defpackage.s82;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tz0 {
    public final String a;
    public final String b;
    public final defpackage.fq1 c;
    public final String d;
    public final boolean e;

    public tz0(String str, String str2, defpackage.fq1 fq1Var, String str3, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = fq1Var;
        this.d = str3;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tz0)) {
            return false;
        }
        tz0 tz0Var = (tz0) obj;
        return defpackage.um1.d(this.a, tz0Var.a) && defpackage.um1.d(this.b, tz0Var.b) && defpackage.um1.d(this.c, tz0Var.c) && defpackage.um1.d(this.d, tz0Var.d) && this.e == tz0Var.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        defpackage.fq1 fq1Var = this.c;
        int iHashCode3 = (iHashCode2 + (fq1Var == null ? 0 : fq1Var.a.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        boolean z = this.e;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        return iHashCode4 + r3;
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        defpackage.fq1 fq1Var = this.c;
        String str3 = this.d;
        boolean z = this.e;
        StringBuilder sbT = pk4.t("InlineAd(html=", str, ", baseUrl=", str2, ", adJson=");
        sbT.append(fq1Var);
        sbT.append(", adConfigKey=");
        sbT.append(str3);
        sbT.append(", hasMultiAdConfigKey=");
        return s82.u(sbT, z, ")");
    }
}
