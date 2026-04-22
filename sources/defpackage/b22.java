package defpackage;

import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b22 extends FutureTask {
    public final /* synthetic */ int a = 0;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b22(jm jmVar, t92 t92Var) {
        super(t92Var);
        this.b = jmVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        switch (this.a) {
            case 0:
                try {
                    if (!isCancelled()) {
                        try {
                            ((c22) this.b).d((a22) get());
                        } catch (InterruptedException | ExecutionException e) {
                            ((c22) this.b).d(new a22(e));
                        }
                        break;
                    }
                    return;
                } finally {
                    this.b = null;
                }
            default:
                jm jmVar = (jm) this.b;
                AtomicBoolean atomicBoolean = jmVar.d;
                try {
                    Object obj = get();
                    if (atomicBoolean.get()) {
                        return;
                    }
                    jmVar.a(obj);
                    return;
                } catch (InterruptedException e2) {
                    Log.w("AsyncTask", e2);
                    return;
                } catch (CancellationException unused) {
                    if (atomicBoolean.get()) {
                        return;
                    }
                    jmVar.a(null);
                    return;
                } catch (ExecutionException e3) {
                    ki4.m("An error occurred while executing doInBackground()", e3.getCause());
                    return;
                } catch (Throwable th) {
                    ki4.m("An error occurred while executing doInBackground()", th);
                    return;
                }
        }
    }

    public /* synthetic */ b22(Callable callable) {
        super(callable);
    }
}
