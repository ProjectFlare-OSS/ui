package com.google.android.gms.ads.mediation.rtb;

import defpackage.cb3;
import defpackage.h72;
import defpackage.k72;
import defpackage.l72;
import defpackage.nl3;
import defpackage.p72;
import defpackage.r72;
import defpackage.t6;
import defpackage.t72;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class RtbAdapter extends t6 {
    public abstract void collectSignals(cb3 cb3Var, nl3 nl3Var);

    public void loadRtbAppOpenAd(k72 k72Var, h72 h72Var) {
        k72Var.getClass();
        h72Var.getClass();
        loadAppOpenAd(k72Var, h72Var);
    }

    public void loadRtbBannerAd(l72 l72Var, h72 h72Var) {
        l72Var.getClass();
        h72Var.getClass();
        loadBannerAd(l72Var, h72Var);
    }

    public void loadRtbInterscrollerAd(l72 l72Var, h72 h72Var) {
        l72Var.getClass();
        h72Var.getClass();
        loadInterscrollerAd(l72Var, h72Var);
    }

    public void loadRtbInterstitialAd(p72 p72Var, h72 h72Var) {
        p72Var.getClass();
        h72Var.getClass();
        loadInterstitialAd(p72Var, h72Var);
    }

    public void loadRtbNativeAd(r72 r72Var, h72 h72Var) {
        r72Var.getClass();
        h72Var.getClass();
        loadNativeAd(r72Var, h72Var);
    }

    public void loadRtbNativeAdMapper(r72 r72Var, h72 h72Var) {
        r72Var.getClass();
        h72Var.getClass();
        loadNativeAdMapper(r72Var, h72Var);
    }

    public void loadRtbRewardedAd(t72 t72Var, h72 h72Var) {
        t72Var.getClass();
        h72Var.getClass();
        loadRewardedAd(t72Var, h72Var);
    }

    public void loadRtbRewardedInterstitialAd(t72 t72Var, h72 h72Var) {
        t72Var.getClass();
        h72Var.getClass();
        loadRewardedInterstitialAd(t72Var, h72Var);
    }
}
