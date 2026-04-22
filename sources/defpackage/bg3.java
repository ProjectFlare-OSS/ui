package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class bg3 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(bg3.class, Object.class, "head$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(bg3.class, "deqIdx$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(bg3.class, Object.class, "tail$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(bg3.class, "enqIdx$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(bg3.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final int a;
    public final qz b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public bg3(int i, int i2) {
        this.a = i;
        if (i <= 0) {
            xw.o(pk4.k(i, "Semaphore should have at least 1 permit, but had "));
            throw null;
        }
        if (i2 < 0 || i2 > i) {
            xw.o(pk4.k(i, "The number of acquired permits should be in 0.."));
            throw null;
        }
        eg3 eg3Var = new eg3(0L, null, 2);
        this.head$volatile = eg3Var;
        this.tail$volatile = eg3Var;
        this._availablePermits$volatile = i - i2;
        this.b = new qz(2, this);
    }

    public final boolean a(kc4 kc4Var) {
        Object objN;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        eg3 eg3Var = (eg3) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f.getAndIncrement(this);
        zf3 zf3Var = zf3.a;
        long j = andIncrement / ((long) dg3.f);
        loop0: while (true) {
            objN = yi1.n(eg3Var, j, zf3Var);
            if (!dk0.C(objN)) {
                cf3 cf3VarB = dk0.B(objN);
                while (true) {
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
        eg3 eg3Var2 = (eg3) dk0.B(objN);
        AtomicReferenceArray atomicReferenceArray = eg3Var2.e;
        int i = (int) (andIncrement % ((long) dg3.f));
        while (!atomicReferenceArray.compareAndSet(i, null, kc4Var)) {
            if (atomicReferenceArray.get(i) != null) {
                n9 n9Var = dg3.b;
                n9 n9Var2 = dg3.c;
                while (!atomicReferenceArray.compareAndSet(i, n9Var, n9Var2)) {
                    if (atomicReferenceArray.get(i) != n9Var) {
                        return false;
                    }
                }
                ((pz) kc4Var).k(y44.a, this.b);
                return true;
            }
        }
        kc4Var.a(eg3Var2, i);
        return true;
    }

    public final void d() {
        int i;
        Object objN;
        boolean z;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i2 = this.a;
            if (andIncrement >= i2) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= i2) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i2));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i2).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            eg3 eg3Var = (eg3) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = d.getAndIncrement(this);
            long j = andIncrement2 / ((long) dg3.f);
            ag3 ag3Var = ag3.a;
            while (true) {
                objN = yi1.n(eg3Var, j, ag3Var);
                if (dk0.C(objN)) {
                    break;
                }
                cf3 cf3VarB = dk0.B(objN);
                while (true) {
                    cf3 cf3Var = (cf3) atomicReferenceFieldUpdater.get(this);
                    if (cf3Var.c >= cf3VarB.c) {
                        break;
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
            }
            eg3 eg3Var2 = (eg3) dk0.B(objN);
            AtomicReferenceArray atomicReferenceArray = eg3Var2.e;
            eg3Var2.a();
            z = false;
            if (eg3Var2.c <= j) {
                int i3 = (int) (andIncrement2 % ((long) dg3.f));
                Object andSet = atomicReferenceArray.getAndSet(i3, dg3.b);
                if (andSet == null) {
                    int i4 = dg3.a;
                    for (int i5 = 0; i5 < i4; i5++) {
                        if (atomicReferenceArray.get(i3) == dg3.c) {
                            z = true;
                            break;
                        }
                    }
                    n9 n9Var = dg3.b;
                    n9 n9Var2 = dg3.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i3, n9Var, n9Var2)) {
                            if (atomicReferenceArray.get(i3) != n9Var) {
                                break;
                            }
                        } else {
                            z = true;
                            break;
                        }
                    }
                    z = !z;
                } else if (andSet != dg3.e) {
                    boolean z2 = andSet instanceof pz;
                    y44 y44Var = y44.a;
                    if (!z2) {
                        if (andSet instanceof hf3) {
                            if (((hf3) andSet).g(this, y44Var) == 0) {
                                z = true;
                                break;
                                break;
                            }
                        } else {
                            zz0.r(andSet, "unexpected: ");
                            return;
                        }
                    } else {
                        pz pzVar = (pz) andSet;
                        n9 n9VarG = pzVar.g(y44Var, this.b);
                        if (n9VarG != null) {
                            pzVar.m(n9VarG);
                            z = true;
                            break;
                            break;
                        }
                    }
                }
            }
        } while (!z);
    }
}
