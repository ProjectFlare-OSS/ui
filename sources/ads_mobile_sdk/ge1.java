package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.ns4;
import defpackage.rk4;
import java.util.Random;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ge1 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;

    public ge1(cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, cw4 cw4Var4, cw4 cw4Var5) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = cw4Var3;
        this.d = cw4Var4;
        this.e = cw4Var5;
    }

    @Override // defpackage.nv4
    public final Object get() {
        Context context = (Context) this.a.get();
        ns4 ns4Var = (ns4) this.b.get();
        ExecutorService executorService = (ExecutorService) this.c.get();
        rk4 rk4Var = (rk4) this.d.get();
        j5 j5Var = (j5) this.e.get();
        return new fe1(context, ns4Var, executorService, rk4Var, new Random(), j5Var.G().s(), j5Var.G().p(), j5Var.G().q(), j5Var.G().r(), j5Var.D(), j5Var.C(), j5Var.K().a);
    }
}
