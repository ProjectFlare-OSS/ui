package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ey2 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;

    public ey2(cw4 cw4Var, e41 e41Var, cw4 cw4Var2) {
        this.a = cw4Var;
        this.b = e41Var;
        this.c = cw4Var2;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new dy2((q82) this.a.get(), (ExecutorService) this.b.get(), (n33) this.c.get());
    }
}
