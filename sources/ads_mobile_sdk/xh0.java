package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xh0 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;
    public final cw4 g;

    public xh0(e41 e41Var, cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, cw4 cw4Var4, a60 a60Var, e41 e41Var2) {
        this.a = e41Var;
        this.b = cw4Var;
        this.c = cw4Var2;
        this.d = cw4Var3;
        this.e = cw4Var4;
        this.f = a60Var;
        this.g = e41Var2;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new vh0((ExecutorService) this.a.get(), jf0.a(this.b), jf0.a(this.c), (tw2) this.d.get(), jf0.a(this.e), this.f, (j5) this.g.get());
    }
}
