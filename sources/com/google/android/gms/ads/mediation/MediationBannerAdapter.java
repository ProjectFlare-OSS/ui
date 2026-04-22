package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import defpackage.eo0;
import defpackage.i72;
import defpackage.j72;
import defpackage.l6;
import defpackage.m72;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
@eo0
public interface MediationBannerAdapter extends j72 {
    View getBannerView();

    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestBannerAd(Context context, m72 m72Var, Bundle bundle, l6 l6Var, i72 i72Var, Bundle bundle2);
}
