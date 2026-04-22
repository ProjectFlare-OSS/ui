package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.wx4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hr implements hw4 {
    public final cw4 a;
    public final cw4 b;

    public hr(cw4 cw4Var, cw4 cw4Var2) {
        this.a = cw4Var;
        this.b = cw4Var2;
    }

    @Override // defpackage.nv4
    public final Object get() {
        v43 v43Var = (v43) this.a.get();
        cm0 cm0Var = (cm0) this.b.get();
        v43Var.getClass();
        cm0Var.getClass();
        ur2 ur2Var = ur2.REQUIRED;
        zq2 zq2Var = zq2.SEQUENTIAL;
        ys2 ys2Var = ys2.BACKGROUND;
        return new ro(v43Var, wx4.g(cm0Var, oq0.TRUSTLESS_TOKEN));
    }
}
