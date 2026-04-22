package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p10 extends dv3 implements e91 {
    public final /* synthetic */ int t = 1;
    public int u;
    public /* synthetic */ Object v;
    public final /* synthetic */ s10 w;
    public final /* synthetic */ j31 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p10(s10 s10Var, j31 j31Var, Object obj, ee0 ee0Var) {
        super(2, ee0Var);
        this.w = s10Var;
        this.x = j31Var;
        this.v = obj;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        j31 j31Var = this.x;
        s10 s10Var = this.w;
        switch (i) {
            case 0:
                return new p10(s10Var, j31Var, this.v, ee0Var);
            default:
                p10 p10Var = new p10(s10Var, j31Var, ee0Var);
                p10Var.v = obj;
                return p10Var;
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
        return ((p10) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.t;
        y44 y44Var = y44.a;
        j31 j31Var = this.x;
        s10 s10Var = this.w;
        lf0 lf0Var = lf0.a;
        switch (i) {
            case 0:
                int i2 = this.u;
                if (i2 == 0) {
                    wx4.L(obj);
                    f91 f91Var = s10Var.e;
                    Object obj2 = this.v;
                    this.u = 1;
                    if (f91Var.invoke(j31Var, obj2, this) == lf0Var) {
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
                    kf0 kf0Var = (kf0) this.v;
                    v33 v33Var = new v33();
                    i31 i31Var = s10Var.d;
                    r10 r10Var = new r10(v33Var, kf0Var, s10Var, j31Var);
                    this.u = 1;
                    if (i31Var.collect(r10Var, this) == lf0Var) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p10(s10 s10Var, j31 j31Var, ee0 ee0Var) {
        super(2, ee0Var);
        this.w = s10Var;
        this.x = j31Var;
    }
}
