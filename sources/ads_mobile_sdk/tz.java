package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import org.chromium.net.CronetEngine;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tz extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ xz b;
    public final /* synthetic */ uv0 c;
    public final /* synthetic */ CronetEngine d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz(xz xzVar, uv0 uv0Var, CronetEngine cronetEngine, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = xzVar;
        this.c = uv0Var;
        this.d = cronetEngine;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new tz(this.b, this.c, this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((tz) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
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
        xz xzVar = this.b;
        uv0 uv0Var = this.c;
        CronetEngine cronetEngine = this.d;
        this.a = 1;
        Object objA = xzVar.a(uv0Var, cronetEngine, this);
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        return objA == lf0Var ? lf0Var : objA;
    }
}
