package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ml1 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ defpackage.fq1 a;
    public final /* synthetic */ cl1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml1(defpackage.fq1 fq1Var, cl1 cl1Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = fq1Var;
        this.b = cl1Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new ml1(this.a, this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new ml1(this.a, this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        String strS;
        wx4.L(obj);
        defpackage.fq1 fq1Var = this.a;
        if (fq1Var == null) {
            strS = "";
        } else {
            try {
                strS = fq1Var.A("watermark_overlay_png_base64").s();
                strS.getClass();
            } catch (Exception unused) {
                strS = "";
            }
        }
        this.b.v = strS;
        return y44.a;
    }
}
