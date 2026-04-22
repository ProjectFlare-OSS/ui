package ads_mobile_sdk;

import defpackage.d25;
import defpackage.pk4;
import defpackage.pl3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uz1 implements d25 {
    public final String a;
    public final String b;
    public final String c;

    public uz1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        pl3Var.getClass();
        pl3Var.t0 = this.a;
        pl3Var.v0 = this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uz1)) {
            return false;
        }
        uz1 uz1Var = (uz1) obj;
        return defpackage.um1.d(this.a, uz1Var.a) && defpackage.um1.d(this.b, uz1Var.b) && defpackage.um1.d(this.c, uz1Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        return pk4.p(pk4.t("OmidSignal(omidVersion=", str, ", clientOmidVersion=", str2, ", omidPartnerName="), this.c, ")");
    }
}
