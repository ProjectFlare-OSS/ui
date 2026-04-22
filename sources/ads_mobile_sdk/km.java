package ads_mobile_sdk;

import android.content.Context;
import android.os.BatteryManager;
import defpackage.mr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class km extends qo {
    public final BatteryManager l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km(cm0 cm0Var, Context context, defpackage.kf0 kf0Var, mr4 mr4Var, kk2 kk2Var, x xVar) {
        super(mr4Var, kf0Var, kk2Var, cm0Var, xVar);
        cm0Var.getClass();
        context.getClass();
        kf0Var.getClass();
        mr4Var.getClass();
        kk2Var.getClass();
        xVar.getClass();
        this.l = (BatteryManager) context.getSystemService(BatteryManager.class);
    }

    @Override // defpackage.zi4
    public final oq0 a() {
        return oq0.BATTERY;
    }

    @Override // defpackage.zi4
    public final Object c(defpackage.ee0 ee0Var) {
        return new op0(new jm(((double) this.l.getIntProperty(4)) / 100.0d, this.l.isCharging()));
    }
}
