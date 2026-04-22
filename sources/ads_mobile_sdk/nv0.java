package ads_mobile_sdk;

import android.os.Build;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.pk4;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nv0 implements hw4 {
    public final cw4 a;
    public final cw4 b;

    public nv0(cw4 cw4Var, cw4 cw4Var2) {
        this.a = cw4Var;
        this.b = cw4Var2;
    }

    @Override // defpackage.nv4
    public final Object get() {
        ExecutorService executorService = (ExecutorService) this.a.get();
        j5 j5Var = (j5) this.b.get();
        StringBuilder sb = new StringBuilder("Mozilla/5.0 (Linux; Android ");
        sb.append(Build.VERSION.RELEASE);
        sb.append("; ");
        return new fv0(executorService, pk4.p(sb, Build.MODEL, ")"), j5Var.E());
    }
}
