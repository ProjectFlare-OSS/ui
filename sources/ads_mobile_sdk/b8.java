package ads_mobile_sdk;

import android.view.View;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.mi4;
import defpackage.mr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b8 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;
    public final cw4 g;

    public b8(cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, e41 e41Var, cw4 cw4Var4, cw4 cw4Var5, e41 e41Var2) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = cw4Var3;
        this.d = e41Var;
        this.e = cw4Var4;
        this.f = cw4Var5;
        this.g = e41Var2;
    }

    @Override // defpackage.nv4
    public final Object get() throws Throwable {
        defpackage.kf0 kf0Var = (defpackage.kf0) this.a.get();
        v7 v7Var = (v7) this.b.get();
        gf0 gf0Var = (gf0) this.c.get();
        View view = (View) this.d.get();
        mr4 mr4Var = (mr4) this.e.get();
        cm0 cm0Var = (cm0) this.f.get();
        rh2 rh2Var = (rh2) this.g.get();
        kf0Var.getClass();
        v7Var.getClass();
        gf0Var.getClass();
        view.getClass();
        mr4Var.getClass();
        cm0Var.getClass();
        rh2Var.getClass();
        mi4 mi4Var = new mi4(kf0Var, v7Var, gf0Var, mr4Var, cm0Var, rh2Var);
        mi4Var.b(view);
        mi4Var.a(view);
        return mi4Var;
    }
}
