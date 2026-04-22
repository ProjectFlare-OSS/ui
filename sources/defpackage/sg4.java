package defpackage;

import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sg4 {
    public static final String e = g02.g("WorkTimer");
    public final ScheduledExecutorService a;
    public final HashMap b;
    public final HashMap c;
    public final Object d;

    public sg4() {
        qg4 qg4Var = new qg4();
        qg4Var.a = 0;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new Object();
        this.a = Executors.newSingleThreadScheduledExecutor(qg4Var);
    }

    public final void a(String str, en0 en0Var) {
        synchronized (this.d) {
            g02.e().b(e, "Starting timer for " + str, new Throwable[0]);
            b(str);
            rg4 rg4Var = new rg4(this, str);
            this.b.put(str, rg4Var);
            this.c.put(str, en0Var);
            this.a.schedule(rg4Var, 600000L, TimeUnit.MILLISECONDS);
        }
    }

    public final void b(String str) {
        synchronized (this.d) {
            try {
                if (((rg4) this.b.remove(str)) != null) {
                    g02.e().b(e, "Stopping timer for " + str, new Throwable[0]);
                    this.c.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
