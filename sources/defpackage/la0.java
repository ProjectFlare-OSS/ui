package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class la0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(la0.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(la0.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public la0(cf3 cf3Var) {
        this._prev$volatile = cf3Var;
    }

    public final void a() {
        b.set(this, null);
    }

    public final la0 c() {
        Object obj = a.get(this);
        if (obj == yi1.a) {
            return null;
        }
        return (la0) obj;
    }

    public abstract boolean d();

    public final void e() {
        la0 la0VarC;
        if (c() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            la0 la0Var = (la0) atomicReferenceFieldUpdater.get(this);
            while (la0Var != null && la0Var.d()) {
                la0Var = (la0) atomicReferenceFieldUpdater.get(la0Var);
            }
            la0 la0VarC2 = c();
            la0VarC2.getClass();
            while (la0VarC2.d() && (la0VarC = la0VarC2.c()) != null) {
                la0VarC2 = la0VarC;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(la0VarC2);
                la0 la0Var2 = ((la0) obj) == null ? null : la0Var;
                while (!atomicReferenceFieldUpdater.compareAndSet(la0VarC2, obj, la0Var2)) {
                    if (atomicReferenceFieldUpdater.get(la0VarC2) != obj) {
                        break;
                    }
                }
            }
            if (la0Var != null) {
                a.set(la0Var, la0VarC2);
            }
            if (!la0VarC2.d() || la0VarC2.c() == null) {
                if (la0Var == null || !la0Var.d()) {
                    return;
                }
            }
        }
    }
}
