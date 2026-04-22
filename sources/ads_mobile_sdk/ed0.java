package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.m81;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ed0 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ pd0 a;
    public final /* synthetic */ m81 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed0(defpackage.ee0 ee0Var, pd0 pd0Var, m81 m81Var) {
        super(2, ee0Var);
        this.a = pd0Var;
        this.b = m81Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new ed0(ee0Var, this.a, this.b);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new ed0((defpackage.ee0) obj2, this.a, this.b).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        defpackage.d6 d6VarA = this.a.a();
        if (d6VarA != null) {
            d6VarA.d(this.b);
        }
        return y44.a;
    }
}
