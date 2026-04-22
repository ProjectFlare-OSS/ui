package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.ny4;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dl0 extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;

    public dl0(defpackage.ee0 ee0Var) {
        super(2, ee0Var);
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        dl0 dl0Var = new dl0(ee0Var);
        dl0Var.a = obj;
        return dl0Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        dl0 dl0Var = new dl0((defpackage.ee0) obj2);
        dl0Var.a = (zk0) obj;
        return dl0Var.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        po0 po0VarN = ((zk0) this.a).n();
        po0VarN.getClass();
        ny4 ny4Var = (ny4) po0VarN;
        int i = ((zk0) ny4Var.b).sessionsSinceUpdate_ + 1;
        ny4Var.b();
        zk0 zk0Var = (zk0) ny4Var.b;
        zk0Var.bitField0_ |= 2;
        zk0Var.sessionsSinceUpdate_ = i;
        ro0 ro0VarA = ny4Var.a();
        ro0VarA.getClass();
        return (zk0) ro0VarA;
    }
}
