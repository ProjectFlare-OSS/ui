package ads_mobile_sdk;

import defpackage.d25;
import defpackage.pk4;
import defpackage.pl3;
import defpackage.s82;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zi0 implements d25 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;

    public zi0(String str, String str2, String str3, String str4, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        pl3Var.getClass();
        if (this.e) {
            String str = this.a;
            if (str == null) {
                str = "";
            }
            pl3Var.E0 = str;
            String str2 = this.b;
            if (str2 == null) {
                str2 = "";
            }
            pl3Var.F0 = str2;
            String str3 = this.c;
            pl3Var.G0 = str3 != null ? str3 : "";
            pl3Var.H0 = this.d;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zi0)) {
            return false;
        }
        zi0 zi0Var = (zi0) obj;
        return defpackage.um1.d(this.a, zi0Var.a) && defpackage.um1.d(this.b, zi0Var.b) && defpackage.um1.d(this.c, zi0Var.c) && defpackage.um1.d(this.d, zi0Var.d) && this.e == zi0Var.e;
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
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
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
        String str3 = this.c;
        String str4 = this.d;
        boolean z = this.e;
        StringBuilder sbT = pk4.t("FirebaseAnalyticsSignal(firebaseAppId=", str, ", firebaseAppInstanceId=", str2, ", firebaseAdEventId=");
        pk4.u(sbT, str3, ", firebaseAppIdOrigin=", str4, ", isFirebaseIntegrationEnabled=");
        return s82.u(sbT, z, ")");
    }
}
