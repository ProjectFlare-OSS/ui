package ads_mobile_sdk;

import defpackage.bs3;
import defpackage.mk5;
import defpackage.sp3;
import defpackage.y44;
import defpackage.ye0;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w83 implements yi4 {
    public final ye0 a;

    public w83(ye0 ye0Var) {
        ye0Var.getClass();
        this.a = ye0Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) throws Throwable {
        String str = (String) map.get("action");
        y44 y44Var = y44.a;
        if (str == null || bs3.U(str)) {
            r33.a("Action is missing from a video GMSG: " + map, null, 6);
            return y44Var;
        }
        sp3 sp3Var = fp0.a;
        fp0.b("Handling \"" + str + "\" video GMSG", null);
        zs0 zs0VarD = bs0Var.d();
        if (zs0VarD == null) {
            return y44Var;
        }
        int iHashCode = str.hashCode();
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        if (iHashCode != 114148) {
            if (iHashCode != 3532159) {
                if (iHashCode == 1762557398 && str.equals("timeupdate")) {
                    Object objP0 = mk5.p0(this.a, new t83(map, zs0VarD, null), ee0Var);
                    return objP0 == lf0Var ? objP0 : y44Var;
                }
            } else if (str.equals("skip")) {
                Object objP02 = mk5.p0(this.a, new u83(zs0VarD, null), ee0Var);
                return objP02 == lf0Var ? objP02 : y44Var;
            }
        } else if (str.equals("src")) {
            Object objP03 = mk5.p0(this.a, new v83(map, zs0VarD, null), ee0Var);
            return objP03 == lf0Var ? objP03 : y44Var;
        }
        r33.a("Unhandled video GMSG: " + map, null, 6);
        return y44Var;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_VIDEO;
    }

    @Override // defpackage.yi4
    public final boolean c() {
        return true;
    }
}
