package ads_mobile_sdk;

import defpackage.gv4;
import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r0 implements yi4 {
    public final gv4 a;

    public r0(gv4 gv4Var) {
        gv4Var.getClass();
        this.a = gv4Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        String str = (String) map.get("disabled");
        this.a.a.set(!(str != null && Boolean.parseBoolean(str)));
        return y44.a;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_BACK_BUTTON;
    }
}
