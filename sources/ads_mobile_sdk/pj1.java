package ads_mobile_sdk;

import defpackage.bs3;
import defpackage.dx4;
import defpackage.mk5;
import defpackage.y44;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pj1 {
    public final vh1 a;
    public final defpackage.kf0 b;

    public pj1(vh1 vh1Var, defpackage.kf0 kf0Var) {
        vh1Var.getClass();
        kf0Var.getClass();
        this.a = vh1Var;
        this.b = kf0Var;
    }

    public final y44 a(Map map, bs0 bs0Var) {
        String lowerCase;
        Boolean boolH0;
        dx4 dx4Var = bs0Var.m;
        y44 y44Var = y44.a;
        if (dx4Var == null) {
            mk5.T(this.b, null, new nj1(this, bs0Var, null), 3);
            return y44Var;
        }
        String str = (String) map.get("forceOrientation");
        String str2 = (String) map.get("allowOrientationChange");
        boolean zBooleanValue = (str2 == null || (boolH0 = bs3.h0(str2)) == null) ? true : boolH0.booleanValue();
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        mk5.T(this.b, null, new oj1(dx4Var, defpackage.um1.d(lowerCase, "landscape") ? 6 : defpackage.um1.d(lowerCase, "portrait") ? 7 : zBooleanValue ? -1 : 14, null), 3);
        return y44Var;
    }
}
