package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ic4 extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public int u;
    public final /* synthetic */ jc4 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ic4(jc4 jc4Var, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.v = jc4Var;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        jc4 jc4Var = this.v;
        switch (i) {
            case 0:
                return new ic4(jc4Var, ee0Var, 0);
            default:
                return new ic4(jc4Var, ee0Var, 1);
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.t;
        y44 y44Var = y44.a;
        kf0 kf0Var = (kf0) obj;
        ee0 ee0Var = (ee0) obj2;
        switch (i) {
            case 0:
                ((ic4) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
                return lf0.a;
            default:
                return ((ic4) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
        }
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.t;
        lf0 lf0Var = lf0.a;
        jc4 jc4Var = this.v;
        int i2 = 1;
        switch (i) {
            case 0:
                int i3 = this.u;
                if (i3 != 0) {
                    if (i3 != 1) {
                        xw.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wx4.L(obj);
                    throw new x70();
                }
                wx4.L(obj);
                zq3 zq3Var = (zq3) jc4Var.d.c;
                hc4 hc4Var = new hc4(jc4Var, 0);
                this.u = 1;
                zq3Var.collect(hc4Var, this);
                return lf0Var;
            default:
                int i4 = this.u;
                if (i4 == 0) {
                    wx4.L(obj);
                    Object obj2 = ((st) jc4Var.a.b).g.get("premium");
                    obj2.getClass();
                    hc4 hc4Var2 = new hc4(jc4Var, i2);
                    this.u = 1;
                    if (((i31) obj2).collect(hc4Var2, this) == lf0Var) {
                        return lf0Var;
                    }
                } else {
                    if (i4 != 1) {
                        xw.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wx4.L(obj);
                }
                return y44.a;
        }
    }
}
