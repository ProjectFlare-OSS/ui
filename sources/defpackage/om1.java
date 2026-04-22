package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class om1 extends AbstractOwnableSynchronizer implements Runnable {
    public final pm1 a;

    public om1(pm1 pm1Var) {
        this.a = pm1Var;
    }

    public static void a(om1 om1Var, Thread thread) {
        om1Var.setExclusiveOwnerThread(thread);
    }

    @Override // java.lang.Runnable
    public final void run() {
    }

    public final String toString() {
        return this.a.toString();
    }
}
