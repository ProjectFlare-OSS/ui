package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.e73;
import defpackage.ev4;
import defpackage.mk5;
import defpackage.sj4;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dc2 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ gc2 a;
    public final /* synthetic */ ev4 b;
    public final /* synthetic */ e73 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc2(e73 e73Var, gc2 gc2Var, ev4 ev4Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = gc2Var;
        this.b = ev4Var;
        this.c = e73Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new dc2(this.c, this.a, this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((dc2) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        defpackage.tx txVar = defpackage.tx.y;
        defpackage.tx txVar2 = defpackage.tx.q;
        wx4.L(obj);
        gc2 gc2Var = this.a;
        defpackage.dr1[] dr1VarArr = gc2.y;
        if (gc2Var.m.get()) {
            sj4 sj4Var = dr0.f;
            gc2 gc2Var2 = this.a;
            ev4 ev4Var = this.b;
            mk5.T(wx4.e(defpackage.cg2.b.plus(getContext()).minusKey(l33.b).minusKey(txVar2).minusKey(txVar)), null, new bc2(this.c, gc2Var2, ev4Var, null), 3);
        } else {
            sj4 sj4Var2 = dr0.f;
            gc2 gc2Var3 = this.a;
            ev4 ev4Var2 = this.b;
            mk5.T(wx4.e(defpackage.cg2.b.plus(getContext()).minusKey(l33.b).minusKey(txVar2).minusKey(txVar)), null, new cc2(this.c, gc2Var3, ev4Var2, null), 3);
        }
        return y44.a;
    }
}
