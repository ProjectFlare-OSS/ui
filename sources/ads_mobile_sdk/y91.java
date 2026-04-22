package ads_mobile_sdk;

import android.widget.RelativeLayout;
import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y91 implements yi4 {
    public final zj0 a;

    public y91(zj0 zj0Var) {
        zj0Var.getClass();
        this.a = zj0Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        boolean zEquals = "1".equals(map.get("transparentBackground"));
        zj0 zj0Var = this.a;
        RelativeLayout relativeLayout = zj0Var.p;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(zEquals ? 0 : -16777216);
        }
        zj0Var.v = zEquals;
        return y44.a;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_INTERSTITIAL_PROPERTIES;
    }
}
