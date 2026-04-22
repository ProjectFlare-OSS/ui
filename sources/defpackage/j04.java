package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j04 extends td3 implements Runnable {
    public final long e;

    public j04(long j, ge0 ge0Var) {
        super(ge0Var, ge0Var.getContext());
        this.e = j;
    }

    @Override // defpackage.lp1
    public final String P() {
        return super.P() + "(timeMillis=" + this.e + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        rx.x(this.c);
        t(new i04("Timed out waiting for " + this.e + " ms", this));
    }
}
