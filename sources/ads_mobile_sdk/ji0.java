package ads_mobile_sdk;

import android.os.Bundle;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ji0 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ ki0 b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji0(ki0 ki0Var, Bundle bundle, String str, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = ki0Var;
        this.c = bundle;
        this.d = str;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new ji0(this.b, this.c, this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((ji0) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            pi0 pi0Var = this.b.b;
            mi0 mi0Var = mi0.d;
            Bundle bundle = this.c;
            String str = this.d;
            this.a = 1;
            pi0Var.getClass();
            y44 y44VarA = pi0.a(pi0Var, mi0Var, bundle, str);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (y44VarA == lf0Var) {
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
