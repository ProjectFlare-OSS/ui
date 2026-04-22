package ads_mobile_sdk;

import android.net.Uri;
import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sp1 implements yi4 {
    public final e2 a;
    public final ki2 b;

    public sp1(e2 e2Var, ki2 ki2Var) {
        e2Var.getClass();
        ki2Var.getClass();
        this.a = e2Var;
        this.b = ki2Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        String str = (String) map.get("u");
        y44 y44Var = y44.a;
        if (str == null || str.length() == 0) {
            r33.a("Impression URL in native GMSG is null or empty", null, 6);
            return y44Var;
        }
        ki2 ki2Var = this.b;
        Uri uri = Uri.parse(str);
        e2 e2Var = this.a;
        Boolean bool = Boolean.TRUE;
        new qd2();
        new e91();
        new eg2();
        new o6();
        ki2Var.getClass();
        uri.getClass();
        ki2Var.c.a(uri, ki2Var.a, ki2Var.b, e2Var, bool, null);
        return y44Var;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_NATIVE_IMPRESSION_FLOW_CONTROL;
    }
}
