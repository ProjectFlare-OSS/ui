package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yg4 extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public int u;
    public final /* synthetic */ ah4 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yg4(ah4 ah4Var, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.v = ah4Var;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        ah4 ah4Var = this.v;
        switch (i) {
            case 0:
                return new yg4(ah4Var, ee0Var, 0);
            default:
                return new yg4(ah4Var, ee0Var, 1);
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        int i = this.t;
        y44 y44Var = y44.a;
        kf0 kf0Var = (kf0) obj;
        ee0 ee0Var = (ee0) obj2;
        switch (i) {
        }
        return ((yg4) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.t;
        ah4 ah4Var = this.v;
        lf0 lf0Var = lf0.a;
        y44 y44Var = y44.a;
        switch (i) {
            case 0:
                int i2 = this.u;
                if (i2 == 0) {
                    wx4.L(obj);
                    ed edVar = ah4Var.a;
                    this.u = 1;
                    Object objK = edVar.w.k(this);
                    if (objK != lf0Var) {
                        objK = y44Var;
                    }
                    if (objK == lf0Var) {
                    }
                } else if (i2 != 1) {
                    xw.p("call to 'resume' before 'invoke' with coroutine");
                } else {
                    wx4.L(obj);
                }
                break;
            default:
                int i3 = this.u;
                if (i3 == 0) {
                    wx4.L(obj);
                    ed edVar2 = ah4Var.a;
                    this.u = 1;
                    Object objA = edVar2.x.a(this);
                    if (objA != lf0Var) {
                        objA = y44Var;
                    }
                    if (objA == lf0Var) {
                    }
                } else if (i3 != 1) {
                    xw.p("call to 'resume' before 'invoke' with coroutine");
                } else {
                    wx4.L(obj);
                }
                break;
        }
        return lf0Var;
    }
}
