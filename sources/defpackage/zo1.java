package defpackage;

import java.util.concurrent.Executor;
import org.chromium.net.InlineExecutionProhibitedException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zo1 implements Executor {
    public final /* synthetic */ int a;
    public final Executor b;

    public /* synthetic */ zo1(Executor executor, int i) {
        this.a = i;
        this.b = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = this.a;
        Executor executor = this.b;
        switch (i) {
            case 0:
                rc0 rc0Var = new rc0(runnable, Thread.currentThread());
                executor.execute(rc0Var);
                InlineExecutionProhibitedException inlineExecutionProhibitedException = (InlineExecutionProhibitedException) rc0Var.d;
                if (inlineExecutionProhibitedException != null) {
                    throw inlineExecutionProhibitedException;
                }
                rc0Var.c = null;
                return;
            default:
                executor.execute(new xn1(1, runnable));
                return;
        }
    }
}
