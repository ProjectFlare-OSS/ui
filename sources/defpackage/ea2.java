package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ea2 extends e1 implements Runnable {
    public final Runnable h;

    public ea2(Runnable runnable) {
        runnable.getClass();
        this.h = runnable;
    }

    @Override // defpackage.m1
    public final String k() {
        return "task=[" + this.h + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.h.run();
        } catch (Error | RuntimeException e) {
            n(e);
            throw e;
        }
    }
}
