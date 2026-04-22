package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d7 extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public int u;
    public final /* synthetic */ jo2 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d7(jo2 jo2Var, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.v = jo2Var;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        jo2 jo2Var = this.v;
        switch (i) {
            case 0:
                return new d7(jo2Var, ee0Var, 0);
            default:
                return new d7(jo2Var, ee0Var, 1);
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
        return ((d7) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.t;
        lf0 lf0Var = lf0.a;
        jo2 jo2Var = this.v;
        y44 y44Var = y44.a;
        switch (i) {
            case 0:
                int i2 = this.u;
                if (i2 == 0) {
                    wx4.L(obj);
                    this.u = 1;
                    Object objS = ((q70) jo2Var.b).s(this);
                    if (objS != lf0Var) {
                        objS = y44Var;
                    }
                    if (objS == lf0Var) {
                        return lf0Var;
                    }
                } else {
                    if (i2 != 1) {
                        xw.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wx4.L(obj);
                }
                return y44Var;
            default:
                int i3 = this.u;
                if (i3 == 0) {
                    wx4.L(obj);
                    zq3 zq3Var = (zq3) jo2Var.c;
                    Boolean boolValueOf = Boolean.valueOf(((k11) jo2Var.d).a("validate_order_id"));
                    this.u = 1;
                    zq3Var.emit(boolValueOf, this);
                    if (y44Var == lf0Var) {
                        return lf0Var;
                    }
                } else {
                    if (i3 != 1) {
                        xw.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wx4.L(obj);
                }
                ((q70) jo2Var.b).N(y44Var);
                return y44Var;
        }
    }
}
