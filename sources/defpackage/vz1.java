package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class vz1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(vz1.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new xz1(8, false);

    public final boolean a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            xz1 xz1Var = (xz1) atomicReferenceFieldUpdater.get(this);
            int iA = xz1Var.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                xz1 xz1VarC = xz1Var.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, xz1Var, xz1VarC) && atomicReferenceFieldUpdater.get(this) == xz1Var) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            xz1 xz1Var = (xz1) atomicReferenceFieldUpdater.get(this);
            if (xz1Var.b()) {
                return;
            }
            xz1 xz1VarC = xz1Var.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, xz1Var, xz1VarC) && atomicReferenceFieldUpdater.get(this) == xz1Var) {
            }
        }
    }

    public final int c() {
        xz1 xz1Var = (xz1) a.get(this);
        xz1Var.getClass();
        long j = xz1.f.get(xz1Var);
        return 1073741823 & (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j)));
    }

    public final Object d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            xz1 xz1Var = (xz1) atomicReferenceFieldUpdater.get(this);
            Object objD = xz1Var.d();
            if (objD != xz1.g) {
                return objD;
            }
            xz1 xz1VarC = xz1Var.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, xz1Var, xz1VarC) && atomicReferenceFieldUpdater.get(this) == xz1Var) {
            }
        }
    }
}
