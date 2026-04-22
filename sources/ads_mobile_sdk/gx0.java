package ads_mobile_sdk;

import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gx0 implements yi4 {
    public final oh a;

    public gx0(oh ohVar) {
        ohVar.getClass();
        this.a = ohVar;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) throws Throwable {
        String str = (String) map.get("key");
        String str2 = (String) map.get("value");
        y44 y44Var = y44.a;
        if (str != null && str.length() != 0) {
            oh ohVar = this.a;
            ohVar.getClass();
            Object objA = oh.a(ohVar, str, str2, ee0Var);
            if (objA == defpackage.lf0.a) {
                return objA;
            }
        }
        return y44Var;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_IN_MEMORY_SDK_CORE_DATA;
    }
}
