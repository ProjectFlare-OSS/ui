package defpackage;

import android.app.Application;
import android.content.Context;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import java.util.Collections;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d53 implements o11 {
    public static final Random j = new Random();
    public static final HashMap k = new HashMap();
    public final Context b;
    public final ScheduledExecutorService c;
    public final a11 d;
    public final g11 e;
    public final u01 f;
    public final az2 g;
    public final String h;
    public final HashMap a = new HashMap();
    public final HashMap i = new HashMap();

    public d53(Context context, ScheduledExecutorService scheduledExecutorService, a11 a11Var, g11 g11Var, u01 u01Var, az2 az2Var) {
        this.b = context;
        this.c = scheduledExecutorService;
        this.d = a11Var;
        this.e = g11Var;
        this.f = u01Var;
        this.g = az2Var;
        a11Var.a();
        this.h = a11Var.c.b;
        AtomicReference atomicReference = c53.a;
        Application application = (Application) context.getApplicationContext();
        AtomicReference atomicReference2 = c53.a;
        if (atomicReference2.get() == null) {
            c53 c53Var = new c53();
            while (true) {
                if (atomicReference2.compareAndSet(null, c53Var)) {
                    wp.b(application);
                    wp.e.a(c53Var);
                    break;
                } else if (atomicReference2.get() != null) {
                    break;
                }
            }
        }
        wx4.q(new oa0(4, this), scheduledExecutorService);
    }

    public final synchronized k11 a() {
        d53 d53Var;
        ra0 ra0VarC;
        ra0 ra0VarC2;
        ra0 ra0VarC3;
        eb0 eb0Var;
        za0 za0Var;
        o14 o14Var;
        try {
            try {
                ra0VarC = c("fetch");
                ra0VarC2 = c("activate");
                ra0VarC3 = c("defaults");
                try {
                    try {
                        boolean z = false;
                        eb0Var = new eb0(this.b.getSharedPreferences("frc_" + this.h + "_firebase_settings", 0));
                        za0Var = new za0(this.c, ra0VarC2, ra0VarC3);
                        a11 a11Var = this.d;
                        az2 az2Var = this.g;
                        a11Var.a();
                        l92 l92Var = a11Var.b.equals("[DEFAULT]") ? new l92(az2Var) : null;
                        if (l92Var != null) {
                            b53 b53Var = new b53(l92Var);
                            synchronized (za0Var.a) {
                                za0Var.a.add(b53Var);
                            }
                        }
                        l92 l92Var2 = new l92(21, z);
                        l92Var2.b = ra0VarC2;
                        l92Var2.c = ra0VarC3;
                        ScheduledExecutorService scheduledExecutorService = this.c;
                        o14Var = new o14(24, z);
                        o14Var.e = Collections.newSetFromMap(new ConcurrentHashMap());
                        o14Var.b = ra0VarC2;
                        o14Var.c = l92Var2;
                        o14Var.d = scheduledExecutorService;
                    } catch (Throwable th) {
                        d53Var = this;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    d53Var = this;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            d53Var = this;
            throw th;
        }
        return b(this.d, this.e, this.f, this.c, ra0VarC, ra0VarC2, ra0VarC3, d(ra0VarC, eb0Var), za0Var, eb0Var, o14Var);
    }

    public final synchronized k11 b(a11 a11Var, g11 g11Var, u01 u01Var, Executor executor, ra0 ra0Var, ra0 ra0Var2, ra0 ra0Var3, xa0 xa0Var, za0 za0Var, eb0 eb0Var, o14 o14Var) {
        if (!this.a.containsKey("firebase")) {
            a11Var.a();
            u01 u01Var2 = a11Var.b.equals("[DEFAULT]") ? u01Var : null;
            Context context = this.b;
            synchronized (this) {
                k11 k11Var = new k11(u01Var2, executor, ra0Var, ra0Var2, ra0Var3, xa0Var, za0Var, eb0Var, new ly2(a11Var, g11Var, xa0Var, ra0Var2, context, eb0Var, this.c), o14Var);
                ra0Var2.b();
                ra0Var3.b();
                ra0Var.b();
                this.a.put("firebase", k11Var);
                k.put("firebase", k11Var);
            }
        }
        return (k11) this.a.get("firebase");
    }

    public final ra0 c(String str) {
        fb0 fb0Var;
        ra0 ra0Var;
        String strR = s82.r("frc_", this.h, "_firebase_", str, ".json");
        ScheduledExecutorService scheduledExecutorService = this.c;
        Context context = this.b;
        HashMap map = fb0.c;
        synchronized (fb0.class) {
            try {
                HashMap map2 = fb0.c;
                if (!map2.containsKey(strR)) {
                    map2.put(strR, new fb0(context, strR));
                }
                fb0Var = (fb0) map2.get(strR);
            } finally {
            }
        }
        HashMap map3 = ra0.d;
        synchronized (ra0.class) {
            try {
                String str2 = fb0Var.b;
                HashMap map4 = ra0.d;
                if (!map4.containsKey(str2)) {
                    map4.put(str2, new ra0(scheduledExecutorService, fb0Var));
                }
                ra0Var = (ra0) map4.get(str2);
            } finally {
            }
        }
        return ra0Var;
    }

    public final synchronized xa0 d(ra0 ra0Var, eb0 eb0Var) {
        g11 g11Var;
        Object u80Var;
        ScheduledExecutorService scheduledExecutorService;
        Random random;
        String str;
        a11 a11Var;
        try {
            g11Var = this.e;
            a11 a11Var2 = this.d;
            a11Var2.a();
            u80Var = a11Var2.b.equals("[DEFAULT]") ? this.g : new u80(6);
            scheduledExecutorService = this.c;
            random = j;
            a11 a11Var3 = this.d;
            a11Var3.a();
            str = a11Var3.c.a;
            a11Var = this.d;
            a11Var.a();
        } catch (Throwable th) {
            throw th;
        }
        return new xa0(g11Var, u80Var, scheduledExecutorService, random, ra0Var, new ConfigFetchHttpClient(this.b, a11Var.c.b, str, eb0Var.a.getLong("fetch_timeout_in_seconds", 60L), eb0Var.a.getLong("fetch_timeout_in_seconds", 60L)), eb0Var, this.i);
    }
}
