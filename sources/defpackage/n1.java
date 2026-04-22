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
public abstract class n1 implements my1 {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(n1.class.getName());
    public static final rx f;
    public static final Object g;
    public volatile Object a;
    public volatile w0 b;
    public volatile l1 c;

    static {
        rx c1Var;
        try {
            c1Var = new y0(AtomicReferenceFieldUpdater.newUpdater(l1.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(l1.class, l1.class, "b"), AtomicReferenceFieldUpdater.newUpdater(n1.class, l1.class, "c"), AtomicReferenceFieldUpdater.newUpdater(n1.class, w0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(n1.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            c1Var = new c1();
        }
        f = c1Var;
        if (th != null) {
            e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        g = new Object();
    }

    public static void d(n1 n1Var) {
        w0 w0Var;
        w0 w0Var2;
        w0 w0Var3 = null;
        while (true) {
            l1 l1Var = n1Var.c;
            if (f.r(n1Var, l1Var, l1.c)) {
                while (l1Var != null) {
                    Thread thread = l1Var.a;
                    if (thread != null) {
                        l1Var.a = null;
                        LockSupport.unpark(thread);
                    }
                    l1Var = l1Var.b;
                }
                do {
                    w0Var = n1Var.b;
                } while (!f.p(n1Var, w0Var, w0.d));
                while (true) {
                    w0Var2 = w0Var3;
                    w0Var3 = w0Var;
                    if (w0Var3 == null) {
                        break;
                    }
                    w0Var = w0Var3.c;
                    w0Var3.c = w0Var2;
                }
                while (w0Var2 != null) {
                    w0Var3 = w0Var2.c;
                    Runnable runnable = w0Var2.a;
                    if (runnable instanceof a1) {
                        a1 a1Var = (a1) runnable;
                        n1Var = a1Var.a;
                        if (n1Var.a == a1Var) {
                            if (f.q(n1Var, a1Var, g(a1Var.b))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        e(runnable, w0Var2.b);
                    }
                    w0Var2 = w0Var3;
                }
                return;
            }
        }
    }

    public static void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object f(Object obj) throws ExecutionException {
        if (obj instanceof r0) {
            Throwable th = ((r0) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof u0) {
            throw new ExecutionException(((u0) obj).a);
        }
        if (obj == g) {
            return null;
        }
        return obj;
    }

    public static Object g(my1 my1Var) {
        Object obj;
        if (my1Var instanceof n1) {
            Object obj2 = ((n1) my1Var).a;
            if (!(obj2 instanceof r0)) {
                return obj2;
            }
            r0 r0Var = (r0) obj2;
            return r0Var.a ? r0Var.b != null ? new r0(r0Var.b, false) : r0.d : obj2;
        }
        boolean zIsCancelled = my1Var.isCancelled();
        boolean z = true;
        if ((!d) && zIsCancelled) {
            return r0.d;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = my1Var.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException e2) {
                if (zIsCancelled) {
                    return new r0(e2, false);
                }
                return new u0(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + my1Var, e2));
            } catch (ExecutionException e3) {
                return new u0(e3.getCause());
            } catch (Throwable th2) {
                return new u0(th2);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj == null ? g : obj;
    }

    @Override // defpackage.my1
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        w0 w0Var = this.b;
        w0 w0Var2 = w0.d;
        if (w0Var != w0Var2) {
            w0 w0Var3 = new w0(runnable, executor);
            do {
                w0Var3.c = w0Var;
                if (f.p(this, w0Var, w0Var3)) {
                    return;
                } else {
                    w0Var = this.b;
                }
            } while (w0Var != w0Var2);
        }
        e(runnable, executor);
    }

    public final void c(StringBuilder sb) {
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

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0051, code lost:
    
        return true;
     */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean cancel(boolean r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.a
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L8
            r3 = r1
            goto L9
        L8:
            r3 = r2
        L9:
            boolean r4 = r0 instanceof defpackage.a1
            r3 = r3 | r4
            if (r3 == 0) goto L59
            boolean r3 = defpackage.n1.d
            if (r3 == 0) goto L1f
            r0 r3 = new r0
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r5 = "Future.cancel() was called."
            r4.<init>(r5)
            r3.<init>(r4, r7)
            goto L26
        L1f:
            if (r7 == 0) goto L24
            r0 r3 = defpackage.r0.c
            goto L26
        L24:
            r0 r3 = defpackage.r0.d
        L26:
            r4 = r2
        L27:
            rx r5 = defpackage.n1.f
            boolean r5 = r5.q(r6, r0, r3)
            if (r5 == 0) goto L52
            d(r6)
            boolean r6 = r0 instanceof defpackage.a1
            if (r6 == 0) goto L51
            a1 r0 = (defpackage.a1) r0
            my1 r6 = r0.b
            boolean r0 = r6 instanceof defpackage.n1
            if (r0 == 0) goto L4e
            n1 r6 = (defpackage.n1) r6
            java.lang.Object r0 = r6.a
            if (r0 != 0) goto L46
            r4 = r1
            goto L47
        L46:
            r4 = r2
        L47:
            boolean r5 = r0 instanceof defpackage.a1
            r4 = r4 | r5
            if (r4 == 0) goto L51
            r4 = r1
            goto L27
        L4e:
            r6.cancel(r7)
        L51:
            return r1
        L52:
            java.lang.Object r0 = r6.a
            boolean r5 = r0 instanceof defpackage.a1
            if (r5 != 0) goto L27
            return r4
        L59:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n1.cancel(boolean):boolean");
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        l1 l1Var = l1.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if ((obj != null) && (!(obj instanceof a1))) {
            return f(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            l1 l1Var2 = this.c;
            if (l1Var2 != l1Var) {
                l1 l1Var3 = new l1();
                z = true;
                do {
                    rx rxVar = f;
                    rxVar.H(l1Var3, l1Var2);
                    if (rxVar.r(this, l1Var2, l1Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                i(l1Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && (!(obj2 instanceof a1))) {
                                return f(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        i(l1Var3);
                    } else {
                        l1Var2 = this.c;
                    }
                } while (l1Var2 != l1Var);
            }
            return f(this.a);
        }
        z = true;
        while (nanos > 0) {
            Object obj3 = this.a;
            if ((obj3 != null ? z : false) && (!(obj3 instanceof a1))) {
                return f(obj3);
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
            boolean z2 = (jConvert == 0 || nanos2 > 1000) ? z : false;
            if (jConvert > 0) {
                String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                if (z2) {
                    strConcat3 = strConcat3.concat(",");
                }
                strConcat2 = strConcat3.concat(" ");
            }
            if (z2) {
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
    public final String h() {
        Object obj = this.a;
        if (obj instanceof a1) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            my1 my1Var = ((a1) obj).b;
            return pk4.p(sb, my1Var == this ? "this future" : String.valueOf(my1Var), "]");
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void i(l1 l1Var) {
        l1Var.a = null;
        while (true) {
            l1 l1Var2 = this.c;
            if (l1Var2 == l1.c) {
                return;
            }
            l1 l1Var3 = null;
            while (l1Var2 != null) {
                l1 l1Var4 = l1Var2.b;
                if (l1Var2.a != null) {
                    l1Var3 = l1Var2;
                } else if (l1Var3 != null) {
                    l1Var3.b = l1Var4;
                    if (l1Var3.a == null) {
                        break;
                    }
                } else if (!f.r(this, l1Var2, l1Var4)) {
                    break;
                }
                l1Var2 = l1Var4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof r0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r2 instanceof a1)) & (this.a != null);
    }

    public final String toString() {
        String strH;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.a instanceof r0) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            c(sb);
        } else {
            try {
                strH = h();
            } catch (RuntimeException e2) {
                strH = "Exception thrown from implementation: " + e2.getClass();
            }
            if (strH != null && !strH.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strH);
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
        l1 l1Var = l1.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & (!(obj2 instanceof a1))) {
                return f(obj2);
            }
            l1 l1Var2 = this.c;
            if (l1Var2 != l1Var) {
                l1 l1Var3 = new l1();
                do {
                    rx rxVar = f;
                    rxVar.H(l1Var3, l1Var2);
                    if (rxVar.r(this, l1Var2, l1Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(l1Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof a1))));
                        return f(obj);
                    }
                    l1Var2 = this.c;
                } while (l1Var2 != l1Var);
            }
            return f(this.a);
        }
        throw new InterruptedException();
    }
}
