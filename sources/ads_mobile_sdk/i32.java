package ads_mobile_sdk;

import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i32 implements yi4 {
    public final ll0 a;

    public i32(ll0 ll0Var) {
        ll0Var.getClass();
        this.a = ll0Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) throws Throwable {
        String str = (String) map.get("key");
        String str2 = (String) map.get("state");
        y44 y44Var = y44.a;
        if (str != null && str.length() != 0) {
            ll0 ll0Var = this.a;
            ll0Var.getClass();
            Object objA = ll0.a(ll0Var, str, str2, ee0Var);
            if (objA == defpackage.lf0.a) {
                return objA;
            }
        }
        return y44Var;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_PERSISTENT_SDK_CORE_DATA;
    }
}
