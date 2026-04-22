package defpackage;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ix0 implements bu3, fz2 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();

    public final synchronized void a() {
        fp0 fp0Var = fp0.c;
        z14 z14Var = z14.b;
        synchronized (this) {
            try {
                if (!this.a.containsKey(dk0.class)) {
                    this.a.put(dk0.class, new ConcurrentHashMap());
                }
                ((ConcurrentHashMap) this.a.get(dk0.class)).put(z14Var, fp0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
