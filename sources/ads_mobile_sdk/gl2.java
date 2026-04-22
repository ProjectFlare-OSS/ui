package ads_mobile_sdk;

import android.os.Bundle;
import android.os.SystemClock;
import defpackage.as4;
import defpackage.dv3;
import defpackage.lj4;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y25;
import defpackage.y44;
import defpackage.zs4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gl2 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ il2 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Bundle e;
    public final /* synthetic */ Bundle f;
    public final /* synthetic */ defpackage.k6 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl2(Bundle bundle, Bundle bundle2, defpackage.k6 k6Var, il2 il2Var, String str, String str2, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = il2Var;
        this.c = str;
        this.d = str2;
        this.e = bundle;
        this.f = bundle2;
        this.g = k6Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new gl2(this.e, this.f, this.g, this.b, this.c, this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((gl2) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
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
        il2 il2Var = this.b;
        String str = this.c;
        this.a = 1;
        zs4 zs4VarA = lj4.a(il2Var.e, str, true, null, 12);
        defpackage.rz rzVar = new defpackage.rz(1, y25.t(this));
        rzVar.t();
        int i2 = defpackage.es0.d;
        il2Var.b.getClass();
        as4.H(SystemClock.elapsedRealtime(), defpackage.gs0.MILLISECONDS);
        if (zs4VarA != null && (zs4VarA instanceof bl2)) {
            eg2 eg2Var = c33.a().a.c;
            ((bl2) zs4VarA).a.getVersionInfo();
            throw null;
        }
        rzVar.resumeWith(new tk2(str, null, null, "Adapter failed to instantiate.", new Integer(1), 78));
        Object objS = rzVar.s();
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        return objS == lf0Var ? lf0Var : objS;
    }
}
