package ads_mobile_sdk;

import defpackage.dn4;
import defpackage.dv3;
import defpackage.q81;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kp2 extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ q81 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp2(q81 q81Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = q81Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        kp2 kp2Var = new kp2(this.b, ee0Var);
        kp2Var.a = obj;
        return kp2Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        kp2 kp2Var = new kp2(this.b, (defpackage.ee0) obj2);
        kp2Var.a = (hp2) obj;
        return kp2Var.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        hp2 hp2Var = (hp2) this.a;
        q81 q81Var = this.b;
        po0 po0VarN = hp2Var.n();
        po0VarN.getClass();
        dn4 dn4Var = (dn4) po0VarN;
        q81Var.invoke(new np2(dn4Var));
        ro0 ro0VarA = dn4Var.a();
        ro0VarA.getClass();
        return (hp2) ro0VarA;
    }
}
