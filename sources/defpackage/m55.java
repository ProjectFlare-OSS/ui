package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m55 {
    public static final rd a;

    static {
        h55 h55Var;
        try {
            SystemClock.elapsedRealtimeNanos();
            h55Var = new h55(0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            h55Var = new h55(1);
        }
        a = h55Var;
    }
}
