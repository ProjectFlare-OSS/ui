package defpackage;

import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rk3 implements Closeable {
    public static final ExecutorService j = Executors.newCachedThreadPool();
    public volatile int a;
    public final Process b;
    public final pk3 c;
    public final ok3 d;
    public final ok3 e;
    public final ReentrantLock f;
    public final Condition g;
    public final ArrayDeque h;
    public boolean i;

    public rk3(sx sxVar, Process process) throws IOException {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f = reentrantLock;
        this.g = reentrantLock.newCondition();
        this.h = new ArrayDeque();
        this.i = false;
        this.a = -1;
        this.b = process;
        OutputStream outputStream = process.getOutputStream();
        this.c = new pk3(outputStream instanceof BufferedOutputStream ? outputStream : new BufferedOutputStream(outputStream));
        this.d = new ok3(process.getInputStream());
        this.e = new ok3(process.getErrorStream());
        FutureTask futureTask = new FutureTask(new oa0(6, this));
        j.execute(futureTask);
        try {
            try {
                this.a = ((Integer) futureTask.get(sxVar.a, TimeUnit.SECONDS)).intValue();
            } catch (InterruptedException e) {
                throw new IOException("Shell check interrupted", e);
            } catch (ExecutionException e2) {
                Throwable cause = e2.getCause();
                if (!(cause instanceof IOException)) {
                    throw new IOException("Unknown ExecutionException", cause);
                }
                throw ((IOException) cause);
            } catch (TimeoutException e3) {
                throw new IOException("Shell check timeout", e3);
            }
        } catch (IOException e4) {
            e();
            throw e4;
        }
    }

    public final synchronized void b(nk3 nk3Var) {
        if (this.a < 0) {
            nk3Var.b();
            return;
        }
        ei4.h(this.d);
        ei4.h(this.e);
        try {
            this.c.write(10);
            this.c.flush();
            nk3Var.a(this.c, this.d, this.e);
        } catch (IOException unused) {
            e();
            nk3Var.b();
        }
    }

    public final void c(jr2 jr2Var) {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            if (this.i) {
                qk3 qk3Var = new qk3(reentrantLock.newCondition());
                this.h.offer(qk3Var);
                while (!qk3Var.b) {
                    try {
                        qk3Var.a.await();
                    } catch (InterruptedException unused) {
                    }
                }
            }
            this.i = true;
            reentrantLock.unlock();
            b(jr2Var);
            d(true);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.a < 0) {
            return;
        }
        e();
    }

    public final nk3 d(boolean z) {
        ArrayDeque arrayDeque = this.h;
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            nk3 nk3Var = (nk3) arrayDeque.poll();
            if (nk3Var == null) {
                this.i = false;
                this.g.signalAll();
                return null;
            }
            if (nk3Var instanceof qk3) {
                qk3 qk3Var = (qk3) nk3Var;
                qk3Var.b = true;
                qk3Var.a.signal();
                return null;
            }
            if (!z) {
                return nk3Var;
            }
            arrayDeque.offerFirst(nk3Var);
            reentrantLock.unlock();
            j.execute(new f62(21, this));
            return null;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void e() {
        this.a = -1;
        try {
            this.c.b();
        } catch (IOException unused) {
        }
        try {
            this.e.b();
        } catch (IOException unused2) {
        }
        try {
            this.d.b();
        } catch (IOException unused3) {
        }
        this.b.destroy();
    }
}
