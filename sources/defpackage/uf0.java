package defpackage;

import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uf0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ CrashlyticsCore b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ uf0(CrashlyticsCore crashlyticsCore, long j, String str, int i) {
        this.a = i;
        this.b = crashlyticsCore;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        String str = this.d;
        long j = this.c;
        CrashlyticsCore crashlyticsCore = this.b;
        switch (i) {
            case 0:
                crashlyticsCore.lambda$log$2(j, str);
                break;
            default:
                crashlyticsCore.lambda$log$3(j, str);
                break;
        }
    }
}
