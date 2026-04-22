package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e55 extends Thread {
    public final WeakReference a;
    public final long b;
    public final CountDownLatch c = new CountDownLatch(1);
    public boolean d = false;

    public e55(s7 s7Var, long j) {
        this.a = new WeakReference(s7Var);
        this.b = j;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        s7 s7Var;
        WeakReference weakReference = this.a;
        try {
            if (this.c.await(this.b, TimeUnit.MILLISECONDS) || (s7Var = (s7) weakReference.get()) == null) {
                return;
            }
            s7Var.b();
            this.d = true;
        } catch (InterruptedException unused) {
            s7 s7Var2 = (s7) weakReference.get();
            if (s7Var2 != null) {
                s7Var2.b();
                this.d = true;
            }
        }
    }
}
