package ads_mobile_sdk;

import android.content.Context;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p50 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ q50 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p50(q50 q50Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = q50Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new p50(this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new p50(this.a, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        String strB;
        wx4.L(obj);
        o50 o50Var = this.a.c;
        o50Var.f.getAndSet(true);
        Context context = o50Var.a;
        if (o50Var.e == null && (strB = defpackage.si0.b(context)) != null && !strB.equals(context.getPackageName())) {
            defpackage.si0.a(context, strB, o50Var);
        }
        return y44.a;
    }
}
