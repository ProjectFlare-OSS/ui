package ads_mobile_sdk;

import android.content.Context;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import defpackage.zs4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h9 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ zs4 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ k8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9(zs4 zs4Var, Context context, k8 k8Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = zs4Var;
        this.c = context;
        this.d = k8Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new h9(this.b, this.c, this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((h9) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                wx4.L(obj);
                return obj;
            }
            xw.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        wx4.L(obj);
        zs4 zs4Var = this.b;
        Context context = this.c;
        k8 k8Var = this.d;
        this.a = 1;
        Object objA = zs4Var.a(context, k8Var, this);
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        return objA == lf0Var ? lf0Var : objA;
    }
}
