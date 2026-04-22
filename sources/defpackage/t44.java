package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t44 extends td3 {
    public final ThreadLocal e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public t44(ee0 ee0Var, ye0 ye0Var) {
        u83 u83Var = u83.c;
        super(ee0Var, ye0Var.get(u83Var) == null ? ye0Var.plus(u83Var) : ye0Var);
        this.e = new ThreadLocal();
        if (ee0Var.getContext().get(ju0.f) instanceof bf0) {
            return;
        }
        Object objI = ow.I(ye0Var, null);
        ow.E(ye0Var, objI);
        g0(ye0Var, objI);
    }

    @Override // defpackage.td3
    public final void d0() {
        f0();
    }

    public final boolean e0() {
        boolean z = this.threadLocalIsSet && this.e.get() == null;
        this.e.remove();
        return !z;
    }

    public final void f0() {
        if (this.threadLocalIsSet) {
            gm2 gm2Var = (gm2) this.e.get();
            if (gm2Var != null) {
                ow.E((ye0) gm2Var.a, gm2Var.b);
            }
            this.e.remove();
        }
    }

    public final void g0(ye0 ye0Var, Object obj) {
        this.threadLocalIsSet = true;
        this.e.set(new gm2(ye0Var, obj));
    }

    @Override // defpackage.td3, defpackage.lp1
    public final void r(Object obj) {
        f0();
        Object objA = a74.A(obj);
        ee0 ee0Var = this.d;
        ye0 context = ee0Var.getContext();
        Object objI = ow.I(context, null);
        t44 t44VarC0 = objI != ow.c ? q74.c0(ee0Var, context, objI) : null;
        try {
            ee0Var.resumeWith(objA);
            if (t44VarC0 == null || t44VarC0.e0()) {
                ow.E(context, objI);
            }
        } catch (Throwable th) {
            if (t44VarC0 == null || t44VarC0.e0()) {
                ow.E(context, objI);
            }
            throw th;
        }
    }
}
