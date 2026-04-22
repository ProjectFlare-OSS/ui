package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pn5 implements xk {
    public static pn5 d;
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public pn5(Context context, int i) {
        pn5 pn5Var;
        this.a = i;
        switch (i) {
            case 1:
                this.b = new it5(context, nb1.b);
                synchronized (pn5.class) {
                    try {
                        if (d == null) {
                            d = new pn5(context.getApplicationContext(), 0);
                        }
                        pn5Var = d;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.c = pn5Var;
                return;
            default:
                ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
                this.c = Executors.newSingleThreadExecutor();
                this.b = context;
                scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(new wz4(10, this), 0L, 86400L, TimeUnit.SECONDS);
                return;
        }
    }

    public static final SharedPreferences b(Context context) {
        return context.getSharedPreferences("app_set_id_storage", 0);
    }

    public static final void c(Context context) throws yl5 {
        if (b(context).edit().putLong("app_set_id_last_used_time", System.currentTimeMillis()).commit()) {
            return;
        }
        String strValueOf = String.valueOf(context.getPackageName());
        Log.e("AppSet", strValueOf.length() != 0 ? "Failed to store app set ID last used time for App ".concat(strValueOf) : new String("Failed to store app set ID last used time for App "));
        throw new yl5("Failed to store the app set ID last used time.");
    }

    @Override // defpackage.xk
    public final ey5 a() {
        switch (this.a) {
            case 0:
                hx3 hx3Var = new hx3();
                ((ExecutorService) this.c).execute(new q85(21, this, hx3Var));
                return hx3Var.a;
            default:
                ey5 ey5VarA = ((it5) this.b).a();
                v15 v15Var = new v15(this);
                ey5VarA.getClass();
                return ey5VarA.e(ix3.a, v15Var);
        }
    }
}
