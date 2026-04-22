package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f2 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;

    public f2(ad0 ad0Var, we1 we1Var, e41 e41Var) {
        this.a = ad0Var;
        this.b = we1Var;
        this.c = e41Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new e2((defpackage.kf0) this.a.get(), (Map) this.b.get(), (h1) this.c.get());
    }
}
