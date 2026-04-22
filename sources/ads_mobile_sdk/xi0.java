package ads_mobile_sdk;

import android.net.Uri;
import defpackage.a73;
import defpackage.is3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xi0 implements defpackage.hm1 {
    public final wi0 a;
    public final cm0 b;

    public xi0(wi0 wi0Var, cm0 cm0Var) {
        wi0Var.getClass();
        cm0Var.getClass();
        this.a = wi0Var;
        this.b = cm0Var;
    }

    @Override // defpackage.hm1
    public final a73 intercept(defpackage.gm1 gm1Var) {
        gm1Var.getClass();
        defpackage.v13 v13Var = (defpackage.v13) gm1Var;
        Uri.Builder builderAppendQueryParameter = Uri.parse(is3.I(v13Var.e.a.i, this.b.E(), this.a.c)).buildUpon().appendQueryParameter("gmp_app_id", this.a.a).appendQueryParameter("fbs_aiid", this.a.b);
        if (builderAppendQueryParameter.build().getQueryParameter("fbs_aeid") == null) {
            builderAppendQueryParameter.appendQueryParameter("fbs_aeid", this.a.c);
        }
        Uri uriBuild = builderAppendQueryParameter.build();
        defpackage.r53 r53Var = new defpackage.r53();
        String string = uriBuild.toString();
        string.getClass();
        r53Var.e(string);
        return v13Var.b(r53Var.a());
    }
}
