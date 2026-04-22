package defpackage;

import ads_mobile_sdk.bs0;
import ads_mobile_sdk.fp0;
import ads_mobile_sdk.kq0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ax4 implements yi4 {
    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, ee0 ee0Var) {
        sp3 sp3Var = fp0.a;
        fp0.b("Received log message: " + map.get("string"), null);
        return y44.a;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_LOG;
    }
}
