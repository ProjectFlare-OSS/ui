package ads_mobile_sdk;

import defpackage.ca2;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.sy1;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e5 implements hw4 {
    public final cw4 a;

    public e5(cw4 cw4Var) {
        this.a = cw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        ExecutorService executorService = (ExecutorService) this.a.get();
        return executorService instanceof sy1 ? (sy1) executorService : executorService instanceof ScheduledExecutorService ? new defpackage.fa2((ScheduledExecutorService) executorService) : new ca2(executorService);
    }
}
