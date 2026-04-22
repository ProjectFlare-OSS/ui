package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import org.chromium.net.CronetProvider;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a00 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ d00 b;
    public final /* synthetic */ CronetProvider c;
    public final /* synthetic */ defpackage.p70 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a00(d00 d00Var, CronetProvider cronetProvider, defpackage.p70 p70Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = d00Var;
        this.c = cronetProvider;
        this.d = p70Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new a00(this.b, this.c, this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((a00) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            d00 d00Var = this.b;
            CronetProvider cronetProvider = this.c;
            defpackage.p70 p70Var = this.d;
            this.a = 1;
            Object objA = d00.a(d00Var, cronetProvider, p70Var, this);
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
