package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g40 {

    @wg3("signals")
    public pl3 a;

    @wg3("url")
    public String b;

    @wg3("post_body")
    public String c;

    @wg3("error")
    public String d;

    @wg3("cookies_include")
    public Boolean e;

    @wg3("request_id")
    public String f;

    @wg3("params")
    public String g;

    @wg3("c_params")
    public String h;

    public g40(String str, String str2, String str3, Boolean bool, String str4, String str5, int i) {
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        str3 = (i & 8) != 0 ? null : str3;
        bool = (i & 16) != 0 ? null : bool;
        str4 = (i & 32) != 0 ? null : str4;
        str5 = (i & UserMetadata.MAX_ROLLOUT_ASSIGNMENTS) != 0 ? null : str5;
        this.a = null;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = bool;
        this.f = str4;
        this.g = null;
        this.h = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g40)) {
            return false;
        }
        g40 g40Var = (g40) obj;
        return um1.d(this.a, g40Var.a) && um1.d(this.b, g40Var.b) && um1.d(this.c, g40Var.c) && um1.d(this.d, g40Var.d) && um1.d(this.e, g40Var.e) && um1.d(this.f, g40Var.f) && um1.d(this.g, g40Var.g) && um1.d(this.h, g40Var.h);
    }

    public final int hashCode() {
        pl3 pl3Var = this.a;
        int iHashCode = (pl3Var == null ? 0 : pl3Var.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.e;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.h;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        pl3 pl3Var = this.a;
        String str = this.b;
        String str2 = this.c;
        String str3 = this.d;
        Boolean bool = this.e;
        String str4 = this.f;
        String str5 = this.g;
        String str6 = this.h;
        StringBuilder sb = new StringBuilder("ClientRequestBuildingData(signals=");
        sb.append(pl3Var);
        sb.append(", url=");
        sb.append(str);
        sb.append(", postBody=");
        pk4.u(sb, str2, ", error=", str3, ", cookiesInclude=");
        sb.append(bool);
        sb.append(", requestId=");
        sb.append(str4);
        sb.append(", params=");
        sb.append(str5);
        sb.append(", cParams=");
        sb.append(str6);
        sb.append(")");
        return sb.toString();
    }

    public g40() {
        this(null, null, null, null, null, null, 255);
    }
}
