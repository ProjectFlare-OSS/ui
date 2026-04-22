package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.ju4;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ym1 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ long a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ym1(long j, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = j;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new ym1(this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new ym1(this.a, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        long j = this.a;
        ju4 ju4VarR = sm1.r();
        ju4VarR.getClass();
        ju4VarR.b();
        ((sm1) ju4VarR.b).appVersionCode_ = j;
        ro0 ro0VarA = ju4VarR.a();
        ro0VarA.getClass();
        return (sm1) ro0VarA;
    }
}
