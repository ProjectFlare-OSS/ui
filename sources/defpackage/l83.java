package defpackage;

import com.google.firebase.crashlytics.internal.CrashlyticsRemoteConfigListener;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l83 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ CrashlyticsRemoteConfigListener b;
    public final /* synthetic */ xo c;

    public /* synthetic */ l83(CrashlyticsRemoteConfigListener crashlyticsRemoteConfigListener, xo xoVar, int i) {
        this.a = i;
        this.b = crashlyticsRemoteConfigListener;
        this.c = xoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        xo xoVar = this.c;
        CrashlyticsRemoteConfigListener crashlyticsRemoteConfigListener = this.b;
        switch (i) {
            case 0:
                crashlyticsRemoteConfigListener.onRolloutsStateChanged(xoVar);
                break;
            default:
                crashlyticsRemoteConfigListener.onRolloutsStateChanged(xoVar);
                break;
        }
    }
}
