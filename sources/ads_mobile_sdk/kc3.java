package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.gp4;
import defpackage.hw4;
import defpackage.mr4;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kc3 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;
    public final cw4 g;

    public kc3(cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, u90 u90Var, cw4 cw4Var4, cw4 cw4Var5, e41 e41Var) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = cw4Var3;
        this.d = u90Var;
        this.e = cw4Var4;
        this.f = cw4Var5;
        this.g = e41Var;
    }

    @Override // defpackage.nv4
    public final Object get() throws Throwable {
        defpackage.kf0 kf0Var = (defpackage.kf0) this.a.get();
        gc3 gc3Var = (gc3) this.b.get();
        gf0 gf0Var = (gf0) this.c.get();
        Optional optional = (Optional) this.d.get();
        mr4 mr4Var = (mr4) this.e.get();
        cm0 cm0Var = (cm0) this.f.get();
        rh2 rh2Var = (rh2) this.g.get();
        kf0Var.getClass();
        gc3Var.getClass();
        gf0Var.getClass();
        optional.getClass();
        mr4Var.getClass();
        cm0Var.getClass();
        rh2Var.getClass();
        gp4 gp4Var = new gp4(kf0Var, gc3Var, gf0Var, mr4Var, cm0Var, rh2Var);
        bs0 bs0Var = (bs0) optional.orElse(null);
        gp4Var.b(bs0Var);
        if (bs0Var != null) {
            gp4Var.a(bs0Var);
        }
        return gp4Var;
    }
}
