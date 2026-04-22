package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q0 {
    public static final q0 c;
    public static final q0 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (m1.d) {
            d = null;
            c = null;
        } else {
            d = new q0(null, false);
            c = new q0(null, true);
        }
    }

    public q0(Throwable th, boolean z) {
        this.a = z;
        this.b = th;
    }
}
