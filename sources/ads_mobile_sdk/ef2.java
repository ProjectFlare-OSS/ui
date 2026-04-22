package ads_mobile_sdk;

import defpackage.y44;
import defpackage.yi4;
import defpackage.z15;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ef2 implements yi4 {
    public final z15 a;

    public ef2(z15 z15Var) {
        z15Var.getClass();
        this.a = z15Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        Object objB;
        String str = (String) map.get("action");
        boolean zEquals = "pause".equals(str);
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        y44 y44Var = y44.a;
        if (!zEquals) {
            return ("resume".equals(str) && (objB = this.a.b(true, ee0Var)) == lf0Var) ? objB : y44Var;
        }
        Object objA = this.a.a(true, ee0Var);
        return objA == lf0Var ? objA : y44Var;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_NAME_REFRESH;
    }
}
