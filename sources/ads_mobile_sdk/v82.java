package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.go4;
import defpackage.hw4;
import defpackage.qx4;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v82 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;
    public final cw4 g;

    public v82(e41 e41Var, cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, e41 e41Var2, cw4 cw4Var4, cw4 cw4Var5) {
        this.a = e41Var;
        this.b = cw4Var;
        this.c = cw4Var2;
        this.d = cw4Var3;
        this.e = e41Var2;
        this.f = cw4Var4;
        this.g = cw4Var5;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new u82((Context) this.a.get(), jf0.a(this.b), (go4) this.c.get(), (n33) this.d.get(), (ExecutorService) this.e.get(), (h92) this.f.get(), (qx4) this.g.get());
    }
}
