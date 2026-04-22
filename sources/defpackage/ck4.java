package defpackage;

import ads_mobile_sdk.db2;
import ads_mobile_sdk.f81;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ck4 extends dv3 implements q81 {
    public final /* synthetic */ db2 t;
    public final /* synthetic */ ye2 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck4(db2 db2Var, ye2 ye2Var, ee0 ee0Var) {
        super(1, ee0Var);
        this.t = db2Var;
        this.u = ye2Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) throws Throwable {
        ck4 ck4Var = new ck4(this.t, this.u, (ee0) obj);
        y44 y44Var = y44.a;
        ck4Var.invokeSuspend(y44Var);
        return y44Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        this.t.a((xv4) new f81(this.u), false);
        return y44.a;
    }
}
