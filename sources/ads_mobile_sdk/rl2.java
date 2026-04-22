package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rl2 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;

    public rl2(cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, jl2 jl2Var, hw4 hw4Var, e41 e41Var) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = cw4Var3;
        this.d = jl2Var;
        this.e = hw4Var;
        this.f = e41Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new ql2((cm0) this.a.get(), (Optional) this.b.get(), (Optional) this.c.get(), (il2) this.d.get(), (rh2) this.e.get(), (defpackage.rr) this.f.get());
    }
}
