package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.i04;
import defpackage.j04;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import org.chromium.net.CronetEngine;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uz extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ xz c;
    public final /* synthetic */ uv0 d;
    public final /* synthetic */ CronetEngine e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz(long j, xz xzVar, uv0 uv0Var, CronetEngine cronetEngine, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = j;
        this.c = xzVar;
        this.d = uv0Var;
        this.e = cronetEngine;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new uz(this.b, this.c, this.d, this.e, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((uz) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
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
        long j = this.b;
        tz tzVar = new tz(this.c, this.d, this.e, null);
        this.a = 1;
        if (j <= 0) {
            throw new i04("Timed out immediately", null);
        }
        Object objW = defpackage.rd.w(new j04(j, this), tzVar);
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        return objW == lf0Var ? lf0Var : objW;
    }
}
