package ads_mobile_sdk;

import defpackage.is3;
import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ro2 implements yi4 {
    public final t12 a;

    public ro2(t12 t12Var) {
        t12Var.getClass();
        this.a = t12Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        String str = (String) map.get("enabled");
        if (!is3.G(str, "true", true) && !is3.G(str, "false", true)) {
            return y44.a;
        }
        t12 t12Var = this.a;
        boolean z = Boolean.parseBoolean(str);
        t12Var.getClass();
        try {
            Object value = t12Var.e.getValue();
            value.getClass();
            ft0 ft0Var = (ft0) value;
            synchronized (ft0.class) {
                ft0Var.a.a(Boolean.valueOf(z), "paidv2_user_option");
            }
        } catch (Exception e) {
            r33.a("Exception while setting GpidV2 UserOption", e, 4);
        }
        return y44.a;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_SET_PAIDV2_PERSONALIZATION_ENABLED;
    }
}
