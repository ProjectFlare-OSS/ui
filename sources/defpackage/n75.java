package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n75 {
    public static final n75 c;
    public static final n75 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (x75.f) {
            d = null;
            c = null;
        } else {
            d = new n75(null, false);
            c = new n75(null, true);
        }
    }

    public n75(Throwable th, boolean z) {
        this.a = z;
        this.b = th;
    }
}
