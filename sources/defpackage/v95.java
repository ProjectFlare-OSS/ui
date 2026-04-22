package defpackage;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v95 extends x75 implements q95 {
    public q95 h;
    public ScheduledFuture i;

    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof n75) {
            Throwable th = ((n75) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof q75) {
            throw new ExecutionException(((q75) obj).a);
        }
        if (obj == x75.d) {
            return null;
        }
        return obj;
    }

    public static boolean g(Object obj) {
        return !(obj instanceof o75);
    }

    public static Object h(q95 q95Var) {
        Object obj;
        Throwable thD;
        if (q95Var instanceof v95) {
            Object n75Var = ((v95) q95Var).a;
            if (n75Var instanceof n75) {
                n75 n75Var2 = (n75) n75Var;
                if (n75Var2.a) {
                    Throwable th = n75Var2.b;
                    n75Var = th != null ? new n75(th, false) : n75.d;
                }
            }
            Objects.requireNonNull(n75Var);
            return n75Var;
        }
        if ((q95Var instanceof x75) && (thD = ((x75) q95Var).d()) != null) {
            return new q75(thD);
        }
        boolean zIsCancelled = q95Var.isCancelled();
        boolean z = true;
        if ((!x75.f) && zIsCancelled) {
            n75 n75Var3 = n75.d;
            Objects.requireNonNull(n75Var3);
            return n75Var3;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    try {
                        obj = q95Var.get();
                        break;
                    } catch (Error e) {
                        e = e;
                        return new q75(e);
                    }
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th2) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (Error | Exception e2) {
                e = e2;
                return new q75(e);
            } catch (CancellationException e3) {
                return !zIsCancelled ? new q75(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(q95Var)), e3)) : new n75(e3, false);
            } catch (ExecutionException e4) {
                return zIsCancelled ? new n75(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(q95Var)), e4), false) : new q75(e4.getCause());
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return zIsCancelled ? new n75(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(q95Var))), false) : obj == null ? x75.d : obj;
    }

    public static void j(v95 v95Var) {
        r75 r75Var;
        r75 r75Var2 = null;
        while (true) {
            v95Var.getClass();
            for (w75 w75VarG = x75.g.G(v95Var); w75VarG != null; w75VarG = w75VarG.b) {
                Thread thread = w75VarG.a;
                if (thread != null) {
                    w75VarG.a = null;
                    LockSupport.unpark(thread);
                }
            }
            q95 q95Var = v95Var.h;
            if ((v95Var.a instanceof n75) & (q95Var != null)) {
                Object obj = v95Var.a;
                q95Var.cancel((obj instanceof n75) && ((n75) obj).a);
            }
            ScheduledFuture scheduledFuture = v95Var.i;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            v95Var.h = null;
            v95Var.i = null;
            r75 r75Var3 = r75Var2;
            r75 r75VarF = x75.g.F(v95Var);
            r75 r75Var4 = r75Var3;
            while (r75VarF != null) {
                r75 r75Var5 = r75VarF.c;
                r75VarF.c = r75Var4;
                r75Var4 = r75VarF;
                r75VarF = r75Var5;
            }
            while (r75Var4 != null) {
                Runnable runnable = r75Var4.a;
                r75Var = r75Var4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof o75) {
                    o75 o75Var = (o75) runnable;
                    v95Var = o75Var.a;
                    if (v95Var.a == o75Var) {
                        if (x75.g.K(v95Var, o75Var, h(o75Var.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = r75Var4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                r75Var4 = r75Var;
            }
            return;
            r75Var2 = r75Var;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            x75.e.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e);
        }
    }

    @Override // defpackage.q95
    public final void b(Runnable runnable, Executor executor) {
        r75 r75Var;
        r75 r75Var2 = r75.d;
        if (executor == null) {
            ki4.q("Executor was null.");
            return;
        }
        if (!isDone() && (r75Var = this.b) != r75Var2) {
            r75 r75Var3 = new r75(runnable, executor);
            do {
                r75Var3.c = r75Var;
                if (x75.g.J(this, r75Var, r75Var3)) {
                    return;
                } else {
                    r75Var = this.b;
                }
            } while (r75Var != r75Var2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        n75 n75Var;
        Object obj = this.a;
        if (!(obj instanceof o75) && !(obj == null)) {
            return false;
        }
        if (x75.f) {
            n75Var = new n75(new CancellationException("Future.cancel() was called."), z);
        } else {
            n75Var = z ? n75.c : n75.d;
            Objects.requireNonNull(n75Var);
        }
        boolean z2 = false;
        while (true) {
            if (x75.g.K(this, obj, n75Var)) {
                j(this);
                if (!(obj instanceof o75)) {
                    break;
                }
                q95 q95Var = ((o75) obj).b;
                if (!(q95Var instanceof v95)) {
                    q95Var.cancel(z);
                    break;
                }
                this = (v95) q95Var;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof o75)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.a;
                if (g(obj)) {
                    return z2;
                }
            }
        }
        return true;
    }

    @Override // defpackage.x75
    public final Throwable d() {
        if (!(this instanceof v95)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof q75) {
            return ((q75) obj).a;
        }
        return null;
    }

    public final String f() {
        q95 q95Var = this.h;
        ScheduledFuture scheduledFuture = this.i;
        if (q95Var == null) {
            return null;
        }
        String strQ = s82.q("inputFuture=[", q95Var.toString(), "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return strQ + ", remaining delay=[" + delay + " ms]";
            }
        }
        return strQ;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long j2;
        w75 w75Var = w75.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if ((obj != null) && g(obj)) {
            return e(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            w75 w75Var2 = this.c;
            if (w75Var2 != w75Var) {
                w75 w75Var3 = new w75();
                while (true) {
                    jg0 jg0Var = x75.g;
                    jg0Var.H(w75Var3, w75Var2);
                    if (jg0Var.L(this, w75Var2, w75Var3)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                c(w75Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        c(w75Var3);
                    } else {
                        long j4 = j3;
                        w75Var2 = this.c;
                        if (w75Var2 == w75Var) {
                            break;
                        }
                        j3 = j4;
                    }
                }
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.a;
            if ((obj4 != null) && g(obj4)) {
                return e(obj4);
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
        if (nanos + 1000 < j2) {
            String strConcat2 = strConcat.concat(" (plus ");
            long j5 = -nanos;
            long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == j2 || nanos2 > 1000;
            if (jConvert > j2) {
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

    public final void i(StringBuilder sb) {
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
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[");
                sb.append(e.getCause());
                sb.append("]");
                return;
            } catch (Exception e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        if (obj == null) {
            sb.append("null");
        } else if (obj == this) {
            sb.append("this future");
        } else {
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof n75;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.a;
        return (obj != null) & g(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v95.toString():java.lang.String");
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        w75 w75Var = w75.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            w75 w75Var2 = this.c;
            if (w75Var2 != w75Var) {
                w75 w75Var3 = new w75();
                do {
                    jg0 jg0Var = x75.g;
                    jg0Var.H(w75Var3, w75Var2);
                    if (jg0Var.L(this, w75Var2, w75Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                c(w75Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    w75Var2 = this.c;
                } while (w75Var2 != w75Var);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
