package defpackage;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nl extends ei4 {
    public static volatile nl l;
    public static final ml m = new ml(0);
    public final vm0 k = new vm0();

    public static nl E() {
        if (l != null) {
            return l;
        }
        synchronized (nl.class) {
            try {
                if (l == null) {
                    l = new nl();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return l;
    }

    public final boolean F() {
        this.k.getClass();
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
