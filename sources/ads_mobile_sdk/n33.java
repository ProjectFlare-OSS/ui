package ads_mobile_sdk;

import defpackage.ep0;
import defpackage.mr4;
import defpackage.yk4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n33 {
    public final yk4 a;
    public final mr4 b;

    public n33(mr4 mr4Var, yk4 yk4Var) {
        this.a = yk4Var;
        this.b = mr4Var;
    }

    public final defpackage.my1 a(zg0 zg0Var, defpackage.my1 my1Var) {
        o23 o23Var = new o23(zg0Var, this.b, this.a);
        o23Var.b();
        my1Var.a(new defpackage.t91(0, my1Var, new m33(o23Var)), ep0.a);
        return my1Var;
    }

    public final void b(zg0 zg0Var) {
        ((fe1) this.a).a(zg0Var.a, -1L, null, null);
    }

    public final o23 a(zg0 zg0Var) {
        return new o23(zg0Var, this.b, this.a);
    }

    public final void a(zg0 zg0Var, Runnable runnable) {
        try {
            new o23(zg0Var, this.b, this.a).b();
            runnable.run();
        } finally {
        }
    }
}
