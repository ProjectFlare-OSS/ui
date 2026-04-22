package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sk0 extends dv3 implements f91 {
    public final /* synthetic */ int t = 1;
    public int u;
    public /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk0(gl0 gl0Var, ee0 ee0Var) {
        super(3, ee0Var);
        this.v = gl0Var;
    }

    @Override // defpackage.f91
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.t;
        y44 y44Var = y44.a;
        switch (i) {
            case 0:
                return new sk0((gl0) this.v, (ee0) obj3).invokeSuspend(y44Var);
            default:
                ((Boolean) obj2).getClass();
                sk0 sk0Var = new sk0(3, (ee0) obj3);
                sk0Var.v = (qz0) obj;
                return sk0Var.invokeSuspend(y44Var);
        }
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.t;
        lf0 lf0Var = lf0.a;
        switch (i) {
            case 0:
                int i2 = this.u;
                if (i2 == 0) {
                    wx4.L(obj);
                    gl0 gl0Var = (gl0) this.v;
                    this.u = 1;
                    if (gl0.b(gl0Var, this) == lf0Var) {
                        return lf0Var;
                    }
                } else {
                    if (i2 != 1) {
                        xw.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wx4.L(obj);
                }
                return y44.a;
            default:
                int i3 = this.u;
                if (i3 != 0) {
                    if (i3 == 1) {
                        wx4.L(obj);
                        return obj;
                    }
                    xw.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wx4.L(obj);
                qz0 qz0Var = (qz0) this.v;
                this.u = 1;
                qz0Var.getClass();
                Object objA = qz0.a(qz0Var, this);
                return objA == lf0Var ? lf0Var : objA;
        }
    }

    public /* synthetic */ sk0(int i, ee0 ee0Var) {
        super(i, ee0Var);
    }
}
