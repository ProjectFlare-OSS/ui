package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rg4 implements Runnable {
    public final sg4 a;
    public final String b;

    public rg4(sg4 sg4Var, String str) {
        this.a = sg4Var;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.d) {
            try {
                if (((rg4) this.a.b.remove(this.b)) != null) {
                    en0 en0Var = (en0) this.a.c.remove(this.b);
                    if (en0Var != null) {
                        String str = this.b;
                        g02.e().b(en0.j, "Exceeded time limits on execution for " + str, new Throwable[0]);
                        en0Var.e();
                    }
                } else {
                    g02.e().b("WrkTimerRunnable", "Timer with " + this.b + " is already marked as complete.", new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
