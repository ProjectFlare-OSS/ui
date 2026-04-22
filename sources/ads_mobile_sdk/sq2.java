package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.kj4;
import defpackage.vr4;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sq2 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;

    public sq2(cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, cw4 cw4Var4, e41 e41Var) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = cw4Var3;
        this.d = cw4Var4;
        this.e = e41Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new rq2((n93) this.a.get(), (kj4) this.b.get(), (vr4) this.c.get(), (n33) this.d.get(), (ExecutorService) this.e.get());
    }
}
