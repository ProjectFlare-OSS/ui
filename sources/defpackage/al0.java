package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class al0 extends dv3 implements q81 {
    public Throwable t;
    public int u;
    public final /* synthetic */ gl0 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public al0(gl0 gl0Var, ee0 ee0Var) {
        super(1, ee0Var);
        this.v = gl0Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return new al0(this.v, (ee0) obj).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        vq3 g13Var;
        int i = this.u;
        gl0 gl0Var = this.v;
        lf0 lf0Var = lf0.a;
        try {
        } catch (Throwable th2) {
            fm1 fm1VarG = gl0Var.g();
            this.t = th2;
            this.u = 2;
            Object objA = fm1VarG.a(this);
            if (objA != lf0Var) {
                obj = objA;
                th = th2;
            }
            return lf0Var;
        }
        if (i == 0) {
            wx4.L(obj);
            this.u = 1;
            obj = gl0.f(gl0Var, true, this);
            if (obj == lf0Var) {
                return lf0Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    xw.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.t;
                wx4.L(obj);
                g13Var = new g13(th, ((Number) obj).intValue());
                return new gm2(g13Var, Boolean.TRUE);
            }
            wx4.L(obj);
        }
        g13Var = (vq3) obj;
        return new gm2(g13Var, Boolean.TRUE);
    }
}
