package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ad2 extends bg3 implements yc2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(ad2.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public ad2(boolean z) {
        super(1, z ? 1 : 0);
        this.owner$volatile = z ? null : ll0.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        r0.k(r1, r4.b);
     */
    @Override // defpackage.yc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.ee0 r5) {
        /*
            r4 = this;
            boolean r0 = r4.f()
            y44 r1 = defpackage.y44.a
            if (r0 == 0) goto L9
            goto L3b
        L9:
            ee0 r5 = defpackage.y25.t(r5)
            rz r5 = defpackage.jw.r(r5)
            zc2 r0 = new zc2     // Catch: java.lang.Throwable -> L3c
            r0.<init>(r4, r5)     // Catch: java.lang.Throwable -> L3c
        L16:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = defpackage.bg3.g     // Catch: java.lang.Throwable -> L3c
            int r2 = r2.getAndDecrement(r4)     // Catch: java.lang.Throwable -> L3c
            int r3 = r4.a     // Catch: java.lang.Throwable -> L3c
            if (r2 > r3) goto L16
            if (r2 <= 0) goto L28
            qz r4 = r4.b     // Catch: java.lang.Throwable -> L3c
            r0.k(r1, r4)     // Catch: java.lang.Throwable -> L3c
            goto L2e
        L28:
            boolean r2 = r4.a(r0)     // Catch: java.lang.Throwable -> L3c
            if (r2 == 0) goto L16
        L2e:
            java.lang.Object r4 = r5.s()
            lf0 r5 = defpackage.lf0.a
            if (r4 != r5) goto L37
            goto L38
        L37:
            r4 = r1
        L38:
            if (r4 != r5) goto L3b
            return r4
        L3b:
            return r1
        L3c:
            r4 = move-exception
            r5.A()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad2.b(ee0):java.lang.Object");
    }

    @Override // defpackage.yc2
    public final void c(Object obj) {
        while (e()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            n9 n9Var = ll0.b;
            if (obj2 != n9Var) {
                if (obj2 != obj && obj != null) {
                    ms1.m("This mutex is locked by ", obj2, ", but ", obj, " is expected");
                    return;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, n9Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                d();
                return;
            }
        }
        xw.p("This mutex is not locked");
    }

    public final boolean e() {
        return Math.max(bg3.g.get(this), 0) == 0;
    }

    public final boolean f() {
        int i;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = bg3.g;
            int i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = this.a;
            if (i2 > i3) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i > i3) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i3));
            } else {
                if (i2 <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 - 1)) {
                    h.set(this, null);
                    return true;
                }
            }
        }
    }

    public final String toString() {
        return "Mutex@" + ll0.w(this) + "[isLocked=" + e() + ",owner=" + h.get(this) + ']';
    }
}
