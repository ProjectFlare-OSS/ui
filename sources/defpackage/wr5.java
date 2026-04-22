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
public class wr5 implements q95 {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(wr5.class.getName());
    public static final ll0 f;
    public static final Object g;
    public volatile Object a;
    public volatile zf5 b;
    public volatile ep5 c;

    static {
        ll0 sn5Var;
        try {
            sn5Var = new xj5(AtomicReferenceFieldUpdater.newUpdater(ep5.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(ep5.class, ep5.class, "b"), AtomicReferenceFieldUpdater.newUpdater(wr5.class, ep5.class, "c"), AtomicReferenceFieldUpdater.newUpdater(wr5.class, zf5.class, "b"), AtomicReferenceFieldUpdater.newUpdater(wr5.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            sn5Var = new sn5();
        }
        Throwable th2 = th;
        f = sn5Var;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        g = new Object();
    }

    public static void d(wr5 wr5Var) {
        ep5 ep5Var;
        ll0 ll0Var;
        zf5 zf5Var;
        zf5 zf5Var2;
        zf5 zf5Var3;
        do {
            ep5Var = wr5Var.c;
            ll0Var = f;
        } while (!ll0Var.W(wr5Var, ep5Var, ep5.c));
        while (true) {
            zf5Var = null;
            if (ep5Var == null) {
                break;
            }
            Thread thread = ep5Var.a;
            if (thread != null) {
                ep5Var.a = null;
                LockSupport.unpark(thread);
            }
            ep5Var = ep5Var.b;
        }
        do {
            zf5Var2 = wr5Var.b;
        } while (!ll0Var.U(wr5Var, zf5Var2, zf5.d));
        while (true) {
            zf5Var3 = zf5Var;
            zf5Var = zf5Var2;
            if (zf5Var == null) {
                break;
            }
            zf5Var2 = zf5Var.c;
            zf5Var.c = zf5Var3;
        }
        while (zf5Var3 != null) {
            Runnable runnable = zf5Var3.a;
            zf5 zf5Var4 = zf5Var3.c;
            f(runnable, zf5Var3.b);
            zf5Var3 = zf5Var4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) throws ExecutionException {
        if (obj instanceof xa5) {
            Throwable th = ((xa5) obj).a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof ud5) {
            throw new ExecutionException(((ud5) obj).a);
        }
        if (obj == g) {
            return null;
        }
        return obj;
    }

    @Override // defpackage.q95
    public final void b(Runnable runnable, Executor executor) {
        executor.getClass();
        zf5 zf5Var = this.b;
        zf5 zf5Var2 = zf5.d;
        if (zf5Var != zf5Var2) {
            zf5 zf5Var3 = new zf5(runnable, executor);
            do {
                zf5Var3.c = zf5Var;
                if (f.U(this, zf5Var, zf5Var3)) {
                    return;
                } else {
                    zf5Var = this.b;
                }
            } while (zf5Var != zf5Var2);
        }
        f(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String c() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!f.V(this, obj, d ? new xa5(new CancellationException("Future.cancel() was called.")) : z ? xa5.b : xa5.c)) {
            return false;
        }
        d(this);
        return true;
    }

    public final void e(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e3) {
                sb.append("FAILURE, cause=[");
                sb.append(e3.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    public final void g(ep5 ep5Var) {
        ep5Var.a = null;
        while (true) {
            ep5 ep5Var2 = this.c;
            if (ep5Var2 != ep5.c) {
                ep5 ep5Var3 = null;
                while (ep5Var2 != null) {
                    ep5 ep5Var4 = ep5Var2.b;
                    if (ep5Var2.a != null) {
                        ep5Var3 = ep5Var2;
                    } else if (ep5Var3 != null) {
                        ep5Var3.b = ep5Var4;
                        if (ep5Var3.a == null) {
                            break;
                        }
                    } else if (!f.W(this, ep5Var2, ep5Var4)) {
                        break;
                    }
                    ep5Var2 = ep5Var4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if (obj != null) {
            return h(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            ep5 ep5Var = this.c;
            ep5 ep5Var2 = ep5.c;
            if (ep5Var != ep5Var2) {
                ep5 ep5Var3 = new ep5();
                do {
                    ll0 ll0Var = f;
                    ll0Var.S(ep5Var3, ep5Var);
                    if (ll0Var.W(this, ep5Var, ep5Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(ep5Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(ep5Var3);
                    } else {
                        ep5Var = this.c;
                    }
                } while (ep5Var != ep5Var2);
            }
            return h(this.a);
        }
        while (nanos > 0) {
            Object obj3 = this.a;
            if (obj3 != null) {
                return h(obj3);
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
            boolean z = true;
            if (jConvert != 0 && nanos2 <= 1000) {
                z = false;
            }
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

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof xa5;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.a != null;
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.a instanceof xa5) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            e(sb);
        } else {
            try {
                strConcat = c();
            } catch (RuntimeException e2) {
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (strConcat != null && !strConcat.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strConcat);
                sb.append("]");
            } else if (isDone()) {
                e(sb);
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
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return h(obj2);
            }
            ep5 ep5Var = this.c;
            ep5 ep5Var2 = ep5.c;
            if (ep5Var != ep5Var2) {
                ep5 ep5Var3 = new ep5();
                do {
                    ll0 ll0Var = f;
                    ll0Var.S(ep5Var3, ep5Var);
                    if (ll0Var.W(this, ep5Var, ep5Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(ep5Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    ep5Var = this.c;
                } while (ep5Var != ep5Var2);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
