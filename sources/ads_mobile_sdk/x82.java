package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.rk4;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x82 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;

    public x82(e41 e41Var, e41 e41Var2, e41 e41Var3, cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3) {
        this.a = e41Var;
        this.b = e41Var2;
        this.c = e41Var3;
        this.d = cw4Var;
        this.e = cw4Var2;
        this.f = cw4Var3;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new w82((Context) this.a.get(), (ExecutorService) this.b.get(), (j5) this.c.get(), (rk4) this.d.get(), (n33) this.e.get(), (i92) this.f.get());
    }
}
