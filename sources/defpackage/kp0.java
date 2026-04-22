package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kp0 extends mp0 implements mf0, ee0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(kp0.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final bf0 d;
    public final ge0 e;
    public Object f;
    public final Object g;

    public kp0(bf0 bf0Var, ge0 ge0Var) {
        super(-1);
        this.d = bf0Var;
        this.e = ge0Var;
        this.f = z34.a;
        this.g = ow.H(ge0Var.getContext());
    }

    @Override // defpackage.mp0
    public final ee0 d() {
        return this;
    }

    @Override // defpackage.mf0
    public final mf0 getCallerFrame() {
        return this.e;
    }

    @Override // defpackage.ee0
    public final ye0 getContext() {
        return this.e.getContext();
    }

    @Override // defpackage.mp0
    public final Object i() {
        Object obj = this.f;
        this.f = z34.a;
        return obj;
    }

    @Override // defpackage.ee0
    public final void resumeWith(Object obj) throws jp0 {
        Throwable thA = j73.a(obj);
        Object w70Var = thA == null ? obj : new w70(thA, false);
        ge0 ge0Var = this.e;
        ye0 context = ge0Var.getContext();
        bf0 bf0Var = this.d;
        if (z34.O(bf0Var, context)) {
            this.f = w70Var;
            this.c = 0;
            z34.N(bf0Var, ge0Var.getContext(), this);
            return;
        }
        kx0 kx0VarA = jz3.a();
        if (kx0VarA.c >= 4294967296L) {
            this.f = w70Var;
            this.c = 0;
            kx0VarA.Z(this);
            return;
        }
        kx0VarA.a0(true);
        try {
            ye0 context2 = ge0Var.getContext();
            Object objI = ow.I(context2, this.g);
            try {
                ge0Var.resumeWith(obj);
                while (kx0VarA.c0()) {
                }
            } finally {
                ow.E(context2, objI);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + ll0.O(this.e) + ']';
    }
}
