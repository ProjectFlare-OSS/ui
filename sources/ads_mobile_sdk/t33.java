package ads_mobile_sdk;

import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t33 implements yi4 {
    public final nt1 a;

    public t33(nt1 nt1Var) {
        nt1Var.getClass();
        this.a = nt1Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) throws Throwable {
        nt1 nt1Var = this.a;
        nt1Var.g.getAndSet(true);
        Object objA = nt1Var.a(ee0Var);
        y44 y44Var = y44.a;
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        if (objA != lf0Var) {
            objA = y44Var;
        }
        return objA == lf0Var ? objA : y44Var;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_TRACK_ACTIVE_VIEW_UNIT;
    }
}
