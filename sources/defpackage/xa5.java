package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xa5 {
    public static final xa5 b;
    public static final xa5 c;
    public final Throwable a;

    static {
        if (wr5.d) {
            c = null;
            b = null;
        } else {
            c = new xa5(null);
            b = new xa5(null);
        }
    }

    public xa5(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
