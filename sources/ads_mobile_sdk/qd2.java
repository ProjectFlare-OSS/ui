package ads_mobile_sdk;

import defpackage.pk4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qd2 {
    public String a;
    public String b;
    public rh2 c;
    public String d;
    public String e;

    public qd2(String str, String str2, rh2 rh2Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        rh2Var.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = rh2Var;
        this.d = str3;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qd2)) {
            return false;
        }
        qd2 qd2Var = (qd2) obj;
        return defpackage.um1.d(this.a, qd2Var.a) && defpackage.um1.d(this.b, qd2Var.b) && this.c == qd2Var.c && defpackage.um1.d(this.d, qd2Var.d) && defpackage.um1.d(this.e, qd2Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + defpackage.rd.c(this.d, (this.c.hashCode() + defpackage.rd.c(this.b, this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        rh2 rh2Var = this.c;
        String str3 = this.d;
        String str4 = this.e;
        StringBuilder sbT = pk4.t("PublisherRequestTraceMeta(publisherRequestId=", str, ", adUnitId=", str2, ", publisherRequestType=");
        sbT.append(rh2Var);
        sbT.append(", signalGenerationRequestId=");
        sbT.append(str3);
        sbT.append(", preloadId=");
        return pk4.p(sbT, str4, ")");
    }

    public /* synthetic */ qd2() {
        this("", "", rh2.d, "", "");
    }
}
