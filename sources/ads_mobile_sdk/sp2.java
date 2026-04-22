package ads_mobile_sdk;

import defpackage.mk5;
import defpackage.y44;
import defpackage.ye0;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sp2 implements yi4 {
    public final ye0 a;
    public final tl1 b;
    public final nt1 c;

    public sp2(ye0 ye0Var, tl1 tl1Var, nt1 nt1Var) {
        ye0Var.getClass();
        tl1Var.getClass();
        nt1Var.getClass();
        this.a = ye0Var;
        this.b = tl1Var;
        this.c = nt1Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        Object objP0;
        bs0 bs0Var2 = (bs0) this.b.d.get();
        return (bs0Var2 == null || (objP0 = mk5.p0(this.a, new rp2(this, bs0Var2, null), ee0Var)) != defpackage.lf0.a) ? y44.a : objP0;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_SHOW_OVERLAY;
    }
}
