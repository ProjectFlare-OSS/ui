package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xk0 implements j31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xk0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.j31
    public final Object emit(Object obj, ee0 ee0Var) throws Throwable {
        Object objE;
        int i = this.a;
        lf0 lf0Var = lf0.a;
        y44 y44Var = y44.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                gl0 gl0Var = (gl0) obj2;
                return ((gl0Var.h.a() instanceof j01) || (objE = gl0.e(gl0Var, true, ee0Var)) != lf0Var) ? y44Var : objE;
            case 1:
                wy1 wy1Var = (wy1) obj2;
                Object objP0 = mk5.p0(wy1Var.b, new i5(wy1Var, obj, (ee0) null, 19), ee0Var);
                if (objP0 != lf0Var) {
                    objP0 = y44Var;
                }
                return objP0 == lf0Var ? objP0 : y44Var;
            case 2:
                gh3 gh3Var = (gh3) obj;
                ik3 ik3Var = (ik3) obj2;
                gh3Var.getClass();
                ik3Var.h = gh3Var;
                if (ik3Var.j) {
                    ik3Var.j = false;
                    ik3Var.c();
                }
                Object objA = ik3.a(ik3Var, gh3Var.a.a, fk3.a, ee0Var);
                return objA == lf0Var ? objA : y44Var;
            default:
                ((ga2) obj2).a.i(((Number) obj).floatValue());
                return y44Var;
        }
    }
}
