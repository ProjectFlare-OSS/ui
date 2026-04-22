package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c02 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ f02 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c02(f02 f02Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = f02Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new c02(this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new c02(this.a, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        f02 f02Var = this.a;
        ya3 ya3Var = f02Var.Q;
        if (ya3Var == null) {
            return null;
        }
        ((bs0) f02Var.G.getValue()).l.set(false);
        if (ya3Var.c.indexOfChild(f02Var.g()) == -1) {
            ya3Var.c.addView(f02Var.g(), ya3Var.b, ya3Var.a);
        }
        return y44.a;
    }
}
