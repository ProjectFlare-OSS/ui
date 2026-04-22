package ads_mobile_sdk;

import defpackage.c25;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.ow;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class aq1 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;

    public aq1(cw4 cw4Var, cw4 cw4Var2, ad0 ad0Var, cw4 cw4Var3) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = ad0Var;
        this.d = cw4Var3;
    }

    @Override // defpackage.nv4
    public final Object get() {
        kk2 kk2Var = (kk2) this.a.get();
        dr0 dr0Var = (dr0) this.b.get();
        defpackage.kf0 kf0Var = (defpackage.kf0) this.c.get();
        cm0 cm0Var = (cm0) this.d.get();
        kk2Var.getClass();
        dr0Var.getClass();
        kf0Var.getClass();
        cm0Var.getClass();
        return new c25(kk2Var, ow.b(), dr0Var, kf0Var, cm0Var);
    }
}
