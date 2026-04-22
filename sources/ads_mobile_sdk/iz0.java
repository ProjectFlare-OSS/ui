package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class iz0 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;

    public iz0(cw4 cw4Var, ad0 ad0Var, cw4 cw4Var2, cw4 cw4Var3, cw4 cw4Var4) {
        this.a = cw4Var;
        this.b = ad0Var;
        this.c = cw4Var2;
        this.d = cw4Var3;
        this.e = cw4Var4;
    }

    @Override // defpackage.nv4
    public final Object get() {
        d83 d83Var = (d83) this.a.get();
        defpackage.kf0 kf0Var = (defpackage.kf0) this.b.get();
        defpackage.kf0 kf0Var2 = (defpackage.kf0) this.c.get();
        kk2 kk2Var = (kk2) this.d.get();
        cm0 cm0Var = (cm0) this.e.get();
        d83Var.getClass();
        kf0Var.getClass();
        kf0Var2.getClass();
        kk2Var.getClass();
        cm0Var.getClass();
        return new tx0(d83Var, kf0Var, kf0Var2, kk2Var, cm0Var);
    }
}
