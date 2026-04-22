package ads_mobile_sdk;

import defpackage.ol3;
import defpackage.zi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lm2 implements zi4 {
    public final ol3 a;

    public lm2(ol3 ol3Var) {
        ol3Var.getClass();
        this.a = ol3Var;
    }

    @Override // defpackage.zi4
    public final oq0 a() {
        return oq0.SCAR_SIGNAL_TYPE;
    }

    @Override // defpackage.zi4
    public final Object c(defpackage.ee0 ee0Var) {
        return new op0(new km2(this.a.j));
    }
}
