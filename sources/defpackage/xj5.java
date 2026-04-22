package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xj5 extends ll0 {
    public final AtomicReferenceFieldUpdater e;
    public final AtomicReferenceFieldUpdater f;
    public final AtomicReferenceFieldUpdater g;
    public final AtomicReferenceFieldUpdater h;
    public final AtomicReferenceFieldUpdater i;

    public xj5(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.e = atomicReferenceFieldUpdater;
        this.f = atomicReferenceFieldUpdater2;
        this.g = atomicReferenceFieldUpdater3;
        this.h = atomicReferenceFieldUpdater4;
        this.i = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.ll0
    public final void S(ep5 ep5Var, ep5 ep5Var2) {
        this.f.lazySet(ep5Var, ep5Var2);
    }

    @Override // defpackage.ll0
    public final void T(ep5 ep5Var, Thread thread) {
        this.e.lazySet(ep5Var, thread);
    }

    @Override // defpackage.ll0
    public final boolean U(wr5 wr5Var, zf5 zf5Var, zf5 zf5Var2) {
        return y25.D(this.h, wr5Var, zf5Var, zf5Var2);
    }

    @Override // defpackage.ll0
    public final boolean V(wr5 wr5Var, Object obj, Object obj2) {
        return y25.D(this.i, wr5Var, obj, obj2);
    }

    @Override // defpackage.ll0
    public final boolean W(wr5 wr5Var, ep5 ep5Var, ep5 ep5Var2) {
        return y25.D(this.g, wr5Var, ep5Var, ep5Var2);
    }
}
