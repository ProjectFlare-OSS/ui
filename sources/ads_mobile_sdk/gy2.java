package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.gz4;
import defpackage.hw4;
import defpackage.wv4;
import defpackage.wx4;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gy2 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;

    public gy2(cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, e41 e41Var, cw4 cw4Var4) {
        wv4 wv4Var = wx4.d;
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = cw4Var3;
        this.d = wv4Var;
        this.e = e41Var;
        this.f = cw4Var4;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new fy2((ix2) this.a.get(), (ix2) this.b.get(), jf0.a(this.c), (gz4) this.d.get(), (ExecutorService) this.e.get(), (n33) this.f.get());
    }
}
