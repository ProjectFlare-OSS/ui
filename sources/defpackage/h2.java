package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h2 {
    public static final h2 c;
    public static final h2 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (n2.d) {
            d = null;
            c = null;
        } else {
            d = new h2(null, false);
            c = new h2(null, true);
        }
    }

    public h2(Throwable th, boolean z) {
        this.a = z;
        this.b = th;
    }
}
