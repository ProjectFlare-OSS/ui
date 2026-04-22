package defpackage;

import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j00 implements o0, fe0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ j00(int i, Runnable runnable) {
        this.a = i;
        this.b = runnable;
    }

    @Override // defpackage.fe0
    public Object b(gx3 gx3Var) {
        return CrashlyticsWorker.lambda$submit$1(this.b, gx3Var);
    }

    @Override // defpackage.o0
    public void c(q7 q7Var) {
        int i = this.a;
        Runnable runnable = this.b;
        switch (i) {
            case 0:
                q7Var.n();
                runnable.run();
                break;
            default:
                q7Var.n();
                runnable.run();
                break;
        }
    }
}
