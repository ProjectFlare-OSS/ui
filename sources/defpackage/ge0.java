package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ge0 extends yq {
    private final ye0 _context;
    private transient ee0<Object> intercepted;

    public ge0(ee0 ee0Var) {
        this(ee0Var, ee0Var != null ? ee0Var.getContext() : null);
    }

    @Override // defpackage.ee0
    public ye0 getContext() {
        ye0 ye0Var = this._context;
        ye0Var.getClass();
        return ye0Var;
    }

    public final ee0<Object> intercepted() {
        ee0<Object> ee0Var = this.intercepted;
        if (ee0Var != null) {
            return ee0Var;
        }
        bf0 bf0Var = (bf0) getContext().get(ju0.f);
        ee0<Object> kp0Var = bf0Var != null ? new kp0(bf0Var, this) : this;
        this.intercepted = kp0Var;
        return kp0Var;
    }

    @Override // defpackage.yq
    public void releaseIntercepted() {
        ee0<Object> ee0Var = this.intercepted;
        if (ee0Var != null && ee0Var != this) {
            we0 we0Var = getContext().get(ju0.f);
            we0Var.getClass();
            kp0 kp0Var = (kp0) ee0Var;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kp0.h;
            while (atomicReferenceFieldUpdater.get(kp0Var) == z34.b) {
            }
            Object obj = atomicReferenceFieldUpdater.get(kp0Var);
            rz rzVar = obj instanceof rz ? (rz) obj : null;
            if (rzVar != null) {
                rzVar.p();
            }
        }
        this.intercepted = v70.b;
    }

    public ge0(ee0 ee0Var, ye0 ye0Var) {
        super(ee0Var);
        this._context = ye0Var;
    }
}
