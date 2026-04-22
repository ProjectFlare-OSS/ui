package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c85 extends oz4 implements g85 {
    @Override // defpackage.g85
    public final void beginAdUnitExposure(String str, long j) {
        Parcel parcelH = H();
        parcelH.writeString(str);
        parcelH.writeLong(j);
        I(parcelH, 23);
    }

    @Override // defpackage.g85
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelH = H();
        parcelH.writeString(str);
        parcelH.writeString(str2);
        x55.b(parcelH, bundle);
        I(parcelH, 9);
    }

    @Override // defpackage.g85
    public final void endAdUnitExposure(String str, long j) {
        Parcel parcelH = H();
        parcelH.writeString(str);
        parcelH.writeLong(j);
        I(parcelH, 24);
    }

    @Override // defpackage.g85
    public final void generateEventId(m85 m85Var) {
        Parcel parcelH = H();
        x55.c(parcelH, m85Var);
        I(parcelH, 22);
    }

    @Override // defpackage.g85
    public final void getCachedAppInstanceId(m85 m85Var) {
        Parcel parcelH = H();
        x55.c(parcelH, m85Var);
        I(parcelH, 19);
    }

    @Override // defpackage.g85
    public final void getConditionalUserProperties(String str, String str2, m85 m85Var) {
        Parcel parcelH = H();
        parcelH.writeString(str);
        parcelH.writeString(str2);
        x55.c(parcelH, m85Var);
        I(parcelH, 10);
    }

    @Override // defpackage.g85
    public final void getCurrentScreenClass(m85 m85Var) {
        Parcel parcelH = H();
        x55.c(parcelH, m85Var);
        I(parcelH, 17);
    }

    @Override // defpackage.g85
    public final void getCurrentScreenName(m85 m85Var) {
        Parcel parcelH = H();
        x55.c(parcelH, m85Var);
        I(parcelH, 16);
    }

    @Override // defpackage.g85
    public final void getGmpAppId(m85 m85Var) {
        Parcel parcelH = H();
        x55.c(parcelH, m85Var);
        I(parcelH, 21);
    }

    @Override // defpackage.g85
    public final void getMaxUserProperties(String str, m85 m85Var) {
        Parcel parcelH = H();
        parcelH.writeString(str);
        x55.c(parcelH, m85Var);
        I(parcelH, 6);
    }

    @Override // defpackage.g85
    public final void getUserProperties(String str, String str2, boolean z, m85 m85Var) {
        Parcel parcelH = H();
        parcelH.writeString(str);
        parcelH.writeString(str2);
        ClassLoader classLoader = x55.a;
        parcelH.writeInt(z ? 1 : 0);
        x55.c(parcelH, m85Var);
        I(parcelH, 5);
    }

    @Override // defpackage.g85
    public final void initialize(wh1 wh1Var, s95 s95Var, long j) {
        Parcel parcelH = H();
        x55.c(parcelH, wh1Var);
        x55.b(parcelH, s95Var);
        parcelH.writeLong(j);
        I(parcelH, 1);
    }

    @Override // defpackage.g85
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        Parcel parcelH = H();
        parcelH.writeString(str);
        parcelH.writeString(str2);
        x55.b(parcelH, bundle);
        parcelH.writeInt(z ? 1 : 0);
        parcelH.writeInt(z2 ? 1 : 0);
        parcelH.writeLong(j);
        I(parcelH, 2);
    }

    @Override // defpackage.g85
    public final void logHealthData(int i, String str, wh1 wh1Var, wh1 wh1Var2, wh1 wh1Var3) {
        Parcel parcelH = H();
        parcelH.writeInt(5);
        parcelH.writeString("Error with data collection. Data lost.");
        x55.c(parcelH, wh1Var);
        x55.c(parcelH, wh1Var2);
        x55.c(parcelH, wh1Var3);
        I(parcelH, 33);
    }

    @Override // defpackage.g85
    public final void onActivityCreatedByScionActivityInfo(u95 u95Var, Bundle bundle, long j) {
        Parcel parcelH = H();
        x55.b(parcelH, u95Var);
        x55.b(parcelH, bundle);
        parcelH.writeLong(j);
        I(parcelH, 53);
    }

    @Override // defpackage.g85
    public final void onActivityDestroyedByScionActivityInfo(u95 u95Var, long j) {
        Parcel parcelH = H();
        x55.b(parcelH, u95Var);
        parcelH.writeLong(j);
        I(parcelH, 54);
    }

    @Override // defpackage.g85
    public final void onActivityPausedByScionActivityInfo(u95 u95Var, long j) {
        Parcel parcelH = H();
        x55.b(parcelH, u95Var);
        parcelH.writeLong(j);
        I(parcelH, 55);
    }

    @Override // defpackage.g85
    public final void onActivityResumedByScionActivityInfo(u95 u95Var, long j) {
        Parcel parcelH = H();
        x55.b(parcelH, u95Var);
        parcelH.writeLong(j);
        I(parcelH, 56);
    }

    @Override // defpackage.g85
    public final void onActivitySaveInstanceStateByScionActivityInfo(u95 u95Var, m85 m85Var, long j) {
        Parcel parcelH = H();
        x55.b(parcelH, u95Var);
        x55.c(parcelH, m85Var);
        parcelH.writeLong(j);
        I(parcelH, 57);
    }

    @Override // defpackage.g85
    public final void onActivityStartedByScionActivityInfo(u95 u95Var, long j) {
        Parcel parcelH = H();
        x55.b(parcelH, u95Var);
        parcelH.writeLong(j);
        I(parcelH, 51);
    }

    @Override // defpackage.g85
    public final void onActivityStoppedByScionActivityInfo(u95 u95Var, long j) {
        Parcel parcelH = H();
        x55.b(parcelH, u95Var);
        parcelH.writeLong(j);
        I(parcelH, 52);
    }

    @Override // defpackage.g85
    public final void performAction(Bundle bundle, m85 m85Var, long j) {
        Parcel parcelH = H();
        x55.b(parcelH, bundle);
        x55.c(parcelH, m85Var);
        parcelH.writeLong(j);
        I(parcelH, 32);
    }

    @Override // defpackage.g85
    public final void registerOnMeasurementEventListener(l95 l95Var) {
        Parcel parcelH = H();
        x55.c(parcelH, l95Var);
        I(parcelH, 35);
    }

    @Override // defpackage.g85
    public final void retrieveAndUploadBatches(s85 s85Var) {
        Parcel parcelH = H();
        x55.c(parcelH, s85Var);
        I(parcelH, 58);
    }

    @Override // defpackage.g85
    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel parcelH = H();
        x55.b(parcelH, bundle);
        parcelH.writeLong(j);
        I(parcelH, 8);
    }

    @Override // defpackage.g85
    public final void setCurrentScreenByScionActivityInfo(u95 u95Var, String str, String str2, long j) {
        Parcel parcelH = H();
        x55.b(parcelH, u95Var);
        parcelH.writeString(str);
        parcelH.writeString(str2);
        parcelH.writeLong(j);
        I(parcelH, 50);
    }

    @Override // defpackage.g85
    public final void setDataCollectionEnabled(boolean z) {
        Parcel parcelH = H();
        ClassLoader classLoader = x55.a;
        parcelH.writeInt(z ? 1 : 0);
        I(parcelH, 39);
    }

    @Override // defpackage.g85
    public final void setEventInterceptor(l95 l95Var) {
        Parcel parcelH = H();
        x55.c(parcelH, l95Var);
        I(parcelH, 34);
    }

    @Override // defpackage.g85
    public final void setUserProperty(String str, String str2, wh1 wh1Var, boolean z, long j) {
        Parcel parcelH = H();
        parcelH.writeString(str);
        parcelH.writeString(str2);
        x55.c(parcelH, wh1Var);
        parcelH.writeInt(1);
        parcelH.writeLong(j);
        I(parcelH, 4);
    }

    @Override // defpackage.g85
    public final void unregisterOnMeasurementEventListener(l95 l95Var) {
        Parcel parcelH = H();
        x55.c(parcelH, l95Var);
        I(parcelH, 36);
    }
}
