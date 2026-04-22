package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.mk5;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u83 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ zs0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u83(zs0 zs0Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = zs0Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new u83(this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new u83(this.a, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        y44 y44Var;
        wx4.L(obj);
        zs0 zs0Var = this.a;
        synchronized (zs0Var.f) {
            boolean zIsMuted = zs0Var.isMuted();
            ts0 ts0Var = zs0Var.i;
            ts0 ts0Var2 = ts0.ENDED;
            zs0Var.i = ts0Var2;
            mk5.T(zs0Var.a, null, new us0(zs0Var, ts0Var, ts0Var2, zIsMuted, zIsMuted, null), 3);
            y44Var = y44.a;
        }
        return y44Var;
    }
}
