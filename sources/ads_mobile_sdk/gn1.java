package ads_mobile_sdk;

import defpackage.a94;
import defpackage.b94;
import defpackage.d25;
import defpackage.pl3;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gn1 implements d25 {
    public final Integer a;
    public final List b;
    public final List c;
    public final Boolean d;
    public final String e;
    public final Boolean f;
    public final Integer g;
    public final Boolean h;
    public final a94 i;
    public final Boolean j;
    public final Integer k;
    public final Boolean l;
    public final Integer m;

    public gn1(Integer num, List list, List list2, Boolean bool, String str, Boolean bool2, Integer num2, Boolean bool3, a94 a94Var, Boolean bool4, Integer num3, Boolean bool5, Integer num4) {
        this.a = num;
        this.b = list;
        this.c = list2;
        this.d = bool;
        this.e = str;
        this.f = bool2;
        this.g = num2;
        this.h = bool3;
        this.i = a94Var;
        this.j = bool4;
        this.k = num3;
        this.l = bool5;
        this.m = num4;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        b94 b94Var;
        pl3Var.getClass();
        pl3Var.l1 = this.a;
        List<String> list = this.b;
        if (list != null) {
            pl3Var.m1 = list;
        }
        pl3Var.n1 = this.c;
        pl3Var.o1 = this.d;
        pl3Var.p1 = this.e;
        pl3Var.q1 = this.f;
        pl3Var.r1 = this.g;
        pl3Var.s1 = this.h;
        a94 a94Var = this.i;
        if (a94Var != null) {
            b94Var = new b94(a94Var.a, a94Var.c, a94Var.b);
        } else {
            b94Var = null;
        }
        pl3Var.t1 = b94Var;
        pl3Var.u1 = this.j;
        pl3Var.v1 = this.k;
        pl3Var.E1 = this.l;
        pl3Var.R1 = this.m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gn1)) {
            return false;
        }
        gn1 gn1Var = (gn1) obj;
        return defpackage.um1.d(this.a, gn1Var.a) && defpackage.um1.d(this.b, gn1Var.b) && defpackage.um1.d(this.c, gn1Var.c) && defpackage.um1.d(this.d, gn1Var.d) && defpackage.um1.d(this.e, gn1Var.e) && defpackage.um1.d(this.f, gn1Var.f) && defpackage.um1.d(this.g, gn1Var.g) && defpackage.um1.d(this.h, gn1Var.h) && defpackage.um1.d(this.i, gn1Var.i) && defpackage.um1.d(this.j, gn1Var.j) && defpackage.um1.d(this.k, gn1Var.k) && defpackage.um1.d(this.l, gn1Var.l) && defpackage.um1.d(this.m, gn1Var.m);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.c;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.d;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.e;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.f;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num2 = this.g;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool3 = this.h;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        a94 a94Var = this.i;
        int iHashCode9 = (iHashCode8 + (a94Var == null ? 0 : a94Var.hashCode())) * 31;
        Boolean bool4 = this.j;
        int iHashCode10 = (iHashCode9 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Integer num3 = this.k;
        int iHashCode11 = (iHashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool5 = this.l;
        int iHashCode12 = (iHashCode11 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Integer num4 = this.m;
        return iHashCode12 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        return "NativeAdSignal(nativeVersion=" + this.a + ", nativeTemplateIds=" + this.b + ", nativeCustomTemplates=" + this.c + ", enableNativeMediaOrientation=" + this.d + ", nativeMediaOrientation=" + this.e + ", customMuteThisAdRequested=" + this.f + ", customClickGestureDirection=" + this.g + ", customClickGestureAllowTaps=" + this.h + ", videoOptions=" + this.i + ", isImageLoadingDisabled=" + this.j + ", adChoicesPlacement=" + this.k + ", usesMediaView=" + this.l + ", numberOfAdsRequested=" + this.m + ")";
    }
}
