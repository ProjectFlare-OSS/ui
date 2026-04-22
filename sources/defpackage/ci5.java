package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ci5 extends ik5 {
    public static final AtomicLong l = new AtomicLong(Long.MIN_VALUE);
    public ai5 d;
    public ai5 e;
    public final PriorityBlockingQueue f;
    public final LinkedBlockingQueue g;
    public final vh5 h;
    public final vh5 i;
    public final Object j;
    public final Semaphore k;

    public ci5(ji5 ji5Var) {
        super(ji5Var);
        this.j = new Object();
        this.k = new Semaphore(2);
        this.f = new PriorityBlockingQueue();
        this.g = new LinkedBlockingQueue();
        this.h = new vh5(this, "Thread death: Uncaught exception on worker thread");
        this.i = new vh5(this, "Thread death: Uncaught exception on network thread");
    }

    public final void A(Runnable runnable) {
        r();
        C(new xh5(this, runnable, true, "Task exception on worker thread"));
    }

    public final void B(Runnable runnable) {
        r();
        xh5 xh5Var = new xh5(this, runnable, false, "Task exception on network thread");
        synchronized (this.j) {
            try {
                LinkedBlockingQueue linkedBlockingQueue = this.g;
                linkedBlockingQueue.add(xh5Var);
                ai5 ai5Var = this.e;
                if (ai5Var == null) {
                    ai5 ai5Var2 = new ai5(this, "Measurement Network", linkedBlockingQueue);
                    this.e = ai5Var2;
                    ai5Var2.setUncaughtExceptionHandler(this.i);
                    this.e.start();
                } else {
                    Object obj = ai5Var.a;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void C(xh5 xh5Var) {
        synchronized (this.j) {
            try {
                PriorityBlockingQueue priorityBlockingQueue = this.f;
                priorityBlockingQueue.add(xh5Var);
                ai5 ai5Var = this.d;
                if (ai5Var == null) {
                    ai5 ai5Var2 = new ai5(this, "Measurement Worker", priorityBlockingQueue);
                    this.d = ai5Var2;
                    ai5Var2.setUncaughtExceptionHandler(this.h);
                    this.d.start();
                } else {
                    Object obj = ai5Var.a;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wq
    public final void p() {
        if (Thread.currentThread() == this.d) {
            return;
        }
        xw.p("Call expected from worker thread");
    }

    @Override // defpackage.ik5
    public final boolean q() {
        return false;
    }

    public final void t() {
        if (Thread.currentThread() == this.e) {
            return;
        }
        xw.p("Call expected from network thread");
    }

    public final void u() {
        if (Thread.currentThread() != this.d) {
            return;
        }
        xw.p("Call not expected from worker thread");
    }

    public final boolean v() {
        return Thread.currentThread() == this.d;
    }

    public final xh5 w(Callable callable) {
        r();
        xh5 xh5Var = new xh5(this, callable, false);
        if (Thread.currentThread() != this.d) {
            C(xh5Var);
            return xh5Var;
        }
        if (!this.f.isEmpty()) {
            if5 if5Var = ((ji5) this.b).f;
            ji5.l(if5Var);
            if5Var.j.b("Callable skipped the worker queue.");
        }
        xh5Var.run();
        return xh5Var;
    }

    public final xh5 x(Callable callable) {
        r();
        xh5 xh5Var = new xh5(this, callable, true);
        if (Thread.currentThread() == this.d) {
            xh5Var.run();
            return xh5Var;
        }
        C(xh5Var);
        return xh5Var;
    }

    public final void y(Runnable runnable) {
        r();
        n95.j(runnable);
        C(new xh5(this, runnable, false, "Task exception on worker thread"));
    }

    public final Object z(AtomicReference atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            ci5 ci5Var = ((ji5) this.b).g;
            ji5.l(ci5Var);
            ci5Var.y(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                if5 if5Var = ((ji5) this.b).f;
                ji5.l(if5Var);
                sb0 sb0Var = if5Var.j;
                StringBuilder sb = new StringBuilder(str.length() + 24);
                sb.append("Interrupted waiting for ");
                sb.append(str);
                sb0Var.b(sb.toString());
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            if5 if5Var2 = ((ji5) this.b).f;
            ji5.l(if5Var2);
            if5Var2.j.b("Timed out waiting for ".concat(str));
        }
        return obj;
    }
}
