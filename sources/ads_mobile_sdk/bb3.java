package ads_mobile_sdk;

import defpackage.mk5;
import defpackage.ow;
import defpackage.qv4;
import defpackage.y44;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bb3 implements qv4 {
    public final Optional a;
    public final defpackage.kf0 b;
    public final cm0 c;

    public bb3(Optional optional, defpackage.kf0 kf0Var, cm0 cm0Var) {
        optional.getClass();
        kf0Var.getClass();
        cm0Var.getClass();
        this.a = optional;
        this.b = kf0Var;
        this.c = cm0Var;
    }

    @Override // defpackage.qv4
    public final y44 a(boolean z) {
        bs0 bs0Var;
        cm0 cm0Var = this.c;
        cm0Var.getClass();
        boolean zBooleanValue = ((Boolean) cm0Var.a("gads:pause_webview_when_not_visible", Boolean.TRUE, vl.b)).booleanValue();
        y44 y44Var = y44.a;
        if (zBooleanValue && (bs0Var = (bs0) ow.w(this.a)) != null) {
            defpackage.kf0 kf0Var = this.b;
            defpackage.zv0 zv0Var = defpackage.zv0.a;
            if (z) {
                za3 za3Var = new za3(bs0Var, null);
                kf0Var.getClass();
                mk5.T(kf0Var, zv0Var, new q33(za3Var, null), 2);
                return y44Var;
            }
            ab3 ab3Var = new ab3(bs0Var, null);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0Var, new q33(ab3Var, null), 2);
        }
        return y44Var;
    }
}
