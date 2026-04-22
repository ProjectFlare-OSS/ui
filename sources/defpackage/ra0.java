package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ra0 {
    public static final HashMap d = new HashMap();
    public static final ml e = new ml(1);
    public final Executor a;
    public final fb0 b;
    public ey5 c = null;

    public ra0(Executor executor, fb0 fb0Var) {
        this.a = executor;
        this.b = fb0Var;
    }

    public static Object a(gx3 gx3Var) throws ExecutionException, TimeoutException {
        qa0 qa0Var = new qa0(0);
        Executor executor = e;
        gx3Var.c(executor, qa0Var);
        gx3Var.b(executor, qa0Var);
        gx3Var.a(executor, qa0Var);
        if (!qa0Var.b.await(5L, TimeUnit.SECONDS)) {
            throw new TimeoutException("Task await timed out.");
        }
        if (gx3Var.i()) {
            return gx3Var.g();
        }
        throw new ExecutionException(gx3Var.f());
    }

    public final synchronized gx3 b() {
        try {
            ey5 ey5Var = this.c;
            if (ey5Var == null || (ey5Var.h() && !this.c.i())) {
                this.c = wx4.q(new oa0(0, this.b), this.a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.c;
    }

    public final ta0 c() {
        synchronized (this) {
            try {
                ey5 ey5Var = this.c;
                if (ey5Var != null && ey5Var.i()) {
                    return (ta0) this.c.g();
                }
                try {
                    return (ta0) a(b());
                } catch (InterruptedException | ExecutionException | TimeoutException e2) {
                    Log.d("FirebaseRemoteConfig", "Reading from storage file failed.", e2);
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ey5 d(ta0 ta0Var) {
        pa0 pa0Var = new pa0(0, this, ta0Var);
        Executor executor = this.a;
        return wx4.q(pa0Var, executor).j(executor, new h7(5, this, ta0Var));
    }
}
