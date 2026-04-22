package ads_mobile_sdk;

import defpackage.d25;
import defpackage.pk4;
import defpackage.pl3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m12 implements d25 {
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public m12(String str, String str2, Integer num, String str3, String str4, String str5, String str6) {
        str.getClass();
        str6.getClass();
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        pl3Var.getClass();
        pl3Var.w0 = this.a;
        pl3Var.z0 = this.b;
        pl3Var.x0 = this.c;
        pl3Var.A0 = this.d;
        pl3Var.F1 = this.e;
        pl3Var.G1 = this.f;
        pl3Var.y0 = this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m12)) {
            return false;
        }
        m12 m12Var = (m12) obj;
        return defpackage.um1.d(this.a, m12Var.a) && defpackage.um1.d(this.b, m12Var.b) && defpackage.um1.d(this.c, m12Var.c) && defpackage.um1.d(this.d, m12Var.d) && defpackage.um1.d(this.e, m12Var.e) && defpackage.um1.d(this.f, m12Var.f) && defpackage.um1.d(this.g, m12Var.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        return this.g.hashCode() + ((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        Integer num = this.c;
        String str3 = this.d;
        String str4 = this.e;
        String str5 = this.f;
        String str6 = this.g;
        StringBuilder sbT = pk4.t("PackageInfoSignal(packageName=", str, ", versionName=", str2, ", versionCode=");
        sbT.append(num);
        sbT.append(", displayLabel=");
        sbT.append(str3);
        sbT.append(", installerPackage=");
        pk4.u(sbT, str4, ", initiatorPackage=", str5, ", appName=");
        return pk4.p(sbT, str6, ")");
    }
}
