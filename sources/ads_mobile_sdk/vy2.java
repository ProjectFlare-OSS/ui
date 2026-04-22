package ads_mobile_sdk;

import defpackage.bs3;
import defpackage.wr4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vy2 implements wr4 {
    public final t11 a;

    public vy2(t11 t11Var) {
        t11Var.getClass();
        this.a = t11Var;
    }

    @Override // defpackage.wr4
    public final Object a(defpackage.fq1 fq1Var, defpackage.ee0 ee0Var) throws Throwable {
        String strS;
        try {
            fq1Var.getClass();
            strS = fq1Var.A("test_mode_enabled").s();
            strS.getClass();
        } catch (Exception unused) {
            strS = "";
        }
        boolean zU = bs3.U(strS);
        y44 y44Var = y44.a;
        if (!zU) {
            t11 t11Var = this.a;
            boolean z = Boolean.parseBoolean(strS);
            t11Var.getClass();
            Object objA = t11.a(t11Var, z, ee0Var);
            if (objA == defpackage.lf0.a) {
                return objA;
            }
        }
        return y44Var;
    }
}
