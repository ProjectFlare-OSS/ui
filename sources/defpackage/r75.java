package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r75 {
    public static final r75 d = new r75();
    public final Runnable a;
    public final Executor b;
    public r75 c;

    public r75() {
        this.a = null;
        this.b = null;
    }

    public r75(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
