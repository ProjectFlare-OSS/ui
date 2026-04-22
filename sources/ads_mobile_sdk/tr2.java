package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.ol3;
import defpackage.wx4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tr2 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;

    public tr2(cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = cw4Var3;
    }

    @Override // defpackage.nv4
    public final Object get() {
        v43 v43Var = (v43) this.a.get();
        cm0 cm0Var = (cm0) this.b.get();
        ol3 ol3Var = (ol3) this.c.get();
        v43Var.getClass();
        cm0Var.getClass();
        ol3Var.getClass();
        ur2 ur2Var = ur2.REQUIRED;
        return new ro(v43Var, zq2.ASYNC, ys2.BACKGROUND, wx4.g(cm0Var, oq0.TRUSTLESS_TOKEN), new qr2(cm0Var, ol3Var));
    }
}
