package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f9 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ n9 b;
    public final /* synthetic */ Map.Entry c;
    public final /* synthetic */ defpackage.u33 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9(n9 n9Var, Map.Entry entry, defpackage.u33 u33Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = n9Var;
        this.c = entry;
        this.d = u33Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new f9(this.b, this.c, this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((f9) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            n9 n9Var = this.b;
            Object key = this.c.getKey();
            key.getClass();
            Object value = this.c.getValue();
            value.getClass();
            long j = this.d.a;
            this.a = 1;
            Object objA = n9.a(n9Var, (String) key, (k8) value, j, this);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (objA == lf0Var) {
                return lf0Var;
            }
        } else {
            if (i != 1) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wx4.L(obj);
        }
        return y44.a;
    }
}
