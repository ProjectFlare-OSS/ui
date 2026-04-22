package ads_mobile_sdk;

import defpackage.wr4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class to2 implements wr4 {
    public final fw a;

    public to2(fw fwVar) {
        fwVar.getClass();
        this.a = fwVar;
    }

    @Override // defpackage.wr4
    public final Object a(defpackage.fq1 fq1Var, defpackage.ee0 ee0Var) throws Throwable {
        Object objA;
        int length = xc1.a(fq1Var, "clear", "").length();
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        y44 y44Var = y44.a;
        if (length > 0) {
            Object objJ = this.a.j(ee0Var);
            return objJ == lf0Var ? objJ : y44Var;
        }
        String strA = xc1.a(fq1Var, "cookie", "");
        return (strA.length() <= 0 || (objA = this.a.a(strA, ee0Var)) != lf0Var) ? y44Var : objA;
    }
}
