package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.wv4;
import java.io.File;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ih1 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;
    public final cw4 g;
    public final cw4 h;

    public ih1(e41 e41Var, e41 e41Var2, cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, cw4 cw4Var4, e41 e41Var3) {
        wv4 wv4Var = defpackage.nl1.g;
        this.a = e41Var;
        this.b = e41Var2;
        this.c = cw4Var;
        this.d = cw4Var2;
        this.e = cw4Var3;
        this.f = cw4Var4;
        this.g = e41Var3;
        this.h = wv4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        Context context = (Context) this.a.get();
        ExecutorService executorService = (ExecutorService) this.b.get();
        a aVar = (a) this.c.get();
        xu2 xu2Var = (xu2) this.d.get();
        File file = (File) this.e.get();
        n33 n33Var = (n33) this.f.get();
        j5 j5Var = (j5) this.g.get();
        return new hh1(context, executorService, aVar, xu2Var, file, n33Var, j5Var.H(), (Set) this.h.get());
    }
}
