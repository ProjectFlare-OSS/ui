package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t75 extends jg0 {
    public static final AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(w75.class, Thread.class, "a");
    public static final AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(w75.class, w75.class, "b");
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(x75.class, w75.class, "c");
    public static final AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(x75.class, r75.class, "b");
    public static final AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(x75.class, Object.class, "a");

    @Override // defpackage.jg0
    public final r75 F(v95 v95Var) {
        return (r75) i.getAndSet(v95Var, r75.d);
    }

    @Override // defpackage.jg0
    public final w75 G(v95 v95Var) {
        return (w75) h.getAndSet(v95Var, w75.c);
    }

    @Override // defpackage.jg0
    public final void H(w75 w75Var, w75 w75Var2) {
        g.lazySet(w75Var, w75Var2);
    }

    @Override // defpackage.jg0
    public final void I(w75 w75Var, Thread thread) {
        f.lazySet(w75Var, thread);
    }

    @Override // defpackage.jg0
    public final boolean J(v95 v95Var, r75 r75Var, r75 r75Var2) {
        return qg0.T(i, v95Var, r75Var, r75Var2);
    }

    @Override // defpackage.jg0
    public final boolean K(x75 x75Var, Object obj, Object obj2) {
        return qg0.T(j, x75Var, obj, obj2);
    }

    @Override // defpackage.jg0
    public final boolean L(x75 x75Var, w75 w75Var, w75 w75Var2) {
        return qg0.T(h, x75Var, w75Var, w75Var2);
    }
}
