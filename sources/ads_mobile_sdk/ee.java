package ads_mobile_sdk;

import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ee implements yi4 {
    public final e2 a;

    public ee(e2 e2Var) {
        e2Var.getClass();
        this.a = e2Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        String str = (String) map.get("name");
        y44 y44Var = y44.a;
        if (str == null) {
            fp0.c("App event with no name parameter.", null);
            return y44Var;
        }
        y44 y44VarA = this.a.a(str, (String) map.get("info"), ee0Var);
        return y44VarA == defpackage.lf0.a ? y44VarA : y44Var;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_APP_EVENT;
    }
}
