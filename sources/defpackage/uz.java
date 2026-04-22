package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uz {
    public boolean a;
    public tz b;
    public boolean c;

    public final void a(tz tzVar) {
        synchronized (this) {
            while (this.c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } finally {
                }
            }
            if (this.b == tzVar) {
                return;
            }
            this.b = tzVar;
            if (this.a) {
                tzVar.onCancel();
            }
        }
    }
}
