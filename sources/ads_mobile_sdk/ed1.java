package ads_mobile_sdk;

import defpackage.mr4;
import defpackage.ns4;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ed1 implements ns4 {
    public final Executor a;
    public final mr4 b;
    public final PriorityQueue c = new PriorityQueue();

    public ed1(Executor executor, mr4 mr4Var) {
        this.a = executor;
        this.b = mr4Var;
    }

    @Override // defpackage.ns4
    public final void a() {
        synchronized (this.c) {
            try {
                if (this.c.isEmpty()) {
                    return;
                }
                PriorityQueue priorityQueue = new PriorityQueue();
                this.b.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                nm2 nm2Var = (nm2) this.c.peek();
                while (nm2Var != null && nm2Var.b <= jCurrentTimeMillis) {
                    priorityQueue.add(nm2Var);
                    nm2Var = (nm2) this.c.peek();
                }
                Iterator it = priorityQueue.iterator();
                while (it.hasNext()) {
                    try {
                        this.a.execute(((nm2) it.next()).a);
                    } catch (RuntimeException unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ns4
    public final void a(Runnable runnable, long j) {
        if (j <= 0) {
            this.a.execute(runnable);
            return;
        }
        this.b.getClass();
        nm2 nm2Var = new nm2(runnable, System.currentTimeMillis() + j);
        synchronized (this.c) {
            this.c.add(nm2Var);
        }
    }
}
