package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.q81;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z8 extends dv3 implements q81 {
    public int a;
    public final /* synthetic */ n9 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ k8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(n9 n9Var, String str, k8 k8Var, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.b = n9Var;
        this.c = str;
        this.d = k8Var;
    }

    public final defpackage.ee0 create(defpackage.ee0 ee0Var) {
        return new z8(this.b, this.c, this.d, ee0Var);
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return ((z8) create((defpackage.ee0) obj)).invokeSuspend(y44.a);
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
        n9 n9Var = this.b;
        String str = this.c;
        k8 k8Var = this.d;
        this.a = 1;
        Object objA = n9.a(n9Var, str, k8Var, this);
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        return objA == lf0Var ? lf0Var : objA;
    }
}
