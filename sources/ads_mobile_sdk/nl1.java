package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.mk5;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nl1 extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ ql1 b;
    public final /* synthetic */ cl1 c;
    public final /* synthetic */ defpackage.fq1 d;
    public final /* synthetic */ t32 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl1(t32 t32Var, cl1 cl1Var, ql1 ql1Var, defpackage.fq1 fq1Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = ql1Var;
        this.c = cl1Var;
        this.d = fq1Var;
        this.e = t32Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        ql1 ql1Var = this.b;
        nl1 nl1Var = new nl1(this.e, this.c, ql1Var, this.d, ee0Var);
        nl1Var.a = obj;
        return nl1Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((nl1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        defpackage.kf0 kf0Var = (defpackage.kf0) this.a;
        ql1 ql1Var = this.b;
        mk5.T(kf0Var, ql1Var.b, new fl1(this.c, ql1Var, this.d, null), 2);
        ql1 ql1Var2 = this.b;
        mk5.T(kf0Var, ql1Var2.b, new gl1(this.c, ql1Var2, this.d, null), 2);
        ql1 ql1Var3 = this.b;
        mk5.T(kf0Var, ql1Var3.b, new hl1(this.c, ql1Var3, this.d, null), 2);
        ql1 ql1Var4 = this.b;
        mk5.T(kf0Var, ql1Var4.b, new il1(this.c, ql1Var4, this.d, null), 2);
        ql1 ql1Var5 = this.b;
        mk5.T(kf0Var, ql1Var5.b, new jl1(this.e, this.c, ql1Var5, this.d, null), 2);
        ql1 ql1Var6 = this.b;
        mk5.T(kf0Var, ql1Var6.b, new kl1(this.c, ql1Var6, this.d, null), 2);
        ql1 ql1Var7 = this.b;
        mk5.T(kf0Var, ql1Var7.b, new ll1(this.c, ql1Var7, this.d, null), 2);
        return mk5.T(kf0Var, this.b.b, new ml1(this.d, this.c, null), 2);
    }
}
