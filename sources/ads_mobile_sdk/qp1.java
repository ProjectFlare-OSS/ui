package ads_mobile_sdk;

import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qp1 implements yi4 {
    public final e2 a;

    public qp1(e2 e2Var) {
        e2Var.getClass();
        this.a = e2Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        Object objQ = this.a.q(ee0Var);
        return objQ == defpackage.lf0.a ? objQ : y44.a;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_NATIVE_IMPRESSION;
    }
}
