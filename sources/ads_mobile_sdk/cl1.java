package ads_mobile_sdk;

import android.os.Bundle;
import android.view.View;
import defpackage.s82;
import defpackage.y25;
import defpackage.z84;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cl1 {
    public int a;
    public al1 b;
    public String c;
    public final Map d;
    public Double e;
    public a81 f;
    public a81 g;
    public y51 h;
    public final Map i;
    public bs0 j;
    public View k;
    public zs0 l;
    public z84 m;
    public tz1 n;
    public defpackage.ym0 o;
    public final List p;
    public x71 q;
    public Bundle r;
    public float s;
    public View t;
    public defpackage.a6 u;
    public String v;

    public cl1(int i, al1 al1Var, String str, Map map, Double d, a81 a81Var, a81 a81Var2, y51 y51Var, Map map2, bs0 bs0Var, View view, zs0 zs0Var, z84 z84Var, tz1 tz1Var, defpackage.ym0 ym0Var, List list, x71 x71Var, Bundle bundle, float f, View view2, defpackage.a6 a6Var, String str2) {
        map.getClass();
        map2.getClass();
        list.getClass();
        bundle.getClass();
        this.a = i;
        this.b = al1Var;
        this.c = str;
        this.d = map;
        this.e = d;
        this.f = a81Var;
        this.g = a81Var2;
        this.h = y51Var;
        this.i = map2;
        this.j = bs0Var;
        this.k = view;
        this.l = zs0Var;
        this.m = z84Var;
        this.n = tz1Var;
        this.o = ym0Var;
        this.p = list;
        this.q = x71Var;
        this.r = bundle;
        this.s = f;
        this.t = view2;
        this.u = a6Var;
        this.v = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cl1)) {
            return false;
        }
        cl1 cl1Var = (cl1) obj;
        return this.a == cl1Var.a && this.b == cl1Var.b && defpackage.um1.d(this.c, cl1Var.c) && defpackage.um1.d(this.d, cl1Var.d) && defpackage.um1.d(this.e, cl1Var.e) && defpackage.um1.d(this.f, cl1Var.f) && defpackage.um1.d(this.g, cl1Var.g) && defpackage.um1.d(this.h, cl1Var.h) && defpackage.um1.d(this.i, cl1Var.i) && defpackage.um1.d(this.j, cl1Var.j) && defpackage.um1.d(this.k, cl1Var.k) && defpackage.um1.d(this.l, cl1Var.l) && defpackage.um1.d(this.m, cl1Var.m) && defpackage.um1.d(this.n, cl1Var.n) && defpackage.um1.d(this.o, cl1Var.o) && defpackage.um1.d(this.p, cl1Var.p) && defpackage.um1.d(this.q, cl1Var.q) && defpackage.um1.d(this.r, cl1Var.r) && Float.compare(this.s, cl1Var.s) == 0 && defpackage.um1.d(this.t, cl1Var.t) && this.u == cl1Var.u && defpackage.um1.d(this.v, cl1Var.v);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        al1 al1Var = this.b;
        int iHashCode2 = (iHashCode + (al1Var == null ? 0 : al1Var.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (this.d.hashCode() + ((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        Double d = this.e;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        a81 a81Var = this.f;
        int iHashCode5 = (iHashCode4 + (a81Var == null ? 0 : a81Var.hashCode())) * 31;
        a81 a81Var2 = this.g;
        int iHashCode6 = (iHashCode5 + (a81Var2 == null ? 0 : a81Var2.hashCode())) * 31;
        y51 y51Var = this.h;
        int iHashCode7 = (this.i.hashCode() + ((iHashCode6 + (y51Var == null ? 0 : y51Var.hashCode())) * 31)) * 31;
        bs0 bs0Var = this.j;
        int iHashCode8 = (iHashCode7 + (bs0Var == null ? 0 : bs0Var.hashCode())) * 31;
        View view = this.k;
        int iHashCode9 = (iHashCode8 + (view == null ? 0 : view.hashCode())) * 31;
        zs0 zs0Var = this.l;
        int iHashCode10 = (iHashCode9 + (zs0Var == null ? 0 : zs0Var.hashCode())) * 31;
        z84 z84Var = this.m;
        int iHashCode11 = (iHashCode10 + (z84Var == null ? 0 : z84Var.hashCode())) * 31;
        tz1 tz1Var = this.n;
        int iHashCode12 = (iHashCode11 + (tz1Var == null ? 0 : tz1Var.hashCode())) * 31;
        defpackage.ym0 ym0Var = this.o;
        int iC = y25.c((iHashCode12 + (ym0Var == null ? 0 : ym0Var.hashCode())) * 31, this.p);
        x71 x71Var = this.q;
        int iJ = s82.j((this.r.hashCode() + ((iC + (x71Var == null ? 0 : x71Var.hashCode())) * 31)) * 31, this.s, 31);
        View view2 = this.t;
        int iHashCode13 = (iJ + (view2 == null ? 0 : view2.hashCode())) * 31;
        defpackage.a6 a6Var = this.u;
        int iHashCode14 = (iHashCode13 + (a6Var == null ? 0 : a6Var.hashCode())) * 31;
        String str2 = this.v;
        return iHashCode14 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "NativeAdAssets(templateId=" + this.a + ", nativeAdType=" + this.b + ", customTemplateId=" + this.c + ", stringAssets=" + this.d + ", starRating=" + this.e + ", image=" + this.f + ", icon=" + this.g + ", attributionInfo=" + this.h + ", customImageAssets=" + this.i + ", mediaWebView=" + this.j + ", mediaView=" + this.k + ", gmaWebViewVideoController=" + this.l + ", videoController=" + this.m + ", omidSettings=" + this.n + ", omidDisplayWebView=" + this.o + ", muteThisAdReasons=" + this.p + ", defaultMuteThisAdReason=" + this.q + ", extras=" + this.r + ", mediaContentAspectRatio=" + this.s + ", adChoicesContent=" + this.t + ", pubProvidedAttributionInfoPlacement=" + this.u + ", watermark=" + this.v + ")";
    }

    public /* synthetic */ cl1() {
        this(-1, null, null, new LinkedHashMap(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, new ArrayList(), null, new Bundle(), 0.0f, null, null, null);
    }
}
