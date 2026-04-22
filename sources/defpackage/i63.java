package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.chromium.net.CronetEngine;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i63 {
    public final CronetEngine a;
    public final Executor b;
    public final d73 c;
    public final l92 d;

    public i63(CronetEngine cronetEngine, ExecutorService executorService, l92 l92Var, d73 d73Var) {
        this.a = cronetEngine;
        this.b = executorService;
        this.d = l92Var;
        this.c = d73Var;
    }
}
