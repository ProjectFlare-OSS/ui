package ads_mobile_sdk;

import defpackage.aq4;
import defpackage.dx4;
import defpackage.mk5;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ck0 implements aq4 {
    public final bs0 a;
    public final defpackage.kf0 b;

    public ck0(bs0 bs0Var, defpackage.kf0 kf0Var) {
        bs0Var.getClass();
        kf0Var.getClass();
        this.a = bs0Var;
        this.b = kf0Var;
    }

    @Override // defpackage.aq4
    public final Object c(defpackage.ee0 ee0Var) {
        dx4 dx4Var = this.a.m;
        if (dx4Var != null) {
            defpackage.kf0 kf0Var = this.b;
            bk0 bk0Var = new bk0(dx4Var, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(bk0Var, null), 2);
        }
        return y44.a;
    }
}
