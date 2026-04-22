package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.ev4;
import defpackage.mk5;
import defpackage.sj4;
import defpackage.sp4;
import defpackage.wx4;
import defpackage.xv4;
import defpackage.y44;
import defpackage.ye0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ac2 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ gc2 a;
    public final /* synthetic */ ev4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac2(gc2 gc2Var, ev4 ev4Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = gc2Var;
        this.b = ev4Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new ac2(this.a, this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new ac2(this.a, this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        defpackage.tx txVar = defpackage.tx.y;
        defpackage.tx txVar2 = defpackage.tx.q;
        wx4.L(obj);
        gc2 gc2Var = this.a;
        defpackage.dr1[] dr1VarArr = gc2.y;
        if (gc2Var.m.getAndSet(false)) {
            xv4 xv4Var = this.a.n;
            sj4 sj4Var = dr0.f;
            ev4 ev4Var = this.b;
            defpackage.cg2 cg2Var = defpackage.cg2.b;
            ye0 ye0VarPlus = cg2Var.plus(getContext());
            sp4 sp4Var = l33.b;
            mk5.T(wx4.e(ye0VarPlus.minusKey(sp4Var).minusKey(txVar2).minusKey(txVar)), null, new xb2(null, xv4Var, ev4Var), 3);
            mk5.T(wx4.e(cg2Var.plus(getContext()).minusKey(sp4Var).minusKey(txVar2).minusKey(txVar)), null, new yb2(xv4Var, null), 3);
            this.a.n = null;
        } else {
            sj4 sj4Var2 = dr0.f;
            mk5.T(wx4.e(defpackage.cg2.b.plus(getContext()).minusKey(l33.b).minusKey(txVar2).minusKey(txVar)), null, new zb2(this.a, null), 3);
        }
        return y44.a;
    }
}
