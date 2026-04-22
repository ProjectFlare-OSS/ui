package ads_mobile_sdk;

import defpackage.cw0;
import defpackage.pk4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vl2 {
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final List e;

    public vl2(String str, String str2, boolean z, boolean z2, List list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = z2;
        this.e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vl2)) {
            return false;
        }
        vl2 vl2Var = (vl2) obj;
        return defpackage.um1.d(this.a, vl2Var.a) && defpackage.um1.d(this.b, vl2Var.b) && this.c == vl2Var.c && this.d == vl2Var.d && defpackage.um1.d(this.e, vl2Var.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final int hashCode() {
        int iC = defpackage.rd.c(this.b, this.a.hashCode() * 31);
        boolean z = this.c;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iC + r1) * 31;
        boolean z2 = this.d;
        return this.e.hashCode() + ((i + (z2 ? 1 : z2)) * 31);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        boolean z = this.c;
        boolean z2 = this.d;
        List list = this.e;
        StringBuilder sbT = pk4.t("SafeBrowsingConfig(clickString=", str, ", reportUrl=", str2, ", nonMaliciousReportingEnabled=");
        sbT.append(z);
        sbT.append(", autoClickProtectionEnabled=");
        sbT.append(z2);
        sbT.append(", allowedHeaders=");
        sbT.append(list);
        sbT.append(")");
        return sbT.toString();
    }

    public /* synthetic */ vl2() {
        this("", "", false, false, cw0.a);
    }
}
