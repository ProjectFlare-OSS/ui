package defpackage;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fu extends j0 {
    public final Thread d;
    public final kx0 e;

    public fu(ye0 ye0Var, Thread thread, kx0 kx0Var) {
        super(ye0Var, true);
        this.d = thread;
        this.e = kx0Var;
    }

    @Override // defpackage.lp1
    public final void o(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.d;
        if (um1.d(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
