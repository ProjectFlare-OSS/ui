package defpackage;

import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xf0 implements fe0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Callable b;

    public /* synthetic */ xf0(Callable callable, int i) {
        this.a = i;
        this.b = callable;
    }

    @Override // defpackage.fe0
    public final Object b(gx3 gx3Var) {
        int i = this.a;
        Callable callable = this.b;
        switch (i) {
            case 0:
                return CrashlyticsWorker.lambda$submit$0(callable, gx3Var);
            case 1:
                return CrashlyticsWorker.lambda$submitTask$2(callable, gx3Var);
            case 2:
                return CrashlyticsWorker.lambda$submitTask$3(callable, gx3Var);
            default:
                return CrashlyticsWorker.lambda$submitTaskOnSuccess$4(callable, gx3Var);
        }
    }
}
