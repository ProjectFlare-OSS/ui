package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.go4;
import defpackage.hw4;
import defpackage.ns4;
import defpackage.vr4;
import defpackage.wu4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g82 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;

    public g82(cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, cw4 cw4Var4, cw4 cw4Var5, e41 e41Var) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = cw4Var3;
        this.d = cw4Var4;
        this.e = cw4Var5;
        this.f = e41Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        vr4 vr4Var = (vr4) this.a.get();
        wu4 wu4Var = (wu4) this.b.get();
        go4 go4Var = (go4) this.c.get();
        n33 n33Var = (n33) this.d.get();
        ns4 ns4Var = (ns4) this.e.get();
        j5 j5Var = (j5) this.f.get();
        return new q73(vr4Var, wu4Var, go4Var, n33Var, ns4Var, j5Var.J().q(), j5Var.J().r(), j5Var.J().u());
    }
}
