package ads_mobile_sdk;

import android.os.Bundle;
import defpackage.iv4;
import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w2 implements yi4 {
    public final y2 a;
    public final iv4 b;

    public w2(y2 y2Var, iv4 iv4Var) {
        y2Var.getClass();
        iv4Var.getClass();
        this.a = y2Var;
        this.b = iv4Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        String str = (String) map.get("info");
        if (str == null) {
            str = "";
        }
        Bundle bundleA = xc1.a(str);
        y44 y44Var = y44.a;
        if (bundleA == null) {
            r33.a("Unable to parse ad metadata info: ".concat(str), null, 6);
            return y44Var;
        }
        this.a.a(bundleA);
        this.b.a(bundleA, ee0Var);
        return y44Var;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_AD_METADATA_CHANGED;
    }
}
