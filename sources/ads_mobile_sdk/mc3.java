package ads_mobile_sdk;

import defpackage.mk5;
import defpackage.ow;
import defpackage.qv4;
import defpackage.y44;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mc3 implements qv4 {
    public final defpackage.kf0 a;
    public final Optional b;

    public mc3(defpackage.kf0 kf0Var, Optional optional) {
        kf0Var.getClass();
        optional.getClass();
        this.a = kf0Var;
        this.b = optional;
    }

    @Override // defpackage.qv4
    public final y44 a(boolean z) {
        bs0 bs0Var = (bs0) ow.w(this.b);
        y44 y44Var = y44.a;
        if (bs0Var == null) {
            return y44Var;
        }
        String str = z ? "1" : "0";
        defpackage.fq1 fq1Var = new defpackage.fq1();
        fq1Var.w("isVisible", str);
        mk5.T(this.a, null, new lc3(bs0Var, fq1Var, null), 3);
        return y44Var;
    }
}
