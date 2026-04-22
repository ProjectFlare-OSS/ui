package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.tu4;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wr0 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ bs0 a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr0(bs0 bs0Var, String str, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = bs0Var;
        this.b = str;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new wr0(this.a, this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new wr0(this.a, this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        tu4 tu4Var = this.a.e;
        w23 w23Var = (w23) tu4Var;
        w23Var.a(this.b, new Exception(this.b));
        return y44.a;
    }
}
