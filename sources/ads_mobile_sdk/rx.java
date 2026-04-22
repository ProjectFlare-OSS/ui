package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rx extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ qa3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx(qa3 qa3Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = qa3Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        rx rxVar = new rx(this.b, ee0Var);
        rxVar.a = obj;
        return rxVar;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        rx rxVar = new rx(this.b, (defpackage.ee0) obj2);
        rxVar.a = (bs0) obj;
        return rxVar.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        ((bs0) this.a).o = this.b;
        return y44.a;
    }
}
