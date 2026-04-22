package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n2 implements my1 {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(n2.class.getName());
    public static final dk0 f;
    public static final Object g;
    public volatile Object a;
    public volatile j2 b;
    public volatile m2 c;

    static {
        dk0 l2Var;
        try {
            l2Var = new k2(AtomicReferenceFieldUpdater.newUpdater(m2.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(m2.class, m2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(n2.class, m2.class, "c"), AtomicReferenceFieldUpdater.newUpdater(n2.class, j2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(n2.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            l2Var = new l2();
        }
        f = l2Var;
        if (th != null) {
            e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        g = new Object();
    }

    public static void e(n2 n2Var) {
        m2 m2Var;
        j2 j2Var;
        j2 j2Var2;
        j2 j2Var3;
        do {
            m2Var = n2Var.c;
        } while (!f.l(n2Var, m2Var, m2.c));
        while (true) {
            j2Var = null;
            if (m2Var == null) {
                break;
            }
            Thread thread = m2Var.a;
            if (thread != null) {
                m2Var.a = null;
                LockSupport.unpark(thread);
            }
            m2Var = m2Var.b;
        }
        n2Var.d();
        do {
            j2Var2 = n2Var.b;
        } while (!f.j(n2Var, j2Var2, j2.d));
        while (true) {
            j2Var3 = j2Var;
            j2Var = j2Var2;
            if (j2Var == null) {
                break;
            }
            j2Var2 = j2Var.c;
            j2Var.c = j2Var3;
        }
        while (j2Var3 != null) {
            j2 j2Var4 = j2Var3.c;
            f(j2Var3.a, j2Var3.b);
            j2Var3 = j2Var4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object g(Object obj) throws ExecutionException {
        if (obj instanceof h2) {
            Throwable th = ((h2) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof i2) {
            throw new ExecutionException(((i2) obj).a);
        }
        if (obj == g) {
            return null;
        }
        return obj;
    }

    public static Object h(n2 n2Var) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = n2Var.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // defpackage.my1
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        j2 j2Var = this.b;
        j2 j2Var2 = j2.d;
        if (j2Var != j2Var2) {
            j2 j2Var3 = new j2(runnable, executor);
            do {
                j2Var3.c = j2Var;
                if (f.j(this, j2Var, j2Var3)) {
                    return;
                } else {
                    j2Var = this.b;
                }
            } while (j2Var != j2Var2);
        }
        f(runnable, executor);
    }

    public final void c(StringBuilder sb) {
        try {
            Object objH = h(this);
            sb.append("SUCCESS, result=[");
            sb.append(objH == this ? "this future" : String.valueOf(objH));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj == null) {
            if (f.k(this, obj, d ? new h2(new CancellationException("Future.cancel() was called."), z) : z ? h2.c : h2.d)) {
                e(this);
                return true;
            }
        }
        return false;
    }

    public void d() {
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        m2 m2Var = m2.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if (obj != null) {
            return g(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            m2 m2Var2 = this.c;
            if (m2Var2 != m2Var) {
                m2 m2Var3 = new m2();
                do {
                    dk0 dk0Var = f;
                    dk0Var.K(m2Var3, m2Var2);
                    if (dk0Var.l(this, m2Var2, m2Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                j(m2Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return g(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        j(m2Var3);
                    } else {
                        m2Var2 = this.c;
                    }
                } while (m2Var2 != m2Var);
            }
            return g(this.a);
        }
        while (nanos > 0) {
            Object obj3 = this.a;
            if (obj3 != null) {
                return g(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strConcat = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strConcat2 = strConcat.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                if (z) {
                    strConcat3 = strConcat3.concat(",");
                }
                strConcat2 = strConcat3.concat(" ");
            }
            if (z) {
                strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
            }
            strConcat = strConcat2.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(s82.y(strConcat, " for ", string));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String i() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof h2;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.a != null;
    }

    public final void j(m2 m2Var) {
        m2Var.a = null;
        while (true) {
            m2 m2Var2 = this.c;
            if (m2Var2 == m2.c) {
                return;
            }
            m2 m2Var3 = null;
            while (m2Var2 != null) {
                m2 m2Var4 = m2Var2.b;
                if (m2Var2.a != null) {
                    m2Var3 = m2Var2;
                } else if (m2Var3 != null) {
                    m2Var3.b = m2Var4;
                    if (m2Var3.a == null) {
                        break;
                    }
                } else if (!f.l(this, m2Var2, m2Var4)) {
                    break;
                }
                m2Var2 = m2Var4;
            }
            return;
        }
    }

    public boolean k(Object obj) {
        if (obj == null) {
            obj = g;
        }
        if (!f.k(this, null, obj)) {
            return false;
        }
        e(this);
        return true;
    }

    public boolean l(Throwable th) {
        th.getClass();
        if (!f.k(this, null, new i2(th))) {
            return false;
        }
        e(this);
        return true;
    }

    public final String toString() {
        String strI;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.a instanceof h2) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            c(sb);
        } else {
            try {
                strI = i();
            } catch (RuntimeException e2) {
                strI = "Exception thrown from implementation: " + e2.getClass();
            }
            if (strI != null && !strI.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strI);
                sb.append("]");
            } else if (isDone()) {
                c(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        m2 m2Var = m2.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return g(obj2);
            }
            m2 m2Var2 = this.c;
            if (m2Var2 != m2Var) {
                m2 m2Var3 = new m2();
                do {
                    dk0 dk0Var = f;
                    dk0Var.K(m2Var3, m2Var2);
                    if (dk0Var.l(this, m2Var2, m2Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                j(m2Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return g(obj);
                    }
                    m2Var2 = this.c;
                } while (m2Var2 != m2Var);
            }
            return g(this.a);
        }
        throw new InterruptedException();
    }
}
