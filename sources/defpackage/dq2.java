package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dq2 {

    @wg3("initial_ad_unit_id")
    public final String a;

    @wg3("ad_source_name")
    public final String b;

    @wg3("click_urls")
    public final List<String> c;

    @wg3("imp_urls")
    public final List<String> d;

    @wg3("manual_tracking_urls")
    public final List<String> e;

    @wg3("fill_urls")
    public final List<String> f;

    @wg3("video_start_urls")
    public final List<String> g;

    @wg3("video_reward_urls")
    public final List<String> h;

    @wg3("video_complete_urls")
    public final List<String> i;

    @wg3("is_closable_area_disabled")
    public final boolean j;

    @wg3("recursive_request_parameters")
    public final fq1 k;

    @wg3("is_analytics_logging_enabled")
    public final boolean l;

    @wg3("rewards")
    public List<Bundle> m;

    public dq2(String str, String str2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, ArrayList arrayList7, boolean z, fq1 fq1Var, boolean z2) {
        str.getClass();
        str2.getClass();
        fq1Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = arrayList4;
        this.g = arrayList5;
        this.h = arrayList6;
        this.i = arrayList7;
        this.j = z;
        this.k = fq1Var;
        this.l = z2;
        this.m = cw0.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dq2)) {
            return false;
        }
        dq2 dq2Var = (dq2) obj;
        return um1.d(this.a, dq2Var.a) && um1.d(this.b, dq2Var.b) && um1.d(this.c, dq2Var.c) && um1.d(this.d, dq2Var.d) && um1.d(this.e, dq2Var.e) && um1.d(this.f, dq2Var.f) && um1.d(this.g, dq2Var.g) && um1.d(this.h, dq2Var.h) && um1.d(this.i, dq2Var.i) && this.j == dq2Var.j && um1.d(this.k, dq2Var.k) && this.l == dq2Var.l && um1.d(this.m, dq2Var.m);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final int hashCode() {
        int iC = y25.c(y25.c(y25.c(y25.c(y25.c(y25.c(y25.c(rd.c(this.b, this.a.hashCode() * 31), this.c), this.d), this.e), this.f), this.g), this.h), this.i);
        boolean z = this.j;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int iHashCode = (this.k.a.hashCode() + ((iC + r1) * 31)) * 31;
        boolean z2 = this.l;
        int i = (iHashCode + (z2 ? 1 : z2)) * 31;
        List<Bundle> list = this.m;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        List<String> list = this.c;
        List<String> list2 = this.d;
        List<String> list3 = this.e;
        List<String> list4 = this.f;
        List<String> list5 = this.g;
        List<String> list6 = this.h;
        List<String> list7 = this.i;
        boolean z = this.j;
        fq1 fq1Var = this.k;
        boolean z2 = this.l;
        List<Bundle> list8 = this.m;
        StringBuilder sbT = pk4.t("ParentAdConfig(innerAdUnitId=", str, ", adSourceName=", str2, ", clickUrls=");
        sbT.append(list);
        sbT.append(", impressionUrls=");
        sbT.append(list2);
        sbT.append(", manualTrackingUrls=");
        sbT.append(list3);
        sbT.append(", fillUrls=");
        sbT.append(list4);
        sbT.append(", videoStartUrls=");
        sbT.append(list5);
        sbT.append(", videoRewardsUrls=");
        sbT.append(list6);
        sbT.append(", videoCompleteUrls=");
        sbT.append(list7);
        sbT.append(", isClosableAreaDisabled=");
        sbT.append(z);
        sbT.append(", recursiveRequestParameters=");
        sbT.append(fq1Var);
        sbT.append(", isAnalyticsLoggingEnabled=");
        sbT.append(z2);
        sbT.append(", rewardsBundles=");
        sbT.append(list8);
        sbT.append(")");
        return sbT.toString();
    }
}
