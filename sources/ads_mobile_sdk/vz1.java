package ads_mobile_sdk;

import defpackage.zi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vz1 implements zi4 {
    public final ex1 a;
    public final String b;
    public final cm0 c;
    public final dr0 d;

    public vz1(ex1 ex1Var, String str, cm0 cm0Var, dr0 dr0Var) {
        ex1Var.getClass();
        str.getClass();
        cm0Var.getClass();
        dr0Var.getClass();
        this.a = ex1Var;
        this.b = str;
        this.c = cm0Var;
        this.d = dr0Var;
    }

    @Override // defpackage.zi4
    public final oq0 a() {
        return oq0.OMID;
    }

    @Override // defpackage.zi4
    public final Object c(defpackage.ee0 ee0Var) {
        String strB;
        String str;
        if (defpackage.l50.L(this.c.S(), this.a.b()) && this.d.c()) {
            strB = null;
            str = null;
        } else {
            strB = this.a.b();
            str = this.c.U() + this.b;
        }
        return new op0(new uz1(this.a.b(), strB, str));
    }
}
