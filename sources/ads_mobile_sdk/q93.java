package ads_mobile_sdk;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import android.view.View;
import defpackage.es4;
import defpackage.mr4;
import defpackage.s34;
import defpackage.sw4;
import defpackage.yc4;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q93 implements sw4, es4 {
    public static final String[] h = {"android:establish_vpn_service", "android:establish_vpn_manager"};
    public final mr4 a;
    public final Context b;
    public final ExecutorService c;
    public long d = 0;
    public long e = 0;
    public long f = -1;
    public boolean g = false;

    public q93(Context context, mr4 mr4Var, ExecutorService executorService, String[] strArr) {
        this.a = mr4Var;
        this.b = context;
        this.c = executorService;
    }

    @Override // defpackage.sw4
    public final void a(HashMap map) {
        long j;
        c();
        synchronized (this) {
            try {
                j = this.g ? this.e - this.d : -1L;
            } finally {
            }
        }
        map.put("vs", Long.valueOf(j));
        map.put("vf", Long.valueOf(b()));
    }

    public final long b() {
        long j;
        synchronized (this) {
            j = this.f;
            this.f = -1L;
        }
        return j;
    }

    public final void c() {
        synchronized (this) {
            try {
                if (this.g) {
                    this.a.getClass();
                    this.e = System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        p93 p93Var = new p93(this);
        try {
            Object systemService = this.b.getSystemService("appops");
            systemService.getClass();
            ((AppOpsManager) systemService).startWatchingActive(h, this.c, p93Var);
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.sw4
    public final void b(HashMap map) {
        c();
    }

    @Override // defpackage.sw4
    public final void a(HashMap map, Context context, View view) {
        c();
    }

    @Override // defpackage.es4
    public final defpackage.my1 a() {
        if (Build.VERSION.SDK_INT < 30) {
            return defpackage.kj1.b;
        }
        yc4 yc4Var = new yc4(15, this);
        ExecutorService executorService = this.c;
        s34 s34Var = new s34(Executors.callable(yc4Var, null));
        executorService.execute(s34Var);
        return s34Var;
    }
}
