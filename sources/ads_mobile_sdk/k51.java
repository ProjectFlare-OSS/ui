package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.js4;
import defpackage.s82;
import defpackage.sp3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k51 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ defpackage.rr e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k51(String str, String str2, Object obj, defpackage.ee0 ee0Var, defpackage.rr rrVar) {
        super(2, ee0Var);
        this.b = str;
        this.c = str2;
        this.d = obj;
        this.e = rrVar;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new k51(this.b, this.c, this.d, ee0Var, this.e);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((k51) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            sp3 sp3Var = fp0.a;
            s82.x("Invoking function [", this.b, "] on listener [", this.c, "]");
            js4 js4Var = (js4) this.d;
            defpackage.rr rrVar = this.e;
            this.a = 1;
            Object objA = js4Var.a(rrVar, this);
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
