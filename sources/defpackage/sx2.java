package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sx2 extends j0 implements tx2, j10 {
    public final lx d;

    public sx2(ye0 ye0Var, lx lxVar) {
        super(ye0Var, true);
        this.d = lxVar;
    }

    @Override // defpackage.fg3
    public final Object a(ee0 ee0Var, Object obj) {
        return this.d.a(ee0Var, obj);
    }

    @Override // defpackage.j0
    public final void a0(Throwable th, boolean z) {
        if (this.d.h(th, false) || z) {
            return;
        }
        as4.B(this.c, th);
    }

    @Override // defpackage.j0
    public final void b0(Object obj) {
        this.d.h(null, false);
    }

    @Override // defpackage.lp1, defpackage.ep1
    public final void c(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new fp1(w(), null, this);
        }
        u(cancellationException);
    }

    public final void d0(zw zwVar) {
        lx lxVar = this.d;
        lxVar.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = lx.j;
        while (!atomicReferenceFieldUpdater.compareAndSet(lxVar, null, zwVar)) {
            if (atomicReferenceFieldUpdater.get(lxVar) != null) {
                while (true) {
                    Object obj = atomicReferenceFieldUpdater.get(lxVar);
                    n9 n9Var = nx.q;
                    if (obj != n9Var) {
                        if (obj == nx.r) {
                            xw.p("Another handler was already registered and successfully invoked");
                            return;
                        } else {
                            zz0.r(obj, "Another handler is already registered: ");
                            return;
                        }
                    }
                    n9 n9Var2 = nx.r;
                    while (!atomicReferenceFieldUpdater.compareAndSet(lxVar, n9Var, n9Var2)) {
                        if (atomicReferenceFieldUpdater.get(lxVar) != n9Var) {
                            break;
                        }
                    }
                    zwVar.invoke(lxVar.p());
                    return;
                }
            }
        }
    }

    @Override // defpackage.j10
    public final l92 f() {
        return this.d.f();
    }

    @Override // defpackage.j10
    public final Object i(ge0 ge0Var) {
        return this.d.i(ge0Var);
    }

    @Override // defpackage.j10
    public final ix iterator() {
        lx lxVar = this.d;
        lxVar.getClass();
        return new ix(lxVar);
    }

    @Override // defpackage.fg3
    public final Object l(Object obj) {
        return this.d.l(obj);
    }

    @Override // defpackage.lp1
    public final void u(CancellationException cancellationException) {
        this.d.h(cancellationException, true);
        t(cancellationException);
    }
}
