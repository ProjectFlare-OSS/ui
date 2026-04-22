package ads_mobile_sdk;

import defpackage.bs3;
import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j31 implements yi4 {
    public final t11 a;

    public j31(t11 t11Var) {
        t11Var.getClass();
        this.a = t11Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) throws Throwable {
        String str = (String) map.get("persistentData");
        y44 y44Var = y44.a;
        if (str != null && !bs3.U(str)) {
            t11 t11Var = this.a;
            t11Var.getClass();
            Object objB = t11.b(t11Var, str, ee0Var);
            if (objB == defpackage.lf0.a) {
                return objB;
            }
        }
        return y44Var;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_INSPECTOR_UI_STORAGE;
    }
}
