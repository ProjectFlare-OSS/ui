package ads_mobile_sdk;

import defpackage.pk4;
import defpackage.wg3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tk2 {

    @wg3("name")
    public final String a;

    @wg3("adapter_version")
    public final String b;

    @wg3("sdk_version")
    public final String c;

    @wg3("signals")
    public String d;

    @wg3("signal_error")
    public String e;

    @wg3("signal_error_code")
    public Integer f;

    @wg3("latency")
    public Long g;

    public /* synthetic */ tk2(String str, String str2, String str3, String str4, Integer num, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, null, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : num, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tk2)) {
            return false;
        }
        tk2 tk2Var = (tk2) obj;
        return defpackage.um1.d(this.a, tk2Var.a) && defpackage.um1.d(this.b, tk2Var.b) && defpackage.um1.d(this.c, tk2Var.c) && defpackage.um1.d(this.d, tk2Var.d) && defpackage.um1.d(this.e, tk2Var.e) && defpackage.um1.d(this.f, tk2Var.f) && defpackage.um1.d(this.g, tk2Var.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.g;
        return iHashCode6 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        String str4 = this.d;
        String str5 = this.e;
        Integer num = this.f;
        Long l = this.g;
        StringBuilder sbT = pk4.t("RtbAdapterData(adapterClassName=", str, ", adapterVersion=", str2, ", sdkVersion=");
        pk4.u(sbT, str3, ", signals=", str4, ", signalErrorMessage=");
        sbT.append(str5);
        sbT.append(", signalErrorCode=");
        sbT.append(num);
        sbT.append(", latency=");
        sbT.append(l);
        sbT.append(")");
        return sbT.toString();
    }

    public tk2() {
        this(null, null, null, null, null, 127);
    }

    public tk2(String str, String str2, String str3, String str4, String str5, Integer num, Long l) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = num;
        this.g = l;
    }
}
