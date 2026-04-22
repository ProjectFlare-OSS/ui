package ads_mobile_sdk;

import defpackage.a44;
import defpackage.dv3;
import defpackage.kk0;
import defpackage.n95;
import defpackage.ow;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hh extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ nh b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh(nh nhVar, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = nhVar;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new hh(this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new hh(this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        defpackage.fq1 fq1Var = null;
        y44 y44Var = y44.a;
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        if (i == 0) {
            wx4.L(obj);
            defpackage.i31 data = ((kk0) this.b.b.a.get()).getData();
            this.a = 1;
            obj = ow.r(data, this);
            if (obj != lf0Var) {
            }
            return lf0Var;
        }
        if (i != 1) {
            if (i == 2) {
                wx4.L(obj);
                return y44Var;
            }
            xw.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        wx4.L(obj);
        mg mgVar = (mg) obj;
        if (mgVar != null) {
            String strU = mgVar.u();
            strU.getClass();
            if (strU.length() != 0 && mgVar.v() >= 2) {
                cm0 cm0Var = this.b.d;
                cm0Var.getClass();
                if (!((Boolean) cm0Var.a("gads:app_settings_expiry_check_on_init:enabled", Boolean.FALSE, vl.b)).booleanValue() || this.b.a(mgVar)) {
                    try {
                        Object objD = new com.google.gson.a().d(mgVar.u(), new a44(defpackage.fq1.class));
                        objD.getClass();
                        fq1Var = (defpackage.fq1) objD;
                    } catch (Exception e) {
                        List list = n95.a(e, e).s;
                        String message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getName();
                        }
                        list.add(message);
                    }
                    if (fq1Var != null) {
                        nh nhVar = this.b;
                        this.a = 2;
                        if (nhVar.a(mgVar, fq1Var, this) == lf0Var) {
                            return lf0Var;
                        }
                    }
                }
            }
        }
        return y44Var;
    }
}
