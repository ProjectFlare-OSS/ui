package ads_mobile_sdk;

import android.os.Build;
import defpackage.mr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k4 extends qo {
    public final je0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(cm0 cm0Var, je0 je0Var, defpackage.kf0 kf0Var, mr4 mr4Var, kk2 kk2Var, x xVar) {
        super(mr4Var, kf0Var, kk2Var, cm0Var, xVar);
        cm0Var.getClass();
        je0Var.getClass();
        kf0Var.getClass();
        mr4Var.getClass();
        kk2Var.getClass();
        xVar.getClass();
        this.l = je0Var;
    }

    @Override // defpackage.zi4
    public final oq0 a() {
        return oq0.AD_SERVICES_EXTENSION_VERSION;
    }

    @Override // defpackage.zi4
    public final Object c(defpackage.ee0 ee0Var) {
        int iIntValue;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            iIntValue = ((Number) this.l.l.getValue()).intValue();
        } else {
            cm0 cm0Var = this.f;
            cm0Var.getClass();
            iIntValue = (!((Boolean) cm0Var.a("gads:attribution_reporting_for_android_s:enabled", Boolean.FALSE, vl.b)).booleanValue() || i < 31) ? 0 : ((Number) this.l.l.getValue()).intValue();
        }
        return new op0(new j4(iIntValue));
    }
}
