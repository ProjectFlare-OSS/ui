package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.f6;
import defpackage.q81;
import defpackage.wx4;
import defpackage.xv4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wi2 extends dv3 implements q81 {
    public final /* synthetic */ rd2 a;
    public final /* synthetic */ f6 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi2(rd2 rd2Var, f6 f6Var, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.a = rd2Var;
        this.b = f6Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return new wi2(this.a, this.b, (defpackage.ee0) obj).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        this.a.a((xv4) new g91(this.b, vi2.a), false);
        return y44.a;
    }
}
