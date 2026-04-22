package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kw1 extends bf0 implements dn0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater i = AtomicIntegerFieldUpdater.newUpdater(kw1.class, "runningWorkers$volatile");
    public final /* synthetic */ dn0 c;
    public final bf0 d;
    public final int e;
    public final String f;
    public final vz1 g;
    public final Object h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public kw1(bf0 bf0Var, int i2, String str) {
        dn0 dn0Var = bf0Var instanceof dn0 ? (dn0) bf0Var : null;
        this.c = dn0Var == null ? tl0.a : dn0Var;
        this.d = bf0Var;
        this.e = i2;
        this.f = str;
        this.g = new vz1();
        this.h = new Object();
    }

    @Override // defpackage.dn0
    public final void E(long j, rz rzVar) {
        this.c.E(j, rzVar);
    }

    @Override // defpackage.bf0
    public final void U(ye0 ye0Var, Runnable runnable) {
        Runnable runnableY;
        this.g.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = i;
        if (atomicIntegerFieldUpdater.get(this) >= this.e || !Z() || (runnableY = Y()) == null) {
            return;
        }
        try {
            z34.N(this.d, this, new t91(7, this, runnableY, false));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }

    @Override // defpackage.bf0
    public final void V(ye0 ye0Var, Runnable runnable) {
        Runnable runnableY;
        this.g.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = i;
        if (atomicIntegerFieldUpdater.get(this) >= this.e || !Z() || (runnableY = Y()) == null) {
            return;
        }
        try {
            this.d.V(this, new t91(7, this, runnableY, false));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }

    @Override // defpackage.bf0
    public final bf0 X(int i2, String str) {
        z34.j(i2);
        return i2 >= this.e ? str != null ? new gd2(this, str) : this : super.X(i2, str);
    }

    public final Runnable Y() {
        while (true) {
            Runnable runnable = (Runnable) this.g.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.h) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = i;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.g.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean Z() {
        synchronized (this.h) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = i;
            if (atomicIntegerFieldUpdater.get(this) >= this.e) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // defpackage.bf0
    public final String toString() {
        String str = this.f;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.d);
        sb.append(".limitedParallelism(");
        return s82.s(sb, this.e, ')');
    }

    @Override // defpackage.dn0
    public final vp0 u(long j, Runnable runnable, ye0 ye0Var) {
        return this.c.u(j, runnable, ye0Var);
    }
}
