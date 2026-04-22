package ads_mobile_sdk;

import defpackage.pk4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wi0 {
    public final String a;
    public final String b;
    public final String c;

    public wi0(String str, String str2, String str3) {
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wi0)) {
            return false;
        }
        wi0 wi0Var = (wi0) obj;
        return defpackage.um1.d(this.a, wi0Var.a) && defpackage.um1.d(this.b, wi0Var.b) && defpackage.um1.d(this.c, wi0Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return this.c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        return pk4.p(pk4.t("FirebaseAnalyticsIds(firebaseAppId=", str, ", firebaseAppInstanceId=", str2, ", firebaseAdEventId="), this.c, ")");
    }
}
