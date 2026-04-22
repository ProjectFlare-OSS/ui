package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import defpackage.c6;
import defpackage.j72;
import defpackage.l6;
import defpackage.lq4;
import defpackage.pk4;
import defpackage.zs4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lw1 implements zs4 {
    public final j72 a;
    public View b;
    public MediationInterstitialAdapter d;

    public lw1(j72 j72Var) {
        j72Var.getClass();
        this.a = j72Var;
    }

    public final void a(Context context, defpackage.k6 k6Var, defpackage.rr rrVar, defpackage.d63 d63Var, defpackage.fq1 fq1Var, lq4 lq4Var, rd0 rd0Var) {
        context.getClass();
        k6Var.getClass();
        rrVar.getClass();
        d63Var.getClass();
        fq1Var.getClass();
        lq4Var.getClass();
        rd0Var.getClass();
        j72 j72Var = this.a;
        if (j72Var instanceof MediationBannerAdapter) {
            rf1 rf1Var = new rf1(rrVar.f, d63Var.a(context), -1, -1, defpackage.w22.d(fq1Var, d63Var));
            MediationBannerAdapter mediationBannerAdapter = (MediationBannerAdapter) this.a;
            hw1 hw1Var = new hw1(rd0Var, (yy2) lq4Var, this);
            Bundle bundleC = defpackage.w22.c(fq1Var);
            int i = k6Var.a;
            int i2 = k6Var.b;
            String str = k6Var.f;
            boolean z = k6Var.c;
            boolean z2 = k6Var.d;
            str.getClass();
            mediationBannerAdapter.requestBannerAd(context, hw1Var, bundleC, new l6(i, i2, str, z, z2), rf1Var, defpackage.w22.b(rrVar, this.a));
            return;
        }
        String canonicalName = j72Var.getClass().getCanonicalName();
        String canonicalName2 = MediationBannerAdapter.class.getCanonicalName();
        String canonicalName3 = this.a.getClass().getCanonicalName();
        String canonicalName4 = MediationBannerAdapter.class.getCanonicalName();
        StringBuilder sbT = pk4.t("Failed to cast ", canonicalName, " to ", canonicalName2, ". Does ");
        sbT.append(canonicalName3);
        sbT.append(" implement ");
        sbT.append(canonicalName4);
        sbT.append("?");
        ((yy2) lq4Var).a(new c6(0, sbT.toString()));
    }

    public final void a(Context context, defpackage.rr rrVar, defpackage.d63 d63Var, defpackage.fq1 fq1Var, lq4 lq4Var, rd0 rd0Var) {
        context.getClass();
        rrVar.getClass();
        d63Var.getClass();
        fq1Var.getClass();
        lq4Var.getClass();
        rd0Var.getClass();
        j72 j72Var = this.a;
        if (!(j72Var instanceof MediationInterstitialAdapter)) {
            String canonicalName = j72Var.getClass().getCanonicalName();
            String canonicalName2 = MediationInterstitialAdapter.class.getCanonicalName();
            String canonicalName3 = this.a.getClass().getCanonicalName();
            String canonicalName4 = MediationInterstitialAdapter.class.getCanonicalName();
            StringBuilder sbT = pk4.t("Failed to cast ", canonicalName, " to ", canonicalName2, ". Does ");
            sbT.append(canonicalName3);
            sbT.append(" implement ");
            sbT.append(canonicalName4);
            sbT.append("?");
            ((yy2) lq4Var).a(new c6(0, sbT.toString()));
            return;
        }
        new rf1(rrVar.f, d63Var.a(context), -1, -1, defpackage.w22.d(fq1Var, d63Var));
        new iw1(rd0Var, (yy2) lq4Var, this);
        defpackage.w22.c(fq1Var);
        defpackage.w22.b(rrVar, this.a);
    }

    public final void a(Context context, defpackage.rr rrVar, defpackage.xd2 xd2Var, defpackage.d63 d63Var, defpackage.fq1 fq1Var, lq4 lq4Var, rd0 rd0Var) {
        context.getClass();
        rrVar.getClass();
        xd2Var.getClass();
        d63Var.getClass();
        fq1Var.getClass();
        lq4Var.getClass();
        rd0Var.getClass();
        j72 j72Var = this.a;
        if (!(j72Var instanceof MediationNativeAdapter)) {
            String canonicalName = j72Var.getClass().getCanonicalName();
            String canonicalName2 = MediationNativeAdapter.class.getCanonicalName();
            String canonicalName3 = this.a.getClass().getCanonicalName();
            String canonicalName4 = MediationNativeAdapter.class.getCanonicalName();
            StringBuilder sbT = pk4.t("Failed to cast ", canonicalName, " to ", canonicalName2, ". Does ");
            sbT.append(canonicalName3);
            sbT.append(" implement ");
            sbT.append(canonicalName4);
            sbT.append("?");
            ((yy2) lq4Var).a(new c6(0, sbT.toString()));
            return;
        }
        ((MediationNativeAdapter) this.a).requestNativeAd(context, new jw1(rd0Var, (yy2) lq4Var, new kw1(this)), defpackage.w22.c(fq1Var), new er1(rrVar.f, d63Var.a(context), -1, -1, defpackage.w22.d(fq1Var, d63Var), defpackage.w22.a(xd2Var)), defpackage.w22.b(rrVar, this.a));
    }

    @Override // defpackage.zs4
    public final Object a(Context context, k8 k8Var, defpackage.ee0 ee0Var) {
        return new mp0("Old mediation adapters do not implement initialize method.", h61.INTERNAL_ERROR);
    }
}
