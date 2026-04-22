package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pz0 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;

    public pz0(qo2 qo2Var, qo2 qo2Var2, e41 e41Var, cw4 cw4Var) {
        this.a = qo2Var;
        this.b = qo2Var2;
        this.c = e41Var;
        this.d = cw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new oz0(jf0.a(this.a), jf0.a(this.b), (ExecutorService) this.c.get(), jf0.a(this.d));
    }
}
