package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class px0 extends kx0 implements dn0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(px0.class, Object.class, "_queue$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(px0.class, Object.class, "_delayed$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater i = AtomicIntegerFieldUpdater.newUpdater(px0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    @Override // defpackage.dn0
    public final void E(long j, rz rzVar) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            lx0 lx0Var = new lx0(this, j2 + jNanoTime, rzVar);
            j0(jNanoTime, lx0Var);
            rzVar.w(new hz(2, lx0Var));
        }
    }

    @Override // defpackage.bf0
    public final void U(ye0 ye0Var, Runnable runnable) {
        d0(runnable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r7 = null;
     */
    @Override // defpackage.kx0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long b0() {
        /*
            r10 = this;
            n9 r0 = defpackage.k85.c
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = defpackage.px0.g
            boolean r2 = r10.c0()
            r3 = 0
            if (r2 == 0) goto Le
            goto Lb4
        Le:
            r10.e0()
        L11:
            java.lang.Object r2 = r1.get(r10)
            r5 = 0
            if (r2 != 0) goto L1a
        L18:
            r7 = r5
            goto L4a
        L1a:
            boolean r6 = r2 instanceof defpackage.xz1
            if (r6 == 0) goto L3e
            r6 = r2
            xz1 r6 = (defpackage.xz1) r6
            java.lang.Object r7 = r6.d()
            n9 r8 = defpackage.xz1.g
            if (r7 == r8) goto L2c
            java.lang.Runnable r7 = (java.lang.Runnable) r7
            goto L4a
        L2c:
            xz1 r6 = r6.c()
        L30:
            boolean r5 = r1.compareAndSet(r10, r2, r6)
            if (r5 == 0) goto L37
            goto L11
        L37:
            java.lang.Object r5 = r1.get(r10)
            if (r5 == r2) goto L30
            goto L11
        L3e:
            if (r2 != r0) goto L41
            goto L18
        L41:
            boolean r6 = r1.compareAndSet(r10, r2, r5)
            if (r6 == 0) goto Lb9
            r7 = r2
            java.lang.Runnable r7 = (java.lang.Runnable) r7
        L4a:
            if (r7 == 0) goto L50
            r7.run()
            return r3
        L50:
            ql r2 = r10.e
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r2 != 0) goto L5b
        L59:
            r8 = r6
            goto L63
        L5b:
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L62
            goto L59
        L62:
            r8 = r3
        L63:
            int r2 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            goto Lb4
        L68:
            java.lang.Object r1 = r1.get(r10)
            if (r1 == 0) goto L90
            boolean r2 = r1 instanceof defpackage.xz1
            if (r2 == 0) goto L8d
            xz1 r1 = (defpackage.xz1) r1
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.xz1.f
            long r0 = r0.get(r1)
            r8 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r8 = r8 & r0
            int r2 = (int) r8
            r8 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r0 = r0 & r8
            r8 = 30
            long r0 = r0 >> r8
            int r0 = (int) r0
            if (r2 != r0) goto L8c
            goto L90
        L8c:
            return r3
        L8d:
            if (r1 != r0) goto Lb4
            goto Lb8
        L90:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.px0.h
            java.lang.Object r10 = r0.get(r10)
            ox0 r10 = (defpackage.ox0) r10
            if (r10 == 0) goto Lb8
            monitor-enter(r10)
            nx0[] r0 = r10.a     // Catch: java.lang.Throwable -> La3
            if (r0 == 0) goto La5
            r1 = 0
            r5 = r0[r1]     // Catch: java.lang.Throwable -> La3
            goto La5
        La3:
            r0 = move-exception
            goto Lb6
        La5:
            monitor-exit(r10)
            if (r5 != 0) goto La9
            goto Lb8
        La9:
            long r0 = r5.a
            long r5 = java.lang.System.nanoTime()
            long r0 = r0 - r5
            int r10 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r10 >= 0) goto Lb5
        Lb4:
            return r3
        Lb5:
            return r0
        Lb6:
            monitor-exit(r10)
            throw r0
        Lb8:
            return r6
        Lb9:
            java.lang.Object r6 = r1.get(r10)
            if (r6 == r2) goto L41
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.px0.b0():long");
    }

    public void d0(Runnable runnable) {
        e0();
        if (!f0(runnable)) {
            sl0.j.d0(runnable);
            return;
        }
        Thread threadG0 = g0();
        if (Thread.currentThread() != threadG0) {
            LockSupport.unpark(threadG0);
        }
    }

    public final void e0() {
        nx0 nx0VarB;
        ox0 ox0Var = (ox0) h.get(this);
        if (ox0Var == null || mz3.b.get(ox0Var) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (ox0Var) {
                try {
                    nx0[] nx0VarArr = ox0Var.a;
                    nx0 nx0Var = nx0VarArr != null ? nx0VarArr[0] : null;
                    if (nx0Var != null) {
                        nx0VarB = ((jNanoTime - nx0Var.a) > 0L ? 1 : ((jNanoTime - nx0Var.a) == 0L ? 0 : -1)) >= 0 ? f0(nx0Var) : false ? ox0Var.b(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (nx0VarB != null);
    }

    public final boolean f0(Runnable runnable) {
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (i.get(this) != 1) {
                if (obj != null) {
                    if (!(obj instanceof xz1)) {
                        if (obj != k85.c) {
                            xz1 xz1Var = new xz1(8, true);
                            xz1Var.a((Runnable) obj);
                            xz1Var.a(runnable);
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, xz1Var)) {
                                if (atomicReferenceFieldUpdater.get(this) != obj) {
                                    break;
                                }
                            }
                            break loop0;
                        }
                        return false;
                    }
                    xz1 xz1Var2 = (xz1) obj;
                    int iA = xz1Var2.a(runnable);
                    if (iA == 0) {
                        break;
                    }
                    if (iA == 1) {
                        xz1 xz1VarC = xz1Var2.c();
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, xz1VarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                        }
                    } else if (iA == 2) {
                        return false;
                    }
                } else {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                        if (atomicReferenceFieldUpdater.get(this) != null) {
                            break;
                        }
                    }
                    break loop0;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public abstract Thread g0();

    /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h0() {
        /*
            r7 = this;
            ql r0 = r7.e
            r1 = 1
            if (r0 == 0) goto La
            boolean r0 = r0.isEmpty()
            goto Lb
        La:
            r0 = r1
        Lb:
            r2 = 0
            if (r0 != 0) goto Lf
            goto L54
        Lf:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.px0.h
            java.lang.Object r0 = r0.get(r7)
            ox0 r0 = (defpackage.ox0) r0
            if (r0 == 0) goto L27
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = defpackage.mz3.b
            int r0 = r3.get(r0)
            if (r0 != 0) goto L23
            r0 = r1
            goto L24
        L23:
            r0 = r2
        L24:
            if (r0 != 0) goto L27
            goto L54
        L27:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.px0.g
            java.lang.Object r7 = r0.get(r7)
            if (r7 != 0) goto L30
            goto L53
        L30:
            boolean r0 = r7 instanceof defpackage.xz1
            if (r0 == 0) goto L4f
            xz1 r7 = (defpackage.xz1) r7
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.xz1.f
            long r3 = r0.get(r7)
            r5 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r5 = r5 & r3
            int r7 = (int) r5
            r5 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r3 = r3 & r5
            r0 = 30
            long r3 = r3 >> r0
            int r0 = (int) r3
            if (r7 != r0) goto L4e
            return r1
        L4e:
            return r2
        L4f:
            n9 r0 = defpackage.k85.c
            if (r7 != r0) goto L54
        L53:
            return r1
        L54:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.px0.h0():boolean");
    }

    public void i0(long j, nx0 nx0Var) {
        sl0.j.j0(j, nx0Var);
    }

    public final void j0(long j, nx0 nx0Var) {
        int iB;
        Thread threadG0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        if (i.get(this) == 1) {
            iB = 1;
        } else {
            ox0 ox0Var = (ox0) atomicReferenceFieldUpdater.get(this);
            if (ox0Var == null) {
                ox0 ox0Var2 = new ox0();
                ox0Var2.c = j;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, ox0Var2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                obj.getClass();
                ox0Var = (ox0) obj;
            }
            iB = nx0Var.b(j, ox0Var, this);
        }
        if (iB != 0) {
            if (iB == 1) {
                i0(j, nx0Var);
                return;
            } else {
                if (iB == 2) {
                    return;
                }
                xw.p("unexpected result");
                return;
            }
        }
        ox0 ox0Var3 = (ox0) atomicReferenceFieldUpdater.get(this);
        if (ox0Var3 != null) {
            synchronized (ox0Var3) {
                nx0[] nx0VarArr = ox0Var3.a;
                nx0Var = nx0VarArr != null ? nx0VarArr[0] : null;
            }
        }
        if (nx0Var != nx0Var || Thread.currentThread() == (threadG0 = g0())) {
            return;
        }
        LockSupport.unpark(threadG0);
    }

    @Override // defpackage.kx0
    public void shutdown() {
        nx0 nx0VarB;
        jz3.a.set(null);
        i.set(this, 1);
        n9 n9Var = k85.c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null) {
                if (!(obj instanceof xz1)) {
                    if (obj != n9Var) {
                        xz1 xz1Var = new xz1(8, true);
                        xz1Var.a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, xz1Var)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((xz1) obj).b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, n9Var)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        while (b0() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            ox0 ox0Var = (ox0) h.get(this);
            if (ox0Var == null) {
                return;
            }
            synchronized (ox0Var) {
                nx0VarB = mz3.b.get(ox0Var) > 0 ? ox0Var.b(0) : null;
            }
            if (nx0VarB == null) {
                return;
            } else {
                i0(jNanoTime, nx0VarB);
            }
        }
    }

    @Override // defpackage.dn0
    public vp0 u(long j, Runnable runnable, ye0 ye0Var) {
        return tl0.a.u(j, runnable, ye0Var);
    }
}
