package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.mk5;
import defpackage.wx4;
import defpackage.y44;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a2 extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ yg0 b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(yg0 yg0Var, String str, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = yg0Var;
        this.c = str;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        a2 a2Var = new a2(this.b, this.c, ee0Var);
        a2Var.a = obj;
        return a2Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((a2) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        defpackage.kf0 kf0Var = (defpackage.kf0) this.a;
        for (Map.Entry entry : this.b.b.entrySet()) {
            z1 z1Var = new z1(this.c, (String) entry.getKey(), entry.getValue(), null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(z1Var, null), 2);
        }
        return y44.a;
    }
}
