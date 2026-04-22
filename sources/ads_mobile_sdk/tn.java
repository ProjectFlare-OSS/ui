package ads_mobile_sdk;

import defpackage.dv4;
import defpackage.pk4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tn {
    public static final dv4 h = new dv4();
    public final List a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;
    public String f;
    public final List g;

    public tn(List list, String str, String str2, boolean z, String str3, String str4, List list2) {
        str3.getClass();
        this.a = list;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = str3;
        this.f = str4;
        this.g = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tn)) {
            return false;
        }
        tn tnVar = (tn) obj;
        return defpackage.um1.d(this.a, tnVar.a) && defpackage.um1.d(this.b, tnVar.b) && defpackage.um1.d(this.c, tnVar.c) && this.d == tnVar.d && defpackage.um1.d(this.e, tnVar.e) && defpackage.um1.d(this.f, tnVar.f) && defpackage.um1.d(this.g, tnVar.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        boolean z = this.d;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int iC = defpackage.rd.c(this.e, (iHashCode3 + r2) * 31);
        String str3 = this.f;
        int iHashCode4 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        List list2 = this.g;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        List list = this.a;
        String str = this.b;
        String str2 = this.c;
        boolean z = this.d;
        String str3 = this.e;
        String str4 = this.f;
        List list2 = this.g;
        StringBuilder sb = new StringBuilder("BuildAdUrlResult(errors=");
        sb.append(list);
        sb.append(", baseUri=");
        sb.append(str);
        sb.append(", postParameters=");
        sb.append(str2);
        sb.append(", includeCookies=");
        sb.append(z);
        sb.append(", url=");
        pk4.u(sb, str3, ", queryWithFlattenedBlobParams=", str4, ", csrbErrors=");
        sb.append(list2);
        sb.append(")");
        return sb.toString();
    }
}
