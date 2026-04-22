package ads_mobile_sdk;

import defpackage.gr4;
import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i01 implements yi4 {
    public final gr4 a;

    public i01(gr4 gr4Var) {
        gr4Var.getClass();
        this.a = gr4Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        String str = (String) map.get("disabled");
        ((ni) this.a).a.set(!(str != null && Boolean.parseBoolean(str)));
        return y44.a;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_BACK_BUTTON;
    }
}
