package ads_mobile_sdk;

import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h73 implements yi4 {
    public final nt1 a;

    public h73(nt1 nt1Var) {
        nt1Var.getClass();
        this.a = nt1Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        this.a.g.getAndSet(false);
        return y44.a;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_UNTRACK_ACTIVE_VIEW_UNIT;
    }
}
