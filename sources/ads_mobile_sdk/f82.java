package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.xk4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f82 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;

    public f82(cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, e41 e41Var) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = cw4Var3;
        this.d = e41Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        xk4 xk4VarA = jf0.a(this.a);
        xk4 xk4VarA2 = jf0.a(this.b);
        xk4 xk4VarA3 = jf0.a(this.c);
        j5 j5Var = (j5) this.d.get();
        return new e82(xk4VarA, xk4VarA2, xk4VarA3, j5Var.J().v(), j5Var.J().o());
    }
}
