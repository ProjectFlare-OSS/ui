package ads_mobile_sdk;

import defpackage.mk5;
import defpackage.ow;
import defpackage.po4;
import defpackage.y44;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kt1 implements po4 {
    public final vh1 a;
    public final Optional b;
    public final defpackage.kf0 c;

    public kt1(vh1 vh1Var, Optional optional, defpackage.kf0 kf0Var) {
        vh1Var.getClass();
        optional.getClass();
        kf0Var.getClass();
        this.a = vh1Var;
        this.b = optional;
        this.c = kf0Var;
    }

    @Override // defpackage.po4
    public final Object b(f93 f93Var, defpackage.ee0 ee0Var) {
        h93 h93Var;
        bs0 bs0Var = (bs0) ow.w(this.b);
        y44 y44Var = y44.a;
        if (bs0Var == null || ((h93Var = f93Var.a) != h93.LAYOUT && h93Var != h93.STATE)) {
            return y44Var;
        }
        mk5.T(this.c, null, new jt1(this, bs0Var, null), 3);
        return y44Var;
    }
}
