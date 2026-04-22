package ads_mobile_sdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.view.View;
import defpackage.es4;
import defpackage.s34;
import defpackage.sw4;
import defpackage.yc4;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tu1 implements sw4, es4 {
    public final Context a;
    public final ExecutorService b;
    public NetworkCapabilities c = null;

    public tu1(Context context, ExecutorService executorService) {
        this.a = context;
        this.b = executorService;
    }

    @Override // defpackage.sw4
    public final void a(HashMap map) {
        NetworkCapabilities networkCapabilities;
        synchronized (this) {
            networkCapabilities = this.c;
        }
        map.put("ntc", networkCapabilities);
        map.put("nt", Long.valueOf(b()));
    }

    public final long b() {
        synchronized (this) {
            try {
                NetworkCapabilities networkCapabilities = this.c;
                if (networkCapabilities != null) {
                    if (networkCapabilities.hasTransport(4)) {
                        return 2L;
                    }
                    if (this.c.hasTransport(1)) {
                        return 1L;
                    }
                    if (this.c.hasTransport(0)) {
                        return 0L;
                    }
                }
                return -1L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        su1 su1Var = new su1(this);
        try {
            Object systemService = this.a.getSystemService("connectivity");
            systemService.getClass();
            ((ConnectivityManager) systemService).registerDefaultNetworkCallback(su1Var);
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.sw4
    public final void a(HashMap map, Context context, View view) {
    }

    @Override // defpackage.es4
    public final defpackage.my1 a() {
        yc4 yc4Var = new yc4(16, this);
        ExecutorService executorService = this.b;
        s34 s34Var = new s34(Executors.callable(yc4Var, null));
        executorService.execute(s34Var);
        return s34Var;
    }

    @Override // defpackage.sw4
    public final void b(HashMap map) {
    }
}
