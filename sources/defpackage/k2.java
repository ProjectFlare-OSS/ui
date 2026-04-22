package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k2 extends dk0 {
    public final AtomicReferenceFieldUpdater p;
    public final AtomicReferenceFieldUpdater q;
    public final AtomicReferenceFieldUpdater r;
    public final AtomicReferenceFieldUpdater s;
    public final AtomicReferenceFieldUpdater t;

    public k2(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.p = atomicReferenceFieldUpdater;
        this.q = atomicReferenceFieldUpdater2;
        this.r = atomicReferenceFieldUpdater3;
        this.s = atomicReferenceFieldUpdater4;
        this.t = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.dk0
    public final void K(m2 m2Var, m2 m2Var2) {
        this.q.lazySet(m2Var, m2Var2);
    }

    @Override // defpackage.dk0
    public final void L(m2 m2Var, Thread thread) {
        this.p.lazySet(m2Var, thread);
    }

    @Override // defpackage.dk0
    public final boolean j(n2 n2Var, j2 j2Var, j2 j2Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.s;
            if (atomicReferenceFieldUpdater.compareAndSet(n2Var, j2Var, j2Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(n2Var) == j2Var);
        return false;
    }

    @Override // defpackage.dk0
    public final boolean k(n2 n2Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.t;
            if (atomicReferenceFieldUpdater.compareAndSet(n2Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(n2Var) == obj);
        return false;
    }

    @Override // defpackage.dk0
    public final boolean l(n2 n2Var, m2 m2Var, m2 m2Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.r;
            if (atomicReferenceFieldUpdater.compareAndSet(n2Var, m2Var, m2Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(n2Var) == m2Var);
        return false;
    }
}
