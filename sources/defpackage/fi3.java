package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fi3 extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public int u;
    public final /* synthetic */ hi3 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fi3(hi3 hi3Var, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.v = hi3Var;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        hi3 hi3Var = this.v;
        switch (i) {
            case 0:
                return new fi3(hi3Var, ee0Var, 0);
            default:
                return new fi3(hi3Var, ee0Var, 1);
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
        return ((fi3) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.t;
        hi3 hi3Var = this.v;
        lf0 lf0Var = lf0.a;
        switch (i) {
            case 0:
                int i2 = this.u;
                if (i2 == 0) {
                    wx4.L(obj);
                    i31 data = hi3Var.b.getData();
                    ei3 ei3Var = new ei3(hi3Var.c);
                    this.u = 1;
                    if (data.collect(ei3Var, this) == lf0Var) {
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
                i31 data2 = hi3Var.b.getData();
                this.u = 1;
                Object objP = ow.p(data2, this);
                return objP == lf0Var ? lf0Var : objP;
        }
    }
}
