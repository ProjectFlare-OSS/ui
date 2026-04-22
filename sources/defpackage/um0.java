package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class um0 implements ThreadFactory {
    public final /* synthetic */ int a;
    public final Object b;

    public um0() {
        this.a = 0;
        this.b = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Thread thread = new Thread(runnable);
                thread.setName("arch_disk_io_" + ((AtomicInteger) obj).getAndIncrement());
                return thread;
            case 1:
                t85 t85Var = (t85) obj;
                Thread thread2 = new Thread(runnable, pk4.k(t85Var.a.getAndIncrement(), "Google consent worker #"));
                t85Var.c = new WeakReference(thread2);
                return thread2;
            default:
                Thread threadNewThread = ((ThreadFactory) obj).newThread(runnable);
                threadNewThread.setName("ScionFrontendApi");
                return threadNewThread;
        }
    }

    public um0(gc5 gc5Var) {
        this.a = 2;
        this.b = Executors.defaultThreadFactory();
    }

    public /* synthetic */ um0(t85 t85Var) {
        this.a = 1;
        this.b = t85Var;
    }
}
