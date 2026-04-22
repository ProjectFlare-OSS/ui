package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v0 {
    public static final v0 d = new v0();
    public final Runnable a;
    public final Executor b;
    public v0 c;

    public v0() {
        this.a = null;
        this.b = null;
    }

    public v0(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
