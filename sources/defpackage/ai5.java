package defpackage;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ai5 extends Thread {
    public final Object a;
    public final BlockingQueue b;
    public boolean c = false;
    public final /* synthetic */ ci5 d;

    public ai5(ci5 ci5Var, String str, BlockingQueue blockingQueue) {
        this.d = ci5Var;
        n95.j(blockingQueue);
        this.a = new Object();
        this.b = blockingQueue;
        setName(str);
    }

    public final void a() {
        ci5 ci5Var = this.d;
        synchronized (ci5Var.j) {
            try {
                if (!this.c) {
                    ci5Var.k.release();
                    ci5Var.j.notifyAll();
                    if (this == ci5Var.d) {
                        ci5Var.d = null;
                    } else if (this == ci5Var.e) {
                        ci5Var.e = null;
                    } else {
                        if5 if5Var = ((ji5) ci5Var.b).f;
                        ji5.l(if5Var);
                        if5Var.g.b("Current scheduler thread is neither worker nor network");
                    }
                    this.c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z = false;
        while (!z) {
            try {
                this.d.k.acquire();
                z = true;
            } catch (InterruptedException e) {
                if5 if5Var = ((ji5) this.d.b).f;
                ji5.l(if5Var);
                if5Var.j.c(e, String.valueOf(getName()).concat(" was interrupted"));
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                BlockingQueue blockingQueue = this.b;
                xh5 xh5Var = (xh5) blockingQueue.poll();
                if (xh5Var != null) {
                    Process.setThreadPriority(true != xh5Var.b ? 10 : threadPriority);
                    xh5Var.run();
                } else {
                    Object obj = this.a;
                    synchronized (obj) {
                        if (blockingQueue.peek() == null) {
                            this.d.getClass();
                            try {
                                obj.wait(30000L);
                            } catch (InterruptedException e2) {
                                if5 if5Var2 = ((ji5) this.d.b).f;
                                ji5.l(if5Var2);
                                if5Var2.j.c(e2, String.valueOf(getName()).concat(" was interrupted"));
                            }
                        }
                    }
                    synchronized (this.d.j) {
                        if (this.b.peek() == null) {
                            a();
                            a();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            a();
            throw th;
        }
    }
}
