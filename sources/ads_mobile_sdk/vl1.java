package ads_mobile_sdk;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import defpackage.jc2;
import defpackage.jd2;
import defpackage.kd2;
import defpackage.z52;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vl1 extends fk implements jd2 {
    public static final /* synthetic */ defpackage.dr1[] p;
    public final InternalNativeAd b;
    public final oy2 c;
    public final String d;
    public final defpackage.bj1 e;
    public final String f;
    public final String g;
    public final String h;
    public final Double i;
    public final String j;
    public final String k;
    public final defpackage.bj1 l;
    public final Bundle m;
    public final defpackage.z5 n;
    public final df1 o;

    static {
        jc2 jc2Var = new jc2(vl1.class, "adEventCallback", "getAdEventCallback()Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAdEventCallback;", 0);
        defpackage.x33.a.getClass();
        p = new defpackage.dr1[]{jc2Var};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl1(InternalNativeAd internalNativeAd) {
        super(internalNativeAd);
        internalNativeAd.getClass();
        this.b = internalNativeAd;
        defpackage.z5 z5Var = null;
        this.c = new oy2(new ul1(this), null);
        cl1 cl1Var = internalNativeAd.p;
        this.d = (String) cl1Var.d.get("headline");
        a81 a81Var = cl1Var.f;
        this.e = a81Var != null ? a81Var.a() : null;
        this.f = (String) cl1Var.d.get("body");
        this.g = (String) cl1Var.d.get("call_to_action");
        this.h = (String) cl1Var.d.get("advertiser");
        this.i = cl1Var.e;
        this.j = (String) cl1Var.d.get("store");
        this.k = (String) cl1Var.d.get("price");
        a81 a81Var2 = cl1Var.g;
        this.l = a81Var2 != null ? a81Var2.a() : null;
        this.m = cl1Var.r;
        y51 y51Var = cl1Var.h;
        if (y51Var != null) {
            String str = y51Var.a;
            List list = y51Var.b;
            ArrayList arrayList = new ArrayList(defpackage.m50.E(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((a81) it.next()).a());
            }
            str.getClass();
            z5Var = new defpackage.z5();
        }
        this.n = z5Var;
        this.o = new df1(internalNativeAd);
        internalNativeAd.q.k();
        List list2 = cl1Var.p;
    }

    @Override // defpackage.jd2
    public final String getAdvertiser() {
        return this.h;
    }

    @Override // defpackage.jd2
    public final String getBody() {
        return this.f;
    }

    @Override // defpackage.jd2
    public final String getCallToAction() {
        return this.g;
    }

    @Override // defpackage.jd2
    public final String getHeadline() {
        return this.d;
    }

    @Override // defpackage.jd2
    public final defpackage.bj1 getIcon() {
        return this.l;
    }

    @Override // defpackage.jd2
    public final z52 getMediaContent() {
        return this.o;
    }

    @Override // defpackage.jd2
    public final String getPrice() {
        return this.k;
    }

    @Override // defpackage.jd2
    public final Double getStarRating() {
        return this.i;
    }

    @Override // defpackage.jd2
    public final String getStore() {
        return this.j;
    }

    @Override // defpackage.jd2
    public final void setAdEventCallback(kd2 kd2Var) {
        this.c.setValue(this, p[0], kd2Var);
    }
}
