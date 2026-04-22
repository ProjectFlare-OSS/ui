package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class lx implements j10 {
    public static final /* synthetic */ AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(lx.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater c = AtomicLongFieldUpdater.newUpdater(lx.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(lx.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(lx.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(lx.class, Object.class, "sendSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(lx.class, Object.class, "receiveSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(lx.class, Object.class, "bufferEndSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(lx.class, Object.class, "_closeCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(lx.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;
    public final int a;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public lx(int i2) {
        this.a = i2;
        if (i2 < 0) {
            xw.o(pk4.l(i2, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        w10 w10Var = nx.a;
        this.bufferEnd$volatile = i2 != 0 ? i2 != Integer.MAX_VALUE ? i2 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = d.get(this);
        w10 w10Var2 = new w10(0L, null, this, 3);
        this.sendSegment$volatile = w10Var2;
        this.receiveSegment$volatile = w10Var2;
        if (x()) {
            w10Var2 = nx.a;
            w10Var2.getClass();
        }
        this.bufferEndSegment$volatile = w10Var2;
        this._closeCause$volatile = nx.s;
    }

    public static final w10 b(lx lxVar, long j2, w10 w10Var) {
        Object objN;
        lx lxVar2;
        w10 w10Var2 = nx.a;
        mx mxVar = mx.a;
        loop0: while (true) {
            objN = yi1.n(w10Var, j2, mxVar);
            if (!dk0.C(objN)) {
                cf3 cf3VarB = dk0.B(objN);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
                    cf3 cf3Var = (cf3) atomicReferenceFieldUpdater.get(lxVar);
                    if (cf3Var.c >= cf3VarB.c) {
                        break loop0;
                    }
                    if (!cf3VarB.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(lxVar, cf3Var, cf3VarB)) {
                        if (atomicReferenceFieldUpdater.get(lxVar) != cf3Var) {
                            if (cf3VarB.f()) {
                                cf3VarB.e();
                            }
                        }
                    }
                    if (cf3Var.f()) {
                        cf3Var.e();
                    }
                }
            } else {
                break;
            }
        }
        boolean zC = dk0.C(objN);
        AtomicLongFieldUpdater atomicLongFieldUpdater = c;
        if (zC) {
            lxVar.k();
            if (w10Var.c * ((long) nx.b) < atomicLongFieldUpdater.get(lxVar)) {
                w10Var.a();
                return null;
            }
        } else {
            w10 w10Var3 = (w10) dk0.B(objN);
            long j3 = w10Var3.c;
            if (j3 <= j2) {
                return w10Var3;
            }
            long j4 = ((long) nx.b) * j3;
            while (true) {
                long j5 = b.get(lxVar);
                long j6 = 1152921504606846975L & j5;
                if (j6 >= j4) {
                    lxVar2 = lxVar;
                    break;
                }
                lxVar2 = lxVar;
                if (b.compareAndSet(lxVar2, j5, (((long) ((int) (j5 >> 60))) << 60) + j6)) {
                    break;
                }
                lxVar = lxVar2;
            }
            if (j3 * ((long) nx.b) < atomicLongFieldUpdater.get(lxVar2)) {
                w10Var3.a();
            }
        }
        return null;
    }

    public static final void d(lx lxVar, Object obj, rz rzVar) {
        rzVar.resumeWith(new i73(lxVar.r()));
    }

    public static final int e(lx lxVar, w10 w10Var, int i2, Object obj, long j2, Object obj2, boolean z) {
        w10Var.n(i2, obj);
        if (z) {
            return lxVar.E(w10Var, i2, obj, j2, obj2, z);
        }
        Object objL = w10Var.l(i2);
        if (objL == null) {
            if (lxVar.g(j2)) {
                if (w10Var.k(i2, null, nx.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (w10Var.k(i2, null, obj2)) {
                    return 2;
                }
            }
        } else if (objL instanceof kc4) {
            w10Var.n(i2, null);
            if (lxVar.B(objL, obj)) {
                w10Var.o(i2, nx.i);
                return 0;
            }
            n9 n9Var = nx.k;
            if (w10Var.f.getAndSet((i2 * 2) + 1, n9Var) == n9Var) {
                return 5;
            }
            w10Var.m(i2, true);
            return 5;
        }
        return lxVar.E(w10Var, i2, obj, j2, obj2, z);
    }

    public static void t(lx lxVar) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = e;
        if ((atomicLongFieldUpdater.addAndGet(lxVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(lxVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public final void A(kc4 kc4Var, boolean z) {
        if (kc4Var instanceof pz) {
            ((ee0) kc4Var).resumeWith(new i73(z ? q() : r()));
            return;
        }
        if (!(kc4Var instanceof ix)) {
            if (kc4Var instanceof hf3) {
                ((hf3) kc4Var).g(this, nx.l);
                return;
            } else {
                zz0.r(kc4Var, "Unexpected waiter: ");
                return;
            }
        }
        ix ixVar = (ix) kc4Var;
        rz rzVar = ixVar.b;
        rzVar.getClass();
        ixVar.b = null;
        ixVar.a = nx.l;
        Throwable thP = ixVar.c.p();
        if (thP == null) {
            rzVar.resumeWith(Boolean.FALSE);
        } else {
            rzVar.resumeWith(new i73(thP));
        }
    }

    public final boolean B(Object obj, Object obj2) throws jp0 {
        if (obj instanceof hf3) {
            return ((hf3) obj).g(this, obj2) == 0;
        }
        if (!(obj instanceof ix)) {
            if (!(obj instanceof pz)) {
                zz0.r(obj, "Unexpected receiver type: ");
                return false;
            }
            pz pzVar = (pz) obj;
            w10 w10Var = nx.a;
            n9 n9VarG = pzVar.g(obj2, null);
            if (n9VarG == null) {
                return false;
            }
            pzVar.m(n9VarG);
            return true;
        }
        ix ixVar = (ix) obj;
        rz rzVar = ixVar.b;
        rzVar.getClass();
        ixVar.b = null;
        ixVar.a = obj2;
        Boolean bool = Boolean.TRUE;
        ixVar.c.getClass();
        w10 w10Var2 = nx.a;
        n9 n9VarG2 = rzVar.g(bool, null);
        if (n9VarG2 == null) {
            return false;
        }
        rzVar.m(n9VarG2);
        return true;
    }

    public final boolean C(Object obj, w10 w10Var, int i2) {
        t34 t34Var;
        boolean z = obj instanceof pz;
        y44 y44Var = y44.a;
        if (z) {
            pz pzVar = (pz) obj;
            w10 w10Var2 = nx.a;
            n9 n9VarG = pzVar.g(y44Var, null);
            if (n9VarG == null) {
                return false;
            }
            pzVar.m(n9VarG);
            return true;
        }
        if (!(obj instanceof hf3)) {
            zz0.r(obj, "Unexpected waiter: ");
            return false;
        }
        int iG = ((hf3) obj).g(this, y44Var);
        t34 t34Var2 = t34.a;
        t34 t34Var3 = t34.b;
        if (iG == 0) {
            t34Var = t34Var2;
        } else if (iG == 1) {
            t34Var = t34Var3;
        } else if (iG == 2) {
            t34Var = t34.c;
        } else {
            if (iG != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + iG).toString());
            }
            t34Var = t34.d;
        }
        if (t34Var == t34Var3) {
            w10Var.n(i2, null);
        }
        return t34Var == t34Var2;
    }

    public final Object D(w10 w10Var, int i2, long j2, Object obj) {
        AtomicReferenceArray atomicReferenceArray = w10Var.f;
        Object objL = w10Var.l(i2);
        AtomicLongFieldUpdater atomicLongFieldUpdater = b;
        if (objL == null) {
            if (j2 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return nx.n;
                }
                if (w10Var.k(i2, objL, obj)) {
                    n();
                    return nx.m;
                }
            }
        } else if (objL == nx.d && w10Var.k(i2, objL, nx.i)) {
            n();
            Object obj2 = atomicReferenceArray.get(i2 * 2);
            w10Var.n(i2, null);
            return obj2;
        }
        while (true) {
            Object objL2 = w10Var.l(i2);
            if (objL2 == null || objL2 == nx.e) {
                if (j2 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (w10Var.k(i2, objL2, nx.h)) {
                        n();
                        return nx.o;
                    }
                } else {
                    if (obj == null) {
                        return nx.n;
                    }
                    if (w10Var.k(i2, objL2, obj)) {
                        n();
                        return nx.m;
                    }
                }
            } else if (objL2 != nx.d) {
                n9 n9Var = nx.j;
                if (objL2 == n9Var) {
                    return nx.o;
                }
                if (objL2 == nx.h) {
                    return nx.o;
                }
                if (objL2 == nx.l) {
                    n();
                    return nx.o;
                }
                if (objL2 != nx.g && w10Var.k(i2, objL2, nx.f)) {
                    boolean z = objL2 instanceof lc4;
                    if (z) {
                        objL2 = ((lc4) objL2).a;
                    }
                    if (C(objL2, w10Var, i2)) {
                        w10Var.o(i2, nx.i);
                        n();
                        Object obj3 = atomicReferenceArray.get(i2 * 2);
                        w10Var.n(i2, null);
                        return obj3;
                    }
                    w10Var.o(i2, n9Var);
                    w10Var.i();
                    if (z) {
                        n();
                    }
                    return nx.o;
                }
            } else if (w10Var.k(i2, objL2, nx.i)) {
                n();
                Object obj4 = atomicReferenceArray.get(i2 * 2);
                w10Var.n(i2, null);
                return obj4;
            }
        }
    }

    public final int E(w10 w10Var, int i2, Object obj, long j2, Object obj2, boolean z) {
        while (true) {
            Object objL = w10Var.l(i2);
            if (objL == null) {
                if (!g(j2) || z) {
                    if (z) {
                        if (w10Var.k(i2, null, nx.j)) {
                            w10Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (w10Var.k(i2, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (w10Var.k(i2, null, nx.d)) {
                    break;
                }
            } else {
                if (objL != nx.e) {
                    n9 n9Var = nx.k;
                    if (objL == n9Var) {
                        w10Var.n(i2, null);
                        return 5;
                    }
                    if (objL == nx.h) {
                        w10Var.n(i2, null);
                        return 5;
                    }
                    if (objL == nx.l) {
                        w10Var.n(i2, null);
                        k();
                        return 4;
                    }
                    w10Var.n(i2, null);
                    if (objL instanceof lc4) {
                        objL = ((lc4) objL).a;
                    }
                    if (B(objL, obj)) {
                        w10Var.o(i2, nx.i);
                        return 0;
                    }
                    if (w10Var.f.getAndSet((i2 * 2) + 1, n9Var) != n9Var) {
                        w10Var.m(i2, true);
                    }
                    return 5;
                }
                if (w10Var.k(i2, objL, nx.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void F(long j2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        lx lxVar = this;
        if (lxVar.x()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = d;
            if (atomicLongFieldUpdater.get(lxVar) > j2) {
                break;
            } else {
                lxVar = this;
            }
        }
        int i2 = nx.c;
        int i3 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = e;
            if (i3 < i2) {
                long j3 = atomicLongFieldUpdater.get(lxVar);
                if (j3 == (4611686018427387903L & atomicLongFieldUpdater2.get(lxVar)) && j3 == atomicLongFieldUpdater.get(lxVar)) {
                    return;
                } else {
                    i3++;
                }
            } else {
                while (true) {
                    long j4 = atomicLongFieldUpdater2.get(lxVar);
                    if (atomicLongFieldUpdater2.compareAndSet(lxVar, j4, (j4 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        lxVar = this;
                    }
                }
                while (true) {
                    long j5 = atomicLongFieldUpdater.get(lxVar);
                    long j6 = atomicLongFieldUpdater2.get(lxVar);
                    long j7 = j6 & 4611686018427387903L;
                    boolean z = (j6 & 4611686018427387904L) != 0;
                    if (j5 == j7 && j5 == atomicLongFieldUpdater.get(lxVar)) {
                        break;
                    }
                    if (z) {
                        lxVar = this;
                    } else {
                        lxVar = this;
                        atomicLongFieldUpdater2.compareAndSet(lxVar, j6, 4611686018427387904L + j7);
                    }
                }
                while (true) {
                    long j8 = atomicLongFieldUpdater2.get(lxVar);
                    if (atomicLongFieldUpdater2.compareAndSet(lxVar, j8, j8 & 4611686018427387903L)) {
                        return;
                    } else {
                        lxVar = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0144 A[RETURN] */
    @Override // defpackage.fg3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(defpackage.ee0 r24, java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lx.a(ee0, java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.j10
    public final void c(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        h(cancellationException, true);
    }

    @Override // defpackage.j10
    public final l92 f() {
        z34.g(3, jx.a);
        z34.g(3, kx.a);
        return new l92(this, (hx) null);
    }

    public final boolean g(long j2) {
        return j2 < d.get(this) || j2 < c.get(this) + ((long) this.a);
    }

    public final boolean h(Throwable th, boolean z) {
        lx lxVar;
        boolean z2;
        long j2;
        long j3;
        Object obj;
        long j4;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b;
        if (z) {
            while (true) {
                long j5 = atomicLongFieldUpdater.get(this);
                if (((int) (j5 >> 60)) != 0) {
                    break;
                }
                w10 w10Var = nx.a;
                lxVar = this;
                if (atomicLongFieldUpdater.compareAndSet(lxVar, j5, (j5 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                this = lxVar;
            }
        } else {
            lxVar = this;
        }
        n9 n9Var = nx.s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
            if (atomicReferenceFieldUpdater.compareAndSet(lxVar, n9Var, th)) {
                z2 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(lxVar) != n9Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                j4 = atomicLongFieldUpdater.get(lxVar);
            } while (!atomicLongFieldUpdater.compareAndSet(lxVar, j4, 3458764513820540928L + (j4 & 1152921504606846975L)));
        } else {
            do {
                j2 = atomicLongFieldUpdater.get(lxVar);
                int i2 = (int) (j2 >> 60);
                if (i2 == 0) {
                    j3 = (j2 & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i2 != 1) {
                        break;
                    }
                    j3 = (j2 & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(lxVar, j2, j3));
        }
        lxVar.k();
        if (z2) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = j;
                obj = atomicReferenceFieldUpdater2.get(lxVar);
                n9 n9Var2 = obj == null ? nx.q : nx.r;
                while (!atomicReferenceFieldUpdater2.compareAndSet(lxVar, obj, n9Var2)) {
                    if (atomicReferenceFieldUpdater2.get(lxVar) != obj) {
                        break;
                    }
                }
            }
            if (obj != null) {
                z34.g(1, obj);
                ((q81) obj).invoke(lxVar.p());
                return z2;
            }
        }
        return z2;
    }

    @Override // defpackage.j10
    public final Object i(ge0 ge0Var) {
        w10 w10Var;
        Throwable th;
        w10 w10Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        w10 w10Var3 = (w10) atomicReferenceFieldUpdater.get(this);
        while (!this.v()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = nx.b;
            long j3 = andIncrement / j2;
            int i2 = (int) (andIncrement % j2);
            if (w10Var3.c != j3) {
                w10 w10VarO = this.o(j3, w10Var3);
                if (w10VarO == null) {
                    continue;
                } else {
                    w10Var = w10VarO;
                }
            } else {
                w10Var = w10Var3;
            }
            lx lxVar = this;
            Object objD = lxVar.D(w10Var, i2, andIncrement, null);
            n9 n9Var = nx.m;
            if (objD == n9Var) {
                xw.p("unexpected");
                return null;
            }
            n9 n9Var2 = nx.o;
            if (objD == n9Var2) {
                if (andIncrement < lxVar.s()) {
                    w10Var.a();
                }
                this = lxVar;
                w10Var3 = w10Var;
            } else {
                if (objD != nx.n) {
                    w10Var.a();
                    return objD;
                }
                rz rzVarR = jw.r(y25.t(ge0Var));
                try {
                    Object objD2 = lxVar.D(w10Var, i2, andIncrement, rzVarR);
                    if (objD2 == n9Var) {
                        rzVarR.a(w10Var, i2);
                    } else {
                        if (objD2 == n9Var2) {
                            if (andIncrement < lxVar.s()) {
                                w10Var.a();
                            }
                            w10 w10Var4 = (w10) atomicReferenceFieldUpdater.get(lxVar);
                            while (true) {
                                if (lxVar.v()) {
                                    rzVarR.resumeWith(new i73(lxVar.q()));
                                    break;
                                }
                                rz rzVar = rzVarR;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(lxVar);
                                    long j4 = nx.b;
                                    long j5 = andIncrement2 / j4;
                                    int i3 = (int) (andIncrement2 % j4);
                                    if (w10Var4.c != j5) {
                                        try {
                                            w10 w10VarO2 = lxVar.o(j5, w10Var4);
                                            if (w10VarO2 == null) {
                                                rzVarR = rzVar;
                                            } else {
                                                w10Var2 = w10VarO2;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            rzVarR = rzVar;
                                            rzVarR.A();
                                            throw th;
                                        }
                                    } else {
                                        w10Var2 = w10Var4;
                                    }
                                    lx lxVar2 = lxVar;
                                    objD2 = lxVar2.D(w10Var2, i3, andIncrement2, rzVar);
                                    lxVar = lxVar2;
                                    w10 w10Var5 = w10Var2;
                                    rzVarR = rzVar;
                                    if (objD2 == nx.m) {
                                        rzVarR.a(w10Var5, i3);
                                        break;
                                    }
                                    if (objD2 == nx.o) {
                                        if (andIncrement2 < lxVar.s()) {
                                            w10Var5.a();
                                        }
                                        w10Var4 = w10Var5;
                                    } else {
                                        if (objD2 == nx.n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        w10Var5.a();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    rzVarR = rzVar;
                                    th = th;
                                    rzVarR.A();
                                    throw th;
                                }
                            }
                        } else {
                            w10Var.a();
                        }
                        rzVarR.k(objD2, null);
                    }
                    return rzVarR.s();
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        Throwable thQ = this.q();
        int i4 = hq3.a;
        throw thQ;
    }

    @Override // defpackage.j10
    public final ix iterator() {
        return new ix(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x008d, code lost:
    
        r1 = (defpackage.w10) ((defpackage.la0) defpackage.la0.b.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.w10 j(long r13) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lx.j(long):w10");
    }

    public final void k() {
        u(b.get(this), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bc A[SYNTHETIC] */
    @Override // defpackage.fg3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object l(java.lang.Object r16) {
        /*
            r15 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = defpackage.lx.b
            long r1 = r8.get(r15)
            r9 = 0
            boolean r3 = r15.u(r1, r9)
            r10 = 1
            r11 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            if (r3 == 0) goto L15
            r1 = r9
            goto L1b
        L15:
            long r1 = r1 & r11
            boolean r1 = r15.g(r1)
            r1 = r1 ^ r10
        L1b:
            u10 r13 = defpackage.v10.b
            if (r1 == 0) goto L20
            return r13
        L20:
            n9 r6 = defpackage.nx.j
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = defpackage.lx.f
            java.lang.Object r1 = r1.get(r15)
            w10 r1 = (defpackage.w10) r1
        L2a:
            long r2 = r8.getAndIncrement(r15)
            long r4 = r2 & r11
            boolean r7 = r15.u(r2, r9)
            int r14 = defpackage.nx.b
            long r2 = (long) r14
            long r11 = r4 / r2
            long r2 = r4 % r2
            int r2 = (int) r2
            long r9 = r1.c
            int r3 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r3 == 0) goto L5d
            w10 r3 = b(r15, r11, r1)
            if (r3 != 0) goto L5c
            if (r7 == 0) goto L54
            java.lang.Throwable r0 = r15.r()
            t10 r1 = new t10
            r1.<init>(r0)
            return r1
        L54:
            r9 = 0
            r10 = 1
        L56:
            r11 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            goto L2a
        L5c:
            r1 = r3
        L5d:
            r0 = r15
            r3 = r16
            int r9 = e(r0, r1, r2, r3, r4, r6, r7)
            y44 r3 = defpackage.y44.a
            if (r9 == 0) goto Lbc
            r10 = 1
            if (r9 == r10) goto Lbb
            r3 = 2
            r11 = 0
            if (r9 == r3) goto L9b
            r2 = 3
            if (r9 == r2) goto L95
            r2 = 4
            if (r9 == r2) goto L7e
            r2 = 5
            if (r9 == r2) goto L79
            goto L7c
        L79:
            r1.a()
        L7c:
            r9 = 0
            goto L56
        L7e:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = defpackage.lx.c
            long r2 = r2.get(r15)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 >= 0) goto L8b
            r1.a()
        L8b:
            java.lang.Throwable r0 = r15.r()
            t10 r1 = new t10
            r1.<init>(r0)
            return r1
        L95:
            java.lang.String r0 = "unexpected"
            defpackage.xw.p(r0)
            return r11
        L9b:
            if (r7 == 0) goto Laa
            r1.i()
            java.lang.Throwable r0 = r15.r()
            t10 r1 = new t10
            r1.<init>(r0)
            return r1
        Laa:
            boolean r0 = r6 instanceof defpackage.kc4
            if (r0 == 0) goto Lb1
            r11 = r6
            kc4 r11 = (defpackage.kc4) r11
        Lb1:
            if (r11 == 0) goto Lb7
            int r2 = r2 + r14
            r11.a(r1, r2)
        Lb7:
            r1.i()
            return r13
        Lbb:
            return r3
        Lbc:
            r1.a()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lx.l(java.lang.Object):java.lang.Object");
    }

    public final void m(long j2) {
        w10 w10Var = (w10) g.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c;
            long j3 = atomicLongFieldUpdater.get(this);
            if (j2 < Math.max(((long) this.a) + j3, d.get(this))) {
                return;
            }
            lx lxVar = this;
            if (atomicLongFieldUpdater.compareAndSet(lxVar, j3, 1 + j3)) {
                long j4 = nx.b;
                long j5 = j3 / j4;
                int i2 = (int) (j3 % j4);
                if (w10Var.c != j5) {
                    w10 w10VarO = lxVar.o(j5, w10Var);
                    if (w10VarO != null) {
                        w10Var = w10VarO;
                    }
                }
                w10 w10Var2 = w10Var;
                if (lxVar.D(w10Var2, i2, j3, null) != nx.o || j3 < lxVar.s()) {
                    w10Var2.a();
                }
                this = lxVar;
                w10Var = w10Var2;
            }
            this = lxVar;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x017b, code lost:
    
        t(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x017e, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n() {
        /*
            Method dump skipped, instruction units count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lx.n():void");
    }

    public final w10 o(long j2, w10 w10Var) {
        Object objN;
        lx lxVar;
        w10 w10Var2 = nx.a;
        mx mxVar = mx.a;
        loop0: while (true) {
            objN = yi1.n(w10Var, j2, mxVar);
            if (!dk0.C(objN)) {
                cf3 cf3VarB = dk0.B(objN);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
                    cf3 cf3Var = (cf3) atomicReferenceFieldUpdater.get(this);
                    if (cf3Var.c >= cf3VarB.c) {
                        break loop0;
                    }
                    if (!cf3VarB.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, cf3Var, cf3VarB)) {
                        if (atomicReferenceFieldUpdater.get(this) != cf3Var) {
                            if (cf3VarB.f()) {
                                cf3VarB.e();
                            }
                        }
                    }
                    if (cf3Var.f()) {
                        cf3Var.e();
                    }
                }
            } else {
                break;
            }
        }
        if (dk0.C(objN)) {
            k();
            if (w10Var.c * ((long) nx.b) < s()) {
                w10Var.a();
                return null;
            }
        } else {
            w10 w10Var3 = (w10) dk0.B(objN);
            long j3 = w10Var3.c;
            if (!x() && j2 <= d.get(this) / ((long) nx.b)) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = h;
                    cf3 cf3Var2 = (cf3) atomicReferenceFieldUpdater2.get(this);
                    if (cf3Var2.c >= j3 || !w10Var3.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, cf3Var2, w10Var3)) {
                        if (atomicReferenceFieldUpdater2.get(this) != cf3Var2) {
                            if (w10Var3.f()) {
                                w10Var3.e();
                            }
                        }
                    }
                    if (cf3Var2.f()) {
                        cf3Var2.e();
                    }
                }
            }
            if (j3 <= j2) {
                return w10Var3;
            }
            long j4 = j3 * ((long) nx.b);
            while (true) {
                long j5 = c.get(this);
                if (j5 >= j4) {
                    lxVar = this;
                    break;
                }
                lxVar = this;
                if (c.compareAndSet(lxVar, j5, j4)) {
                    break;
                }
                this = lxVar;
            }
            if (j3 * ((long) nx.b) < lxVar.s()) {
                w10Var3.a();
            }
        }
        return null;
    }

    public final Throwable p() {
        return (Throwable) i.get(this);
    }

    public final Throwable q() {
        Throwable thP = p();
        return thP == null ? new o40("Channel was closed") : thP;
    }

    public final Throwable r() {
        Throwable thP = p();
        return thP == null ? new p40("Channel was closed") : thP;
    }

    public final long s() {
        return b.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a7, code lost:
    
        r3 = (defpackage.w10) r3.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01ae, code lost:
    
        if (r3 != null) goto L87;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lx.toString():java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a2, code lost:
    
        r0 = (defpackage.w10) ((defpackage.la0) defpackage.la0.b.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean u(long r14, boolean r16) {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lx.u(long, boolean):boolean");
    }

    public final boolean v() {
        return u(b.get(this), true);
    }

    public boolean w() {
        return false;
    }

    public final boolean x() {
        long j2 = d.get(this);
        return j2 == 0 || j2 == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void y(long r5, defpackage.w10 r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.c
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            la0 r0 = r7.c()
            w10 r0 = (defpackage.w10) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.d()
            if (r5 == 0) goto L22
            la0 r5 = r7.c()
            w10 r5 = (defpackage.w10) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = defpackage.lx.h
            java.lang.Object r6 = r5.get(r4)
            cf3 r6 = (defpackage.cf3) r6
            long r0 = r6.c
            long r2 = r7.c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r7.j()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = r5.compareAndSet(r4, r6, r7)
            if (r0 == 0) goto L4a
            boolean r4 = r6.f()
            if (r4 == 0) goto L49
            r6.e()
        L49:
            return
        L4a:
            java.lang.Object r0 = r5.get(r4)
            if (r0 == r6) goto L3a
            boolean r5 = r7.f()
            if (r5 == 0) goto L22
            r7.e()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lx.y(long, w10):void");
    }

    public final Object z(ee0 ee0Var, Object obj) {
        rz rzVar = new rz(1, y25.t(ee0Var));
        rzVar.t();
        rzVar.resumeWith(new i73(r()));
        Object objS = rzVar.s();
        return objS == lf0.a ? objS : y44.a;
    }
}
