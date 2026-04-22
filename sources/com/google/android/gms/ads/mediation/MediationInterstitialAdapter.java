package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.os.Bundle;
import defpackage.eo0;
import defpackage.i72;
import defpackage.j72;
import defpackage.q72;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
@eo0
public interface MediationInterstitialAdapter extends j72 {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestInterstitialAd(Context context, q72 q72Var, Bundle bundle, i72 i72Var, Bundle bundle2);

    void showInterstitial();
}
