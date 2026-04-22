package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p53 extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;

    public p53(defpackage.ee0 ee0Var) {
        super(2, ee0Var);
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        p53 p53Var = new p53(ee0Var);
        p53Var.a = obj;
        return p53Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        p53 p53Var = new p53((defpackage.ee0) obj2);
        p53Var.a = (bs0) obj;
        return p53Var.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        ((bs0) this.a).l.set(true);
        return y44.a;
    }
}
