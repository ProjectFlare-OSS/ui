package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x0 extends ow {
    public final AtomicReferenceFieldUpdater m;
    public final AtomicReferenceFieldUpdater n;
    public final AtomicReferenceFieldUpdater o;
    public final AtomicReferenceFieldUpdater p;
    public final AtomicReferenceFieldUpdater q;

    public x0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.m = atomicReferenceFieldUpdater;
        this.n = atomicReferenceFieldUpdater2;
        this.o = atomicReferenceFieldUpdater3;
        this.p = atomicReferenceFieldUpdater4;
        this.q = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.ow
    public final void C(k1 k1Var, k1 k1Var2) {
        this.n.lazySet(k1Var, k1Var2);
    }

    @Override // defpackage.ow
    public final void D(k1 k1Var, Thread thread) {
        this.m.lazySet(k1Var, thread);
    }

    @Override // defpackage.ow
    public final boolean f(m1 m1Var, v0 v0Var, v0 v0Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.p;
            if (atomicReferenceFieldUpdater.compareAndSet(m1Var, v0Var, v0Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(m1Var) == v0Var);
        return false;
    }

    @Override // defpackage.ow
    public final boolean g(m1 m1Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.q;
            if (atomicReferenceFieldUpdater.compareAndSet(m1Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(m1Var) == obj);
        return false;
    }

    @Override // defpackage.ow
    public final boolean h(m1 m1Var, k1 k1Var, k1 k1Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.o;
            if (atomicReferenceFieldUpdater.compareAndSet(m1Var, k1Var, k1Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(m1Var) == k1Var);
        return false;
    }

    @Override // defpackage.ow
    public final v0 s(m1 m1Var) {
        return (v0) this.p.getAndSet(m1Var, v0.d);
    }

    @Override // defpackage.ow
    public final k1 t(m1 m1Var) {
        return (k1) this.o.getAndSet(m1Var, k1.c);
    }
}
