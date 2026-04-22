package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import java.io.File;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mx2 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;
    public final cw4 g;
    public final cw4 h;
    public final cw4 i;

    public mx2(cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, cw4 cw4Var4, cw4 cw4Var5, cw4 cw4Var6, cw4 cw4Var7, e41 e41Var, cw4 cw4Var8) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = cw4Var3;
        this.d = cw4Var4;
        this.e = cw4Var5;
        this.f = cw4Var6;
        this.g = cw4Var7;
        this.h = e41Var;
        this.i = cw4Var8;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new lx2((ix2) this.a.get(), (ix2) this.b.get(), jf0.a(this.c), (ix2) this.d.get(), (ix2) this.e.get(), jf0.a(this.f), (File) this.g.get(), (ExecutorService) this.h.get(), (n33) this.i.get());
    }
}
