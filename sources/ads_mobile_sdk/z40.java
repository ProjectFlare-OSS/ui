package ads_mobile_sdk;

import defpackage.mk5;
import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z40 implements yi4 {
    public final defpackage.kf0 a;

    public z40(defpackage.kf0 kf0Var) {
        kf0Var.getClass();
        this.a = kf0Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        boolean zD = defpackage.um1.d(map.get("custom_close"), "1");
        defpackage.kf0 kf0Var = this.a;
        y40 y40Var = new y40(bs0Var, zD, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(y40Var, null), 2);
        return y44.a;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_CUSTOM_CLOSE;
    }
}
