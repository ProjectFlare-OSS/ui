package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.e73;
import defpackage.kz4;
import defpackage.s82;
import defpackage.sp3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v41 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ip0 e;
    public final /* synthetic */ e73 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v41(String str, String str2, Object obj, defpackage.ee0 ee0Var, ip0 ip0Var, e73 e73Var) {
        super(2, ee0Var);
        this.b = str;
        this.c = str2;
        this.d = obj;
        this.e = ip0Var;
        this.f = e73Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new v41(this.b, this.c, this.d, ee0Var, this.e, this.f);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((v41) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            sp3 sp3Var = fp0.a;
            s82.x("Invoking function [", this.b, "] on listener [", this.c, "]");
            kz4 kz4Var = (kz4) this.d;
            ip0 ip0Var = this.e;
            e73 e73Var = this.f;
            this.a = 1;
            Object objA = kz4Var.a(ip0Var, e73Var, this);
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
