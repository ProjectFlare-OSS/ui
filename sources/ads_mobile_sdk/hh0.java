package ads_mobile_sdk;

import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hh0 {
    public final AbstractExecutorService a;
    public final t13 b;

    public hh0(ThreadPoolExecutor threadPoolExecutor, t13 t13Var) {
        threadPoolExecutor.getClass();
        t13Var.getClass();
        this.a = threadPoolExecutor;
        this.b = t13Var;
    }

    public final AbstractExecutorService a() {
        return this.a;
    }
}
