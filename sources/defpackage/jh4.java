package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jh4 {
    public static final jh4 b;
    public tu a;

    static {
        jh4 jh4Var = new jh4();
        jh4Var.a = null;
        b = jh4Var;
    }

    public static tu a(Context context) {
        tu tuVar;
        jh4 jh4Var = b;
        synchronized (jh4Var) {
            try {
                if (jh4Var.a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    jh4Var.a = new tu(context, false);
                }
                tuVar = jh4Var.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tuVar;
    }
}
