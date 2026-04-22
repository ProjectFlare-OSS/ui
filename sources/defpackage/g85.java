package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface g85 extends IInterface {
    void beginAdUnitExposure(String str, long j);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j);

    void endAdUnitExposure(String str, long j);

    void generateEventId(m85 m85Var);

    void getAppInstanceId(m85 m85Var);

    void getCachedAppInstanceId(m85 m85Var);

    void getConditionalUserProperties(String str, String str2, m85 m85Var);

    void getCurrentScreenClass(m85 m85Var);

    void getCurrentScreenName(m85 m85Var);

    void getGmpAppId(m85 m85Var);

    void getMaxUserProperties(String str, m85 m85Var);

    void getSessionId(m85 m85Var);

    void getTestFlag(m85 m85Var, int i);

    void getUserProperties(String str, String str2, boolean z, m85 m85Var);

    void initForTests(Map map);

    void initialize(wh1 wh1Var, s95 s95Var, long j);

    void isDataCollectionEnabled(m85 m85Var);

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j);

    void logEventAndBundle(String str, String str2, Bundle bundle, m85 m85Var, long j);

    void logHealthData(int i, String str, wh1 wh1Var, wh1 wh1Var2, wh1 wh1Var3);

    void onActivityCreated(wh1 wh1Var, Bundle bundle, long j);

    void onActivityCreatedByScionActivityInfo(u95 u95Var, Bundle bundle, long j);

    void onActivityDestroyed(wh1 wh1Var, long j);

    void onActivityDestroyedByScionActivityInfo(u95 u95Var, long j);

    void onActivityPaused(wh1 wh1Var, long j);

    void onActivityPausedByScionActivityInfo(u95 u95Var, long j);

    void onActivityResumed(wh1 wh1Var, long j);

    void onActivityResumedByScionActivityInfo(u95 u95Var, long j);

    void onActivitySaveInstanceState(wh1 wh1Var, m85 m85Var, long j);

    void onActivitySaveInstanceStateByScionActivityInfo(u95 u95Var, m85 m85Var, long j);

    void onActivityStarted(wh1 wh1Var, long j);

    void onActivityStartedByScionActivityInfo(u95 u95Var, long j);

    void onActivityStopped(wh1 wh1Var, long j);

    void onActivityStoppedByScionActivityInfo(u95 u95Var, long j);

    void performAction(Bundle bundle, m85 m85Var, long j);

    void registerOnMeasurementEventListener(l95 l95Var);

    void resetAnalyticsData(long j);

    void retrieveAndUploadBatches(s85 s85Var);

    void setConditionalUserProperty(Bundle bundle, long j);

    void setConsent(Bundle bundle, long j);

    void setConsentThirdParty(Bundle bundle, long j);

    void setCurrentScreen(wh1 wh1Var, String str, String str2, long j);

    void setCurrentScreenByScionActivityInfo(u95 u95Var, String str, String str2, long j);

    void setDataCollectionEnabled(boolean z);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(l95 l95Var);

    void setInstanceIdProvider(p95 p95Var);

    void setMeasurementEnabled(boolean z, long j);

    void setMinimumSessionDuration(long j);

    void setSessionTimeoutDuration(long j);

    void setSgtmDebugInfo(Intent intent);

    void setUserId(String str, long j);

    void setUserProperty(String str, String str2, wh1 wh1Var, boolean z, long j);

    void unregisterOnMeasurementEventListener(l95 l95Var);
}
