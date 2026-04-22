package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gk5 {
    public static final w80 a;

    static {
        w80 w80Var;
        Uri uri = kk5.a;
        synchronized (mk5.class) {
            try {
                if (mk5.a == null) {
                    w80 w80Var2 = new w80(4);
                    synchronized (mk5.class) {
                        if (mk5.a != null) {
                            throw new IllegalStateException("init() already called");
                        }
                        mk5.a = w80Var2;
                    }
                }
                w80Var = mk5.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        a = w80Var;
    }
}
