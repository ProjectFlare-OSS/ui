package ads_mobile_sdk;

import defpackage.mp4;
import defpackage.sp3;
import defpackage.y44;
import defpackage.y73;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oi2 implements yi4 {
    public final mp4 a;
    public final h1 b;

    public oi2(mp4 mp4Var, h1 h1Var) {
        mp4Var.getClass();
        h1Var.getClass();
        this.a = mp4Var;
        this.b = h1Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        y44 y44VarA;
        String str = (String) map.get("action");
        y44 y44Var = y44.a;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 98615580) {
                if (iHashCode != 1385608094) {
                    if (iHashCode == 2098866301 && str.equals("video_complete")) {
                        this.a.f(ee0Var);
                        return y44Var;
                    }
                } else if (str.equals("video_start")) {
                    this.a.k(ee0Var);
                    return y44Var;
                }
            } else if (str.equals("grant") && (y44VarA = a(map, ee0Var)) == defpackage.lf0.a) {
                return y44VarA;
            }
        }
        return y44Var;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_REWARD;
    }

    public final y44 a(Map map, defpackage.ee0 ee0Var) {
        y73 y73Var = this.b.i0;
        y44 y44Var = y44.a;
        if (y73Var != null) {
            this.a.a(y73Var, ee0Var);
            return y44Var;
        }
        int i = 1;
        try {
            String str = (String) map.get("amount");
            if (str != null) {
                i = Integer.parseInt(str);
            }
        } catch (NumberFormatException e) {
            sp3 sp3Var = fp0.a;
            fp0.c("Unable to parse reward amount: " + e, null);
        }
        String str2 = (String) map.get("type");
        if (str2 == null) {
            str2 = "";
        }
        this.a.a(new ni2(str2, i), ee0Var);
        return y44Var;
    }
}
