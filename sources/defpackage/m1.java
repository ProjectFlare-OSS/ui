package defpackage;

import java.util.Locale;
import java.util.Objects;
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
public abstract class m1 implements my1 {
    public static final boolean d;
    public static final Logger e;
    public static final ow f;
    public static final Object g;
    public volatile Object a;
    public volatile v0 b;
    public volatile k1 c;

    static {
        boolean z;
        Throwable th;
        ow b1Var;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(m1.class.getName());
        Throwable th2 = null;
        try {
            b1Var = new j1();
            th = null;
        } catch (Error | RuntimeException e2) {
            th = e2;
            try {
                b1Var = new x0(AtomicReferenceFieldUpdater.newUpdater(k1.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(k1.class, k1.class, "b"), AtomicReferenceFieldUpdater.newUpdater(m1.class, k1.class, "c"), AtomicReferenceFieldUpdater.newUpdater(m1.class, v0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(m1.class, Object.class, "a"));
            } catch (Error | RuntimeException e3) {
                th2 = e3;
                b1Var = new b1();
            }
        }
        f = b1Var;
        if (th2 != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.log(level, "UnsafeAtomicHelper is broken!", th);
            logger.log(level, "SafeAtomicHelper is broken!", th2);
        }
        g = new Object();
    }

    public static void f(m1 m1Var, boolean z) {
        v0 v0Var = null;
        while (true) {
            for (k1 k1VarT = f.t(m1Var); k1VarT != null; k1VarT = k1VarT.b) {
                Thread thread = k1VarT.a;
                if (thread != null) {
                    k1VarT.a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                m1Var.j();
                z = false;
            }
            m1Var.d();
            v0 v0Var2 = v0Var;
            v0 v0VarS = f.s(m1Var);
            v0 v0Var3 = v0Var2;
            while (v0VarS != null) {
                v0 v0Var4 = v0VarS.c;
                v0VarS.c = v0Var3;
                v0Var3 = v0VarS;
                v0VarS = v0Var4;
            }
            while (v0Var3 != null) {
                v0Var = v0Var3.c;
                Runnable runnable = v0Var3.a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof z0) {
                    z0 z0Var = (z0) runnable;
                    m1Var = z0Var.a;
                    if (m1Var.a == z0Var) {
                        if (f.g(m1Var, z0Var, i(z0Var.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = v0Var3.b;
                    Objects.requireNonNull(executor);
                    g(runnable, executor);
                }
                v0Var3 = v0Var;
            }
            return;
        }
    }

    public static void g(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object h(Object obj) throws ExecutionException {
        if (obj instanceof q0) {
            Throwable th = ((q0) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof t0) {
            throw new ExecutionException(((t0) obj).a);
        }
        if (obj == g) {
            return null;
        }
        return obj;
    }

    public static Object i(my1 my1Var) {
        Object obj;
        Throwable thP;
        if (my1Var instanceof d1) {
            Object q0Var = ((m1) my1Var).a;
            if (q0Var instanceof q0) {
                q0 q0Var2 = (q0) q0Var;
                if (q0Var2.a) {
                    q0Var = q0Var2.b != null ? new q0(q0Var2.b, false) : q0.d;
                }
            }
            Objects.requireNonNull(q0Var);
            return q0Var;
        }
        if ((my1Var instanceof m1) && (thP = ((m1) my1Var).p()) != null) {
            return new t0(thP);
        }
        boolean zIsCancelled = my1Var.isCancelled();
        boolean z = true;
        if ((!d) && zIsCancelled) {
            q0 q0Var3 = q0.d;
            Objects.requireNonNull(q0Var3);
            return q0Var3;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    try {
                        obj = my1Var.get();
                        break;
                    } catch (Error e2) {
                        e = e2;
                        return new t0(e);
                    }
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (Error | RuntimeException e3) {
                e = e3;
                return new t0(e);
            } catch (CancellationException e4) {
                if (zIsCancelled) {
                    return new q0(e4, false);
                }
                return new t0(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + my1Var, e4));
            } catch (ExecutionException e5) {
                if (!zIsCancelled) {
                    return new t0(e5.getCause());
                }
                return new q0(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + my1Var, e5), false);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (!zIsCancelled) {
            return obj == null ? g : obj;
        }
        return new q0(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + my1Var), false);
    }

    @Override // defpackage.my1
    public void a(Runnable runnable, Executor executor) {
        v0 v0Var;
        v0 v0Var2 = v0.d;
        mk5.q(executor, "Executor was null.");
        if (!isDone() && (v0Var = this.b) != v0Var2) {
            v0 v0Var3 = new v0(runnable, executor);
            do {
                v0Var3.c = v0Var;
                if (f.f(this, v0Var, v0Var3)) {
                    return;
                } else {
                    v0Var = this.b;
                }
            } while (v0Var != v0Var2);
        }
        g(runnable, executor);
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
        e(sb, obj);
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        q0 q0Var;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof z0)) {
            return false;
        }
        if (d) {
            q0Var = new q0(new CancellationException("Future.cancel() was called."), z);
        } else {
            q0Var = z ? q0.c : q0.d;
            Objects.requireNonNull(q0Var);
        }
        boolean z2 = false;
        while (true) {
            if (f.g(this, obj, q0Var)) {
                f(this, z);
                if (!(obj instanceof z0)) {
                    break;
                }
                my1 my1Var = ((z0) obj).b;
                if (!(my1Var instanceof d1)) {
                    my1Var.cancel(z);
                    break;
                }
                this = (m1) my1Var;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof z0)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.a;
                if (!(obj instanceof z0)) {
                    return z2;
                }
            }
        }
        return true;
    }

    public void d() {
    }

    public final void e(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        long j2;
        k1 k1Var = k1.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if ((obj != null) && (!(obj instanceof z0))) {
            return h(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            k1 k1Var2 = this.c;
            if (k1Var2 != k1Var) {
                k1 k1Var3 = new k1();
                z = true;
                while (true) {
                    ow owVar = f;
                    owVar.C(k1Var3, k1Var2);
                    if (owVar.h(this, k1Var2, k1Var3)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                l(k1Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && (!(obj2 instanceof z0))) {
                                return h(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        l(k1Var3);
                    } else {
                        long j4 = j3;
                        k1Var2 = this.c;
                        if (k1Var2 == k1Var) {
                            break;
                        }
                        j3 = j4;
                    }
                }
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return h(obj3);
        }
        z = true;
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.a;
            if ((obj4 != null ? z : false) && (!(obj4 instanceof z0))) {
                return h(obj4);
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
            boolean z2 = (jConvert == j2 || nanos2 > 1000) ? z : false;
            if (jConvert > j2) {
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

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.a instanceof q0;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return (!(r2 instanceof z0)) & (this.a != null);
    }

    public void j() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String k() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void l(k1 k1Var) {
        k1Var.a = null;
        while (true) {
            k1 k1Var2 = this.c;
            if (k1Var2 == k1.c) {
                return;
            }
            k1 k1Var3 = null;
            while (k1Var2 != null) {
                k1 k1Var4 = k1Var2.b;
                if (k1Var2.a != null) {
                    k1Var3 = k1Var2;
                } else if (k1Var3 != null) {
                    k1Var3.b = k1Var4;
                    if (k1Var3.a == null) {
                        break;
                    }
                } else if (!f.h(this, k1Var2, k1Var4)) {
                    break;
                }
                k1Var2 = k1Var4;
            }
            return;
        }
    }

    public boolean m(Object obj) {
        if (obj == null) {
            obj = g;
        }
        if (!f.g(this, null, obj)) {
            return false;
        }
        f(this, false);
        return true;
    }

    public boolean n(Throwable th) {
        th.getClass();
        if (!f.g(this, null, new t0(th))) {
            return false;
        }
        f(this, false);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean o(defpackage.my1 r6) {
        /*
            r5 = this;
            r6.getClass()
            java.lang.Object r0 = r5.a
            r1 = 0
            if (r0 != 0) goto L46
            boolean r0 = r6.isDone()
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L20
            java.lang.Object r6 = i(r6)
            ow r0 = defpackage.m1.f
            boolean r6 = r0.g(r5, r3, r6)
            if (r6 == 0) goto L51
            f(r5, r1)
            return r2
        L20:
            z0 r0 = new z0
            r0.<init>(r5, r6)
            ow r4 = defpackage.m1.f
            boolean r3 = r4.g(r5, r3, r0)
            if (r3 == 0) goto L44
            ep0 r1 = defpackage.ep0.a     // Catch: java.lang.Error -> L33 java.lang.RuntimeException -> L35
            r6.a(r0, r1)     // Catch: java.lang.Error -> L33 java.lang.RuntimeException -> L35
            return r2
        L33:
            r6 = move-exception
            goto L36
        L35:
            r6 = move-exception
        L36:
            t0 r1 = new t0     // Catch: java.lang.Throwable -> L3c
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L3c
            goto L3e
        L3c:
            t0 r1 = defpackage.t0.b
        L3e:
            ow r6 = defpackage.m1.f
            r6.g(r5, r0, r1)
            return r2
        L44:
            java.lang.Object r0 = r5.a
        L46:
            boolean r5 = r0 instanceof defpackage.q0
            if (r5 == 0) goto L51
            q0 r0 = (defpackage.q0) r0
            boolean r5 = r0.a
            r6.cancel(r5)
        L51:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m1.o(my1):boolean");
    }

    public final Throwable p() {
        if (!(this instanceof d1)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof t0) {
            return ((t0) obj).a;
        }
        return null;
    }

    public final boolean q() {
        Object obj = this.a;
        return (obj instanceof q0) && ((q0) obj).a;
    }

    public String toString() {
        String strK;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            c(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof z0) {
                sb.append(", setFuture=[");
                my1 my1Var = ((z0) obj).b;
                try {
                    if (my1Var == this) {
                        sb.append("this future");
                    } else {
                        sb.append(my1Var);
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                } catch (StackOverflowError e3) {
                    e = e3;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strK = k();
                    if (ws2.a(strK)) {
                        strK = null;
                    }
                } catch (RuntimeException | StackOverflowError e4) {
                    strK = "Exception thrown from implementation: " + e4.getClass();
                }
                if (strK != null) {
                    sb.append(", info=[");
                    sb.append(strK);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                c(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        k1 k1Var = k1.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & (!(obj2 instanceof z0))) {
                return h(obj2);
            }
            k1 k1Var2 = this.c;
            if (k1Var2 != k1Var) {
                k1 k1Var3 = new k1();
                do {
                    ow owVar = f;
                    owVar.C(k1Var3, k1Var2);
                    if (owVar.h(this, k1Var2, k1Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                l(k1Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof z0))));
                        return h(obj);
                    }
                    k1Var2 = this.c;
                } while (k1Var2 != k1Var);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return h(obj3);
        }
        throw new InterruptedException();
    }
}
