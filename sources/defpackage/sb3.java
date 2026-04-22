package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sb3 extends ge0 implements j31 {
    public final j31 t;
    public final ye0 u;
    public final int v;
    public ye0 w;
    public ee0 x;

    public sb3(j31 j31Var, ye0 ye0Var) {
        super(v70.c, zv0.a);
        this.t = j31Var;
        this.u = ye0Var;
        this.v = ((Number) ye0Var.fold(0, new z60(4))).intValue();
    }

    public final Object e(ee0 ee0Var, Object obj) {
        ye0 context = ee0Var.getContext();
        vl5.n(context);
        ye0 ye0Var = this.w;
        if (ye0Var != context) {
            if (ye0Var instanceof oq0) {
                throw new IllegalStateException(cs3.B("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((oq0) ye0Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.fold(0, new r90(2, this))).intValue() != this.v) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.u + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.w = context;
        }
        this.x = ee0Var;
        f91 f91Var = ub3.a;
        j31 j31Var = this.t;
        j31Var.getClass();
        Object objInvoke = f91Var.invoke(j31Var, obj, this);
        if (!um1.d(objInvoke, lf0.a)) {
            this.x = null;
        }
        return objInvoke;
    }

    @Override // defpackage.j31
    public final Object emit(Object obj, ee0 ee0Var) {
        try {
            Object objE = e(ee0Var, obj);
            return objE == lf0.a ? objE : y44.a;
        } catch (Throwable th) {
            this.w = new oq0(ee0Var.getContext(), th);
            throw th;
        }
    }

    @Override // defpackage.yq, defpackage.mf0
    public final mf0 getCallerFrame() {
        ee0 ee0Var = this.x;
        if (ee0Var instanceof mf0) {
            return (mf0) ee0Var;
        }
        return null;
    }

    @Override // defpackage.ge0, defpackage.ee0
    public final ye0 getContext() {
        ye0 ye0Var = this.w;
        return ye0Var == null ? zv0.a : ye0Var;
    }

    @Override // defpackage.yq
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        Throwable thA = j73.a(obj);
        if (thA != null) {
            this.w = new oq0(getContext(), thA);
        }
        ee0 ee0Var = this.x;
        if (ee0Var != null) {
            ee0Var.resumeWith(obj);
        }
        return lf0.a;
    }
}
