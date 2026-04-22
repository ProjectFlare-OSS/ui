package ads_mobile_sdk;

import android.content.Context;
import android.content.Intent;
import defpackage.a44;
import defpackage.bs3;
import defpackage.n52;
import defpackage.tu4;
import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cp implements yi4 {
    public final Context a;
    public final tu4 b;

    public cp(Context context, tu4 tu4Var) {
        context.getClass();
        tu4Var.getClass();
        this.a = context;
        this.b = tu4Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) throws Throwable {
        int i;
        Object objResolveActivity;
        String str = (String) map.get("data");
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        Object obj = y44.a;
        if (str == null) {
            r33.a("Missing data argument for canOpenIntents gmsg", null, 6);
            Object objA = bs0Var.a(new defpackage.fq1(), "openableIntents", ee0Var);
            return objA == lf0Var ? objA : obj;
        }
        try {
            defpackage.pp1 pp1VarD = xc1.d((defpackage.fq1) new com.google.gson.a().d(str, new a44(defpackage.fq1.class)), "intents");
            if (pp1VarD == null) {
                r33.a("Missing intents parameter for canOpenIntents gmsg", null, 6);
                Object objA2 = bs0Var.a(new defpackage.fq1(), "openableIntents", ee0Var);
                return objA2 == lf0Var ? objA2 : obj;
            }
            defpackage.fq1 fq1Var = new defpackage.fq1();
            int i2 = 0;
            for (int size = pp1VarD.a.size(); i2 < size; size = i) {
                defpackage.fq1 fq1VarA = xc1.a(pp1VarD, i2);
                if (fq1VarA == null) {
                    i = size;
                } else {
                    String strA = xc1.a(fq1VarA, "id", "");
                    Intent intent = (Intent) n52.e(xc1.a(fq1VarA, "intent_url", ""), new bp(this));
                    if (intent == null) {
                        intent = new Intent();
                        n52.e(xc1.a(fq1VarA, "u", ""), new wo(intent));
                        n52.e(xc1.a(fq1VarA, "i", ""), new xo(intent));
                        n52.e(xc1.a(fq1VarA, "m", ""), new yo(intent));
                        n52.e(xc1.a(fq1VarA, "p", ""), new zo(intent));
                        n52.e(xc1.a(fq1VarA, "c", ""), new ap(intent));
                    }
                    try {
                        objResolveActivity = this.a.getPackageManager().resolveActivity(intent, 65536);
                        i = size;
                    } catch (Exception e) {
                        i = size;
                        ((w23) this.b).a("Failed resolving intent: " + intent, e);
                        objResolveActivity = obj;
                    }
                    fq1Var.v(strA, Boolean.valueOf(objResolveActivity != null));
                }
                i2++;
            }
            String str2 = (String) map.get("ad_mid");
            if (str2 != null && !bs3.U(str2)) {
                fq1Var.w("ad_mid", str2);
            }
            Object objA3 = bs0Var.a(fq1Var, "openableIntents", ee0Var);
            return objA3 == lf0Var ? objA3 : obj;
        } catch (Exception e2) {
            r33.a("Invalid JSON data for canOpenIntents gmsg", e2, 4);
            ((w23) this.b).a("Invalid JSON data for canOpenIntents gmsg", e2);
            Object objA4 = bs0Var.a(new defpackage.fq1(), "openableIntents", ee0Var);
            return objA4 == lf0Var ? objA4 : obj;
        }
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_CAN_OPEN_INTENTS;
    }
}
