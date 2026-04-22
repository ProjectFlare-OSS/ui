package ads_mobile_sdk;

import android.content.Context;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g53 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ h53 a;
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g53(h53 h53Var, Context context, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = h53Var;
        this.b = context;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new g53(this.a, this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new g53(this.a, this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        h53 h53Var = this.a;
        Context context = this.b;
        int i = h53.W;
        h53Var.a(context);
        return y44.a;
    }
}
