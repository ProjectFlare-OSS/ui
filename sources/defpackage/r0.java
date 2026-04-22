package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r0 {
    public static final r0 c;
    public static final r0 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (n1.d) {
            d = null;
            c = null;
        } else {
            d = new r0(null, false);
            c = new r0(null, true);
        }
    }

    public r0(Throwable th, boolean z) {
        this.a = z;
        this.b = th;
    }
}
