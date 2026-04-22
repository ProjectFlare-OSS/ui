package ads_mobile_sdk;

import defpackage.wr4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l01 implements wr4 {
    public final t11 a;

    public l01(t11 t11Var) {
        t11Var.getClass();
        this.a = t11Var;
    }

    @Override // defpackage.wr4
    public final Object a(defpackage.fq1 fq1Var, defpackage.ee0 ee0Var) throws Throwable {
        String strS;
        try {
            fq1Var.getClass();
            strS = fq1Var.A("gesture").s();
            strS.getClass();
        } catch (Exception unused) {
            strS = "";
        }
        boolean zEquals = strS.equals("shake");
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        y44 y44Var = y44.a;
        if (zEquals) {
            t11 t11Var = this.a;
            k01 k01Var = k01.SHAKE;
            t11Var.getClass();
            Object objA = t11.a(t11Var, k01Var, ee0Var);
            return objA == lf0Var ? objA : y44Var;
        }
        boolean zEquals2 = strS.equals("flick");
        t11 t11Var2 = this.a;
        if (zEquals2) {
            k01 k01Var2 = k01.FLICK;
            t11Var2.getClass();
            Object objA2 = t11.a(t11Var2, k01Var2, ee0Var);
            return objA2 == lf0Var ? objA2 : y44Var;
        }
        k01 k01Var3 = k01.NONE;
        t11Var2.getClass();
        Object objA3 = t11.a(t11Var2, k01Var3, ee0Var);
        return objA3 == lf0Var ? objA3 : y44Var;
    }
}
