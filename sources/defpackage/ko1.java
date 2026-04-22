package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ko1 implements Executor {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Executor b;
    public final /* synthetic */ Object c;

    public ko1(lo1 lo1Var, Executor executor) {
        this.b = executor;
        this.c = lo1Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = this.a;
        Object obj = this.c;
        Executor executor = this.b;
        switch (i) {
            case 0:
                try {
                    executor.execute(runnable);
                } catch (RejectedExecutionException e) {
                    ((lo1) obj).c(e);
                    return;
                }
                break;
            default:
                try {
                    executor.execute(runnable);
                } catch (RejectedExecutionException e2) {
                    ((i41) obj).n(e2);
                }
                break;
        }
    }

    public ko1(Executor executor, i41 i41Var) {
        this.b = executor;
        this.c = i41Var;
    }
}
