package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class os2 {

    @wg3("pvid")
    public String a;

    @wg3("pvid_s")
    public Integer b;

    @wg3("paidv1_id_android")
    public String c;

    @wg3("paidv1_creation_time_android")
    public Long d;

    @wg3("paidv1_creation_time_android_seconds")
    public Long e;

    @wg3("paidv2_id_android")
    public String f;

    @wg3("paidv2_creation_time_android")
    public Long g;

    @wg3("paidv2_user_option_android")
    public Boolean h;

    @wg3("paidv2_pub_option_android")
    public Boolean i;

    @wg3("rdid")
    public String j;

    @wg3("is_lat")
    public Boolean k;

    @wg3("idtype")
    public String l;

    @wg3("adsid")
    public String m;

    @wg3("afai")
    public String n;

    @wg3("is_afai_lat")
    public Boolean o;

    public os2(int i) {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = null;
        this.n = null;
        this.o = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof os2)) {
            return false;
        }
        os2 os2Var = (os2) obj;
        return um1.d(this.a, os2Var.a) && um1.d(this.b, os2Var.b) && um1.d(this.c, os2Var.c) && um1.d(this.d, os2Var.d) && um1.d(this.e, os2Var.e) && um1.d(this.f, os2Var.f) && um1.d(this.g, os2Var.g) && um1.d(this.h, os2Var.h) && um1.d(this.i, os2Var.i) && um1.d(this.j, os2Var.j) && um1.d(this.k, os2Var.k) && um1.d(this.l, os2Var.l) && um1.d(this.m, os2Var.m) && um1.d(this.n, os2Var.n) && um1.d(this.o, os2Var.o);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.d;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.e;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l3 = this.g;
        int iHashCode7 = (iHashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Boolean bool = this.h;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.i;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool3 = this.k;
        int iHashCode11 = (iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str5 = this.l;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.m;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.n;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool4 = this.o;
        return iHashCode14 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.a;
        Integer num = this.b;
        String str2 = this.c;
        Long l = this.d;
        Long l2 = this.e;
        String str3 = this.f;
        Long l3 = this.g;
        Boolean bool = this.h;
        Boolean bool2 = this.i;
        String str4 = this.j;
        Boolean bool3 = this.k;
        String str5 = this.l;
        String str6 = this.m;
        String str7 = this.n;
        Boolean bool4 = this.o;
        StringBuilder sb = new StringBuilder("PersonallyIdentifiableInformation(appSetId=");
        sb.append(str);
        sb.append(", appSetIdScope=");
        sb.append(num);
        sb.append(", perAppIdV1=");
        sb.append(str2);
        sb.append(", paidV1CreationTimeMilliseconds=");
        sb.append(l);
        sb.append(", paidV1CreationTimeSeconds=");
        sb.append(l2);
        sb.append(", perAppIdV2=");
        sb.append(str3);
        sb.append(", paidV2CreationTimeMilliseconds=");
        sb.append(l3);
        sb.append(", paidV2UserOption=");
        sb.append(bool);
        sb.append(", paidV2PubOption=");
        sb.append(bool2);
        sb.append(", adId=");
        sb.append(str4);
        sb.append(", isLimitedAdTracking=");
        sb.append(bool3);
        sb.append(", idTypeParameter=");
        sb.append(str5);
        sb.append(", adsId=");
        pk4.u(sb, str6, ", amazonFireAdId=", str7, ", isAmazonFireAdIdLimitAdTracking=");
        sb.append(bool4);
        sb.append(")");
        return sb.toString();
    }

    public os2() {
        this(0);
    }
}
