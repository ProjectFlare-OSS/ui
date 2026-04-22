package com.google.firebase.crashlytics.internal.analytics;

import android.os.Bundle;
import defpackage.mb;
import defpackage.nb;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class CrashlyticsOriginAnalyticsEventLogger implements AnalyticsEventLogger {
    static final String FIREBASE_ANALYTICS_ORIGIN_CRASHLYTICS = "clx";
    private final mb analyticsConnector;

    public CrashlyticsOriginAnalyticsEventLogger(mb mbVar) {
        this.analyticsConnector = mbVar;
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger
    public void logEvent(String str, Bundle bundle) {
        ((nb) this.analyticsConnector).a(FIREBASE_ANALYTICS_ORIGIN_CRASHLYTICS, str, bundle);
    }
}
