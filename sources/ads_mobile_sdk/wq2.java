package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.f25;
import defpackage.hw4;
import defpackage.hz4;
import defpackage.vr4;
import defpackage.wv4;
import defpackage.y25;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wq2 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;
    public final cw4 g;
    public final cw4 h;

    public wq2(cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, cw4 cw4Var4, cw4 cw4Var5, e41 e41Var, e41 e41Var2) {
        wv4 wv4Var = y25.d;
        this.a = cw4Var;
        this.b = wv4Var;
        this.c = cw4Var2;
        this.d = cw4Var3;
        this.e = cw4Var4;
        this.f = cw4Var5;
        this.g = e41Var;
        this.h = e41Var2;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new vq2((f25) this.a.get(), this.b, (vr4) this.c.get(), (hz4) this.d.get(), (tw2) this.e.get(), (n33) this.f.get(), (j5) this.g.get(), (ExecutorService) this.h.get());
    }
}
