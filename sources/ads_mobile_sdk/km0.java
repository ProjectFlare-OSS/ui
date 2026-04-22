package ads_mobile_sdk;

import android.util.Log;
import defpackage.is3;
import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class km0 implements yi4 {
    public final defpackage.kf0 a;

    public km0(defpackage.kf0 kf0Var) {
        kf0Var.getClass();
        this.a = kf0Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        String str = (String) map.get("height");
        Integer numL = str != null ? is3.L(str) : null;
        if (numL != null && bs0Var.a() != numL.intValue()) {
            bs0Var.a(numL.intValue());
            Log.v("GoogleMobileAds", "New fluid height: " + numL);
            r33.a(this.a, new jm0(bs0Var, null));
        }
        return y44.a;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_FLUID_HEIGHT;
    }
}
