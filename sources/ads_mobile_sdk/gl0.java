package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.ny4;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gl0 extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl0(String str, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = str;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        gl0 gl0Var = new gl0(this.b, ee0Var);
        gl0Var.a = obj;
        return gl0Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        gl0 gl0Var = new gl0(this.b, (defpackage.ee0) obj2);
        gl0Var.a = (zk0) obj;
        return gl0Var.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        zk0 zk0Var = (zk0) this.a;
        String str = this.b;
        po0 po0VarN = zk0Var.n();
        po0VarN.getClass();
        ny4 ny4Var = (ny4) po0VarN;
        str.getClass();
        ny4Var.b();
        zk0 zk0Var2 = (zk0) ny4Var.b;
        zk0Var2.getClass();
        zk0Var2.bitField0_ |= 16;
        zk0Var2.cachedUserAgent_ = str;
        ro0 ro0VarA = ny4Var.a();
        ro0VarA.getClass();
        return (zk0) ro0VarA;
    }
}
