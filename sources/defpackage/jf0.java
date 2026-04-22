package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jf0 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater h = AtomicLongFieldUpdater.newUpdater(jf0.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater i = AtomicLongFieldUpdater.newUpdater(jf0.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater j = AtomicIntegerFieldUpdater.newUpdater(jf0.class, "_isTerminated$volatile");
    public static final n9 k = new n9("NOT_IN_STACK", 7);
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final bb1 e;
    public final bb1 f;
    public final m63 g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public jf0(int i2, int i3, long j2, String str) {
        this.a = i2;
        this.b = i3;
        this.c = j2;
        this.d = str;
        if (i2 < 1) {
            xw.o(pk4.l(i2, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i3 < i2) {
            xw.o(pk4.j(i3, i2, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i3 > 2097150) {
            xw.o(pk4.l(i3, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j2 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j2 + " must be positive").toString());
        }
        this.e = new bb1();
        this.f = new bb1();
        this.g = new m63((i2 + 1) * 2);
        this.controlState$volatile = ((long) i2) << 42;
    }

    public static /* synthetic */ void d(jf0 jf0Var, Runnable runnable, int i2) {
        jf0Var.c(runnable, false, (i2 & 4) == 0);
    }

    public final int b() {
        synchronized (this.g) {
            try {
                if (j.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = i;
                long j2 = atomicLongFieldUpdater.get(this);
                int i2 = (int) (j2 & 2097151);
                int i3 = i2 - ((int) ((j2 & 4398044413952L) >> 21));
                if (i3 < 0) {
                    i3 = 0;
                }
                if (i3 >= this.a) {
                    return 0;
                }
                if (i2 >= this.b) {
                    return 0;
                }
                int i4 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i4 <= 0 || this.g.b(i4) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                hf0 hf0Var = new hf0(this, i4);
                this.g.c(i4, hf0Var);
                if (i4 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i5 = i3 + 1;
                hf0Var.start();
                return i5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Runnable runnable, boolean z, boolean z2) {
        ex3 jx3Var;
        if0 if0Var;
        mx3.f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof ex3) {
            jx3Var = (ex3) runnable;
            jx3Var.a = jNanoTime;
            jx3Var.b = z;
        } else {
            jx3Var = new jx3(runnable, jNanoTime, z);
        }
        boolean z3 = jx3Var.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = i;
        long jAddAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        hf0 hf0Var = threadCurrentThread instanceof hf0 ? (hf0) threadCurrentThread : null;
        if (hf0Var == null || hf0Var.h != this) {
            hf0Var = null;
        }
        if (hf0Var != null && (if0Var = hf0Var.c) != if0.e && (jx3Var.b || if0Var != if0.b)) {
            hf0Var.g = true;
            mg4 mg4Var = hf0Var.a;
            if (z2) {
                jx3Var = mg4Var.a(jx3Var);
            } else {
                mg4Var.getClass();
                ex3 ex3Var = (ex3) mg4.b.getAndSet(mg4Var, jx3Var);
                jx3Var = ex3Var == null ? null : mg4Var.a(ex3Var);
            }
        }
        if (jx3Var != null) {
            if (!(jx3Var.b ? this.f.a(jx3Var) : this.e.a(jx3Var))) {
                throw new RejectedExecutionException(pk4.p(new StringBuilder(), this.d, " was terminated"));
            }
        }
        if (z3) {
            if (n() || h(jAddAndGet)) {
                return;
            }
            n();
            return;
        }
        if (n() || h(atomicLongFieldUpdater.get(this))) {
            return;
        }
        n();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0085  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() throws java.lang.InterruptedException {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = defpackage.jf0.j
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof defpackage.hf0
            r3 = 0
            if (r1 == 0) goto L17
            hf0 r0 = (defpackage.hf0) r0
            goto L18
        L17:
            r0 = r3
        L18:
            if (r0 == 0) goto L1e
            jf0 r1 = r0.h
            if (r1 == r8) goto L1f
        L1e:
            r0 = r3
        L1f:
            m63 r1 = r8.g
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = defpackage.jf0.i     // Catch: java.lang.Throwable -> Lbe
            long r4 = r4.get(r8)     // Catch: java.lang.Throwable -> Lbe
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r4 = (int) r4
            monitor-exit(r1)
            if (r2 > r4) goto L73
            r1 = r2
        L31:
            m63 r5 = r8.g
            java.lang.Object r5 = r5.b(r1)
            r5.getClass()
            hf0 r5 = (defpackage.hf0) r5
            if (r5 == r0) goto L6e
        L3e:
            java.lang.Thread$State r6 = r5.getState()
            java.lang.Thread$State r7 = java.lang.Thread.State.TERMINATED
            if (r6 == r7) goto L4f
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r6 = 10000(0x2710, double:4.9407E-320)
            r5.join(r6)
            goto L3e
        L4f:
            mg4 r5 = r5.a
            bb1 r6 = r8.f
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = defpackage.mg4.b
            java.lang.Object r7 = r7.getAndSet(r5, r3)
            ex3 r7 = (defpackage.ex3) r7
            if (r7 == 0) goto L63
            r6.a(r7)
        L63:
            ex3 r7 = r5.b()
            if (r7 != 0) goto L6a
            goto L6e
        L6a:
            r6.a(r7)
            goto L63
        L6e:
            if (r1 == r4) goto L73
            int r1 = r1 + 1
            goto L31
        L73:
            bb1 r1 = r8.f
            r1.b()
            bb1 r1 = r8.e
            r1.b()
        L7d:
            if (r0 == 0) goto L85
            ex3 r1 = r0.a(r2)
            if (r1 != 0) goto Lad
        L85:
            bb1 r1 = r8.e
            java.lang.Object r1 = r1.d()
            ex3 r1 = (defpackage.ex3) r1
            if (r1 != 0) goto Lad
            bb1 r1 = r8.f
            java.lang.Object r1 = r1.d()
            ex3 r1 = (defpackage.ex3) r1
            if (r1 != 0) goto Lad
            if (r0 == 0) goto La0
            if0 r1 = defpackage.if0.e
            r0.h(r1)
        La0:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.jf0.h
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.jf0.i
            r0.set(r8, r1)
            return
        Lad:
            r1.run()     // Catch: java.lang.Throwable -> Lb1
            goto L7d
        Lb1:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L7d
        Lbe:
            r8 = move-exception
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jf0.close():void");
    }

    public final void e(hf0 hf0Var, int i2, int i3) {
        while (true) {
            long j2 = h.get(this);
            int i4 = (int) (2097151 & j2);
            long j3 = (2097152 + j2) & (-2097152);
            if (i4 == i2) {
                if (i3 == 0) {
                    Object objC = hf0Var.c();
                    while (true) {
                        if (objC == k) {
                            i4 = -1;
                            break;
                        }
                        if (objC == null) {
                            i4 = 0;
                            break;
                        }
                        hf0 hf0Var2 = (hf0) objC;
                        int iB = hf0Var2.b();
                        if (iB != 0) {
                            i4 = iB;
                            break;
                        }
                        objC = hf0Var2.c();
                    }
                } else {
                    i4 = i3;
                }
            }
            if (i4 >= 0) {
                jf0 jf0Var = this;
                if (h.compareAndSet(jf0Var, j2, ((long) i4) | j3)) {
                    return;
                } else {
                    this = jf0Var;
                }
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        d(this, runnable, 6);
    }

    public final boolean h(long j2) {
        int i2 = ((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21));
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = this.a;
        if (i2 < i3) {
            int iB = b();
            if (iB == 1 && i3 > 1) {
                b();
            }
            if (iB > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean n() {
        jf0 jf0Var;
        n9 n9Var;
        int iB;
        while (true) {
            long j2 = h.get(this);
            hf0 hf0Var = (hf0) this.g.b((int) (2097151 & j2));
            if (hf0Var == null) {
                hf0Var = null;
                jf0Var = this;
            } else {
                long j3 = (2097152 + j2) & (-2097152);
                Object objC = hf0Var.c();
                while (true) {
                    n9Var = k;
                    if (objC == n9Var) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    hf0 hf0Var2 = (hf0) objC;
                    iB = hf0Var2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = hf0Var2.c();
                    j2 = j2;
                }
                if (iB >= 0) {
                    jf0 jf0Var2 = this;
                    boolean zCompareAndSet = h.compareAndSet(jf0Var2, j2, ((long) iB) | j3);
                    jf0Var = jf0Var2;
                    if (zCompareAndSet) {
                        hf0Var.g(n9Var);
                    }
                    this = jf0Var;
                } else {
                    continue;
                }
            }
            if (hf0Var == null) {
                return false;
            }
            if (hf0.i.compareAndSet(hf0Var, -1, 0)) {
                LockSupport.unpark(hf0Var);
                return true;
            }
            this = jf0Var;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        m63 m63Var = this.g;
        int iA = m63Var.a();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 1; i7 < iA; i7++) {
            hf0 hf0Var = (hf0) m63Var.b(i7);
            if (hf0Var != null) {
                mg4 mg4Var = hf0Var.a;
                mg4Var.getClass();
                int i8 = mg4.b.get(mg4Var) != null ? (mg4.c.get(mg4Var) - mg4.d.get(mg4Var)) + 1 : mg4.c.get(mg4Var) - mg4.d.get(mg4Var);
                int iOrdinal = hf0Var.c.ordinal();
                if (iOrdinal == 0) {
                    i2++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i8);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iOrdinal == 1) {
                    i3++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i8);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 2) {
                    i4++;
                } else if (iOrdinal == 3) {
                    i5++;
                    if (i8 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i8);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (iOrdinal != 4) {
                        ki4.a();
                        return null;
                    }
                    i6++;
                }
            }
        }
        long j2 = i.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(ll0.w(this));
        sb4.append("[Pool Size {core = ");
        int i9 = this.a;
        sb4.append(i9);
        sb4.append(", max = ");
        sb4.append(this.b);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i2);
        sb4.append(", blocking = ");
        sb4.append(i3);
        sb4.append(", parked = ");
        sb4.append(i4);
        sb4.append(", dormant = ");
        sb4.append(i5);
        sb4.append(", terminated = ");
        sb4.append(i6);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.e.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j2));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j2) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i9 - ((int) ((j2 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
