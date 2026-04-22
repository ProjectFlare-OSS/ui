package defpackage;

import ads_mobile_sdk.ib;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.tombayley.volumepanel.VolumeApp;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ut {
    public volatile vt A;
    public ExecutorService B;
    public final Long C;
    public final rd D;
    public final String c;
    public final String d;
    public volatile nv1 f;
    public final Context g;
    public final ps3 h;
    public volatile g45 i;
    public volatile l65 j;
    public boolean k;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final z51 x;
    public final boolean y;
    public final boolean z;
    public final Object a = new Object();
    public volatile int b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public ut(z51 z51Var, VolumeApp volumeApp, ye2 ye2Var, tt ttVar) {
        long jNextLong = new Random().nextLong();
        this.C = Long.valueOf(jNextLong);
        this.D = m55.a;
        this.c = "8.3.0";
        String strK = k();
        this.d = strK;
        this.g = volumeApp.getApplicationContext();
        al5 al5VarY = fl5.y();
        al5VarY.c();
        fl5.w((fl5) al5VarY.b);
        if (strK != null) {
            al5VarY.c();
            fl5.x((fl5) al5VarY.b, strK);
        }
        String packageName = this.g.getPackageName();
        al5VarY.c();
        fl5.p((fl5) al5VarY.b, packageName);
        al5VarY.c();
        fl5.C((fl5) al5VarY.b, jNextLong);
        boolean z = ttVar.d;
        al5VarY.c();
        fl5.v((fl5) al5VarY.b, z);
        int i = Build.VERSION.SDK_INT;
        al5VarY.c();
        fl5.z((fl5) al5VarY.b, i);
        al5VarY.e();
        B(al5VarY, volumeApp);
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            al5VarY.c();
            fl5.A((fl5) al5VarY.b, i2);
        } catch (Throwable th) {
            z65.i("BillingClient", th, "Error getting app version code.");
        }
        this.h = new ps3(this.g, (fl5) al5VarY.a());
        if (ye2Var == null) {
            z65.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new nv1(this.g, ye2Var, this.h);
        this.x = z51Var;
        this.z = false;
        this.g.getPackageName();
        this.y = ttVar.d;
    }

    public static final void B(al5 al5Var, VolumeApp volumeApp) {
        try {
            ActivityManager activityManager = (ActivityManager) volumeApp.getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                int i = (int) (memoryInfo.totalMem / 1048576);
                al5Var.c();
                fl5.u((fl5) al5Var.b, i);
                String str = Build.BRAND;
                al5Var.c();
                fl5.q((fl5) al5Var.b);
                String str2 = Build.MODEL;
                al5Var.c();
                fl5.t((fl5) al5Var.b);
                String str3 = Build.MANUFACTURER;
                al5Var.c();
                fl5.s((fl5) al5Var.b);
                String str4 = Build.FINGERPRINT;
                al5Var.c();
                fl5.r((fl5) al5Var.b);
            }
        } catch (RuntimeException e) {
            z65.i("BillingClient", e, "Runtime error while populating device info.");
        }
    }

    public static Future i(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new q85(17, futureSubmit, runnable), (long) (j * 0.95d));
            return futureSubmit;
        } catch (Exception e) {
            z65.i("BillingClient", e, "Async task throws exception!");
            return null;
        }
    }

    public static String k() {
        try {
            return (String) rx.class.getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void n(ut utVar, int i) {
        if (i != 0) {
            utVar.w(0);
            return;
        }
        synchronized (utVar.a) {
            try {
                if (utVar.b == 3) {
                    return;
                }
                utVar.w(2);
                nv1 nv1Var = utVar.f != null ? utVar.f : null;
                if (nv1Var != null) {
                    boolean z = utVar.u;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    nv1Var.a = z;
                    r25 r25Var = (r25) nv1Var.f;
                    Context context = (Context) nv1Var.b;
                    r25Var.a(context, intentFilter2);
                    boolean z2 = nv1Var.a;
                    r25 r25Var2 = (r25) nv1Var.e;
                    if (!z2) {
                        r25Var2.a(context, intentFilter);
                        return;
                    }
                    synchronized (r25Var2) {
                        try {
                            if (r25Var2.b) {
                                return;
                            }
                            if (Build.VERSION.SDK_INT >= 33) {
                                context.registerReceiver(r25Var2, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != r25Var2.c ? 4 : 2);
                            } else {
                                context.registerReceiver(r25Var2, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                            }
                            r25Var2.b = true;
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    public final boolean A() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.b == 2 && this.i != null && this.j != null) {
                    z = true;
                }
            } finally {
            }
        }
        return z;
    }

    public final ps3 C(zt ztVar, int i, String str, Exception exc) {
        F(i, 9, ztVar, v85.a(exc));
        z65.i("BillingClient", exc, str);
        return new ps3(27, ztVar, null, false);
    }

    public final void D(int i, int i2, zt ztVar) {
        try {
            int i3 = v85.a;
            t(v85.b(i, i2, ztVar, null, rk5.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            z65.i("BillingClient", th, "Unable to log.");
        }
    }

    public final void E(int i, zt ztVar, long j) {
        try {
            int i2 = v85.a;
            try {
                this.h.v(v85.b(i, 2, ztVar, null, rk5.BROADCAST_ACTION_UNSPECIFIED), this.l, j);
            } catch (Throwable th) {
                z65.i("BillingClient", th, "Unable to log.");
            }
        } catch (Throwable th2) {
            z65.i("BillingClient", th2, "Unable to log.");
        }
    }

    public final void F(int i, int i2, zt ztVar, String str) {
        try {
            int i3 = v85.a;
            t(v85.b(i, i2, ztVar, str, rk5.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            z65.i("BillingClient", th, "Unable to log.");
        }
    }

    public final void G(int i, zt ztVar, long j, boolean z) {
        try {
            int i2 = v85.a;
            try {
                this.h.x(v85.b(i, 2, ztVar, null, rk5.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
            } catch (Throwable th) {
                z65.i("BillingClient", th, "Unable to log.");
            }
        } catch (Throwable th2) {
            z65.i("BillingClient", th2, "Unable to log.");
        }
    }

    public final void H(int i, zt ztVar, String str, long j, boolean z) {
        try {
            int i2 = v85.a;
            try {
                this.h.x(v85.b(i, 2, ztVar, str, rk5.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
            } catch (Throwable th) {
                z65.i("BillingClient", th, "Unable to log.");
            }
        } catch (Throwable th2) {
            z65.i("BillingClient", th2, "Unable to log.");
        }
    }

    public final void I(zt ztVar) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new q85(16, this, ztVar));
    }

    public void a(n9 n9Var, te2 te2Var) {
        if (i(new j35(this, te2Var, n9Var, 1), 30000L, new t91(14, this, te2Var), o(), h()) == null) {
            zt ztVarR = r();
            D(25, 3, ztVarR);
            te2Var.v(ztVarR);
        }
    }

    public void b(v8 v8Var, b93 b93Var) {
        if (i(new j35(this, b93Var, v8Var, 3), 30000L, new rc0(this, b93Var, v8Var, 11), o(), h()) == null) {
            zt ztVarR = r();
            D(25, 4, ztVarR);
            b93Var.s(ztVarR, v8Var.b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c() {
        /*
            r6 = this;
            int r0 = defpackage.v85.a     // Catch: java.lang.Throwable -> Le
            rk5 r0 = defpackage.rk5.BROADCAST_ACTION_UNSPECIFIED     // Catch: java.lang.Throwable -> Le
            r1 = 12
            bk5 r0 = defpackage.v85.c(r1, r0)     // Catch: java.lang.Throwable -> Le
            r6.u(r0)     // Catch: java.lang.Throwable -> Le
            goto L16
        Le:
            r0 = move-exception
            java.lang.String r1 = "BillingClient"
            java.lang.String r2 = "Unable to log."
            defpackage.z65.i(r1, r0, r2)
        L16:
            java.lang.Object r0 = r6.a
            monitor-enter(r0)
            nv1 r1 = r6.f     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L3a
            nv1 r1 = r6.f     // Catch: java.lang.Throwable -> L32
            java.lang.Object r2 = r1.e     // Catch: java.lang.Throwable -> L32
            r25 r2 = (defpackage.r25) r2     // Catch: java.lang.Throwable -> L32
            java.lang.Object r3 = r1.b     // Catch: java.lang.Throwable -> L32
            android.content.Context r3 = (android.content.Context) r3     // Catch: java.lang.Throwable -> L32
            r2.c(r3)     // Catch: java.lang.Throwable -> L32
            java.lang.Object r1 = r1.f     // Catch: java.lang.Throwable -> L32
            r25 r1 = (defpackage.r25) r1     // Catch: java.lang.Throwable -> L32
            r1.c(r3)     // Catch: java.lang.Throwable -> L32
            goto L3a
        L32:
            r1 = move-exception
            java.lang.String r2 = "BillingClient"
            java.lang.String r3 = "There was an exception while shutting down broadcast manager while ending connection!"
            defpackage.z65.i(r2, r1, r3)     // Catch: java.lang.Throwable -> L63
        L3a:
            java.lang.String r1 = "BillingClient"
            java.lang.String r2 = "Unbinding from service."
            defpackage.z65.g(r1, r2)     // Catch: java.lang.Throwable -> L45
            r6.y()     // Catch: java.lang.Throwable -> L45
            goto L4d
        L45:
            r1 = move-exception
            java.lang.String r2 = "BillingClient"
            java.lang.String r3 = "There was an exception while unbinding from the service while ending connection!"
            defpackage.z65.i(r2, r1, r3)     // Catch: java.lang.Throwable -> L63
        L4d:
            r1 = 3
            r2 = 0
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L67
            java.util.concurrent.ExecutorService r3 = r6.B     // Catch: java.lang.Throwable -> L5b
            if (r3 == 0) goto L59
            r3.shutdownNow()     // Catch: java.lang.Throwable -> L5b
            r6.B = r2     // Catch: java.lang.Throwable -> L5b
        L59:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L67
            goto L5d
        L5b:
            r3 = move-exception
            goto L65
        L5d:
            r6.w(r1)     // Catch: java.lang.Throwable -> L63
            r6.A = r2     // Catch: java.lang.Throwable -> L63
            goto L70
        L63:
            r6 = move-exception
            goto L79
        L65:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L5b
            throw r3     // Catch: java.lang.Throwable -> L67
        L67:
            r3 = move-exception
            java.lang.String r4 = "BillingClient"
            java.lang.String r5 = "There was an exception while shutting down the executor service while ending connection!"
            defpackage.z65.i(r4, r3, r5)     // Catch: java.lang.Throwable -> L72
            goto L5d
        L70:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L63
            return
        L72:
            r3 = move-exception
            r6.w(r1)     // Catch: java.lang.Throwable -> L63
            r6.A = r2     // Catch: java.lang.Throwable -> L63
            throw r3     // Catch: java.lang.Throwable -> L63
        L79:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L63
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut.c():void");
    }

    public final int d() {
        int i;
        synchronized (this.a) {
            i = this.b;
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x070d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r30v0, types: [java.lang.Object, ut] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r5v11, types: [long] */
    /* JADX WARN: Type inference failed for: r5v12, types: [long] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [ux2] */
    /* JADX WARN: Type inference failed for: r5v7, types: [ux2] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r7v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v3, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.zt e(android.app.Activity r31, final defpackage.xt r32) {
        /*
            Method dump skipped, instruction units count: 1956
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut.e(android.app.Activity, xt):zt");
    }

    public void f(s42 s42Var, wa1 wa1Var) {
        if (i(new j35(this, wa1Var, s42Var, 4), 30000L, new q85(18, this, wa1Var), o(), h()) == null) {
            zt ztVarR = r();
            D(25, 7, ztVarR);
            h65 h65Var = k65.b;
            c75 c75Var = c75.e;
            q70 q70Var = (q70) wa1Var.b;
            ztVarR.getClass();
            q70Var.N(new wx2(ztVarR, c75Var));
        }
    }

    public void g(vt vtVar) {
        x(vtVar, 0);
    }

    public final synchronized ExecutorService h() {
        try {
            if (this.B == null) {
                this.B = Executors.newFixedThreadPool(z65.a, new t55(this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.B;
    }

    public final void j() {
        if (TextUtils.isEmpty(null)) {
            this.g.getPackageName();
        }
    }

    public final void l(te2 te2Var, zt ztVar, int i, Exception exc) {
        z65.i("BillingClient", exc, "Error in acknowledge purchase!");
        F(i, 3, ztVar, v85.a(exc));
        te2Var.v(ztVar);
    }

    public final void m(b93 b93Var, String str, zt ztVar, int i, String str2, Exception exc) {
        z65.i("BillingClient", exc, str2);
        F(i, 4, ztVar, v85.a(exc));
        b93Var.s(ztVar, str);
    }

    public final Handler o() {
        return Looper.myLooper() == null ? this.e : new Handler(Looper.myLooper());
    }

    public final ve p(zt ztVar, int i, String str, Exception exc) {
        z65.i("BillingClient", exc, str);
        F(i, 7, ztVar, v85.a(exc));
        return new ve(ztVar.a, ztVar.c, new ArrayList(), new ArrayList());
    }

    public final zt q(int i) {
        z65.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        tj5 tj5VarP = bk5.p();
        tj5VarP.c();
        bk5.o((bk5) tj5VarP.b, 6);
        gn5 gn5VarO = jn5.o();
        gn5VarO.c();
        jn5.t((jn5) gn5VarO.b);
        gn5VarO.e(i > 0);
        gn5VarO.f(i);
        tj5VarP.c();
        bk5.t((bk5) tj5VarP.b, (jn5) gn5VarO.a());
        u((bk5) tj5VarP.a());
        return r95.i;
    }

    public final zt r() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return r95.j;
                }
            }
            return r95.h;
        }
    }

    public final q95 s(int i) {
        if (!this.y || A()) {
            z65.g("BillingClient", "Already connected or not opted into auto reconnection.");
            return new m95(r95.i);
        }
        jt5 jt5Var = new jt5();
        jt5Var.c = new by5();
        tx5 tx5Var = new tx5(jt5Var);
        jt5Var.b = tx5Var;
        jt5Var.a = y25.class;
        try {
            x(new ps3(23, this, jt5Var, false), i);
            jt5Var.a = "reconnectIfNeeded";
            return tx5Var;
        } catch (Exception e) {
            tx5Var.c(e);
            return tx5Var;
        }
    }

    public final void t(qj5 qj5Var) {
        try {
            ps3 ps3Var = this.h;
            int i = this.l;
            ps3Var.getClass();
            try {
                al5 al5Var = (al5) ((fl5) ps3Var.b).l();
                al5Var.c();
                fl5.B((fl5) al5Var.b, i);
                ps3Var.b = (fl5) al5Var.a();
                ps3Var.t(qj5Var);
            } catch (Throwable th) {
                z65.i("BillingLogger", th, "Unable to log.");
            }
        } catch (Throwable th2) {
            z65.i("BillingClient", th2, "Unable to log.");
        }
    }

    public final void u(bk5 bk5Var) {
        try {
            ps3 ps3Var = this.h;
            int i = this.l;
            ps3Var.getClass();
            try {
                al5 al5Var = (al5) ((fl5) ps3Var.b).l();
                al5Var.c();
                fl5.B((fl5) al5Var.b, i);
                fl5 fl5Var = (fl5) al5Var.a();
                ps3Var.b = fl5Var;
                try {
                    ps3Var.C(bk5Var, fl5Var);
                } catch (Throwable th) {
                    z65.i("BillingLogger", th, "Unable to log.");
                }
            } catch (Throwable th2) {
                z65.i("BillingLogger", th2, "Unable to log.");
            }
        } catch (Throwable th3) {
            z65.i("BillingClient", th3, "Unable to log.");
        }
    }

    public final void v(int i, int i2, zt ztVar) {
        try {
            int i3 = v85.a;
            mj5 mj5Var = (mj5) v85.b(i, 6, ztVar, null, rk5.BROADCAST_ACTION_UNSPECIFIED).l();
            gn5 gn5VarO = jn5.o();
            gn5VarO.e(i2 > 0);
            gn5VarO.f(i2);
            mj5Var.f(gn5VarO);
            t((qj5) mj5Var.a());
        } catch (Throwable th) {
            z65.i("BillingClient", th, "Unable to log.");
        }
    }

    public final void w(int i) {
        synchronized (this.a) {
            try {
                if (this.b == 3) {
                    return;
                }
                int i2 = this.b;
                z65.g("BillingClient", "Setting clientState from " + (i2 != 0 ? i2 != 1 ? i2 != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
                this.b = i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x(vt vtVar, int i) {
        int i2;
        zt ztVarQ;
        zt ztVar;
        synchronized (this.a) {
            try {
                if (A()) {
                    ztVarQ = q(i);
                } else {
                    if (this.b == 1) {
                        z65.h("BillingClient", "Client is already in the process of connecting to billing service.");
                        ztVar = r95.d;
                        v(37, i, ztVar);
                    } else if (this.b == 3) {
                        z65.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                        ztVar = r95.j;
                        v(38, i, ztVar);
                    } else {
                        w(1);
                        if (i == 0) {
                            this.A = vtVar;
                            i = 0;
                        }
                        y();
                        z65.g("BillingClient", "Starting in-app billing setup.");
                        this.j = new l65(this, vtVar, i);
                        l65 l65Var = this.j;
                        synchronized (l65Var.e.a) {
                            s55 s55Var = l65Var.b;
                            s55Var.c = 0L;
                            s55Var.b = false;
                            s55Var.a();
                        }
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage("com.android.vending");
                        List<ResolveInfo> listQueryIntentServices = this.g.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            i2 = 41;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            i2 = 40;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                    z65.h("BillingClient", "The device doesn't have valid Play Store.");
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.c);
                                    synchronized (this.a) {
                                        try {
                                            if (this.b == 2) {
                                                ztVarQ = q(i);
                                            } else if (this.b != 1) {
                                                z65.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                                ztVar = r95.j;
                                                v(ib.W0, i, ztVar);
                                            } else {
                                                l65 l65Var2 = this.j;
                                                if ((i <= 0 || Build.VERSION.SDK_INT < 29) ? this.g.bindService(intent2, l65Var2, 1) : this.g.bindService(intent2, 1, h(), l65Var2)) {
                                                    z65.g("BillingClient", "Service was bonded successfully.");
                                                    ztVarQ = null;
                                                } else {
                                                    z65.h("BillingClient", "Connection to Billing service is blocked.");
                                                    i2 = 39;
                                                }
                                            }
                                        } finally {
                                        }
                                    }
                                }
                            } else {
                                z65.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        }
                        w(0);
                        z65.g("BillingClient", "Billing service unavailable on device.");
                        zt ztVar2 = r95.b;
                        v(i2, i, ztVar2);
                        ztVarQ = ztVar2;
                    }
                    ztVarQ = ztVar;
                }
            } finally {
            }
        }
        if (ztVarQ != null) {
            vtVar.e(ztVarQ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y() {
        synchronized (this.a) {
            if (this.j != null) {
                try {
                    this.g.unbindService(this.j);
                } catch (Throwable th) {
                    try {
                        z65.i("BillingClient", th, "There was an exception while unbinding service!");
                        this.i = null;
                        this.j = null;
                    } finally {
                        this.i = null;
                        this.j = null;
                    }
                }
            }
        }
    }

    public final boolean z() {
        long jMax;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        rd rdVar = this.D;
        if (rdVar == null) {
            ki4.q("ticker");
            return false;
        }
        long jI = rdVar.I();
        long j = 30000;
        int i = 1;
        long jI2 = 30000;
        while (i <= 3) {
            try {
                jMax = Math.max(0L, jI2);
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                z65.i("BillingClient", e, "Error during reconnection attempt: ");
            }
            if (jMax <= 0) {
                z65.h("BillingClient", "No time remaining for reconnection attempt.");
                return A();
            }
            int i2 = ((zt) s(i).get(jMax, timeUnit)).a;
            if (i2 == 0) {
                z65.g("BillingClient", "Reconnection succeeded with result: " + i2);
                return A();
            }
            z65.h("BillingClient", "Reconnection failed with result: " + i2);
            jI2 = j - (((rdVar.I() - jI) + 0) / 1000000);
            long j2 = j;
            long jPow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (jI2 < jPow) {
                z65.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                return A();
            }
            if (i < 3 && jPow > 0) {
                try {
                    Thread.sleep(jPow);
                    jI2 = j2 - (((rdVar.I() - jI) + 0) / 1000000);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    z65.i("BillingClient", e2, "Error sleeping during reconnection attempt: ");
                }
            }
            i++;
            j = j2;
        }
        z65.h("BillingClient", "Max retries reached.");
        return A();
    }

    public ut(z51 z51Var, VolumeApp volumeApp, tt ttVar) {
        long jNextLong = new Random().nextLong();
        this.C = Long.valueOf(jNextLong);
        this.D = m55.a;
        this.c = "8.3.0";
        String strK = k();
        this.d = strK;
        this.g = volumeApp.getApplicationContext();
        al5 al5VarY = fl5.y();
        al5VarY.c();
        fl5.w((fl5) al5VarY.b);
        if (strK != null) {
            al5VarY.c();
            fl5.x((fl5) al5VarY.b, strK);
        }
        String packageName = this.g.getPackageName();
        al5VarY.c();
        fl5.p((fl5) al5VarY.b, packageName);
        al5VarY.c();
        fl5.C((fl5) al5VarY.b, jNextLong);
        boolean z = ttVar.d;
        al5VarY.c();
        fl5.v((fl5) al5VarY.b, z);
        int i = Build.VERSION.SDK_INT;
        al5VarY.c();
        fl5.z((fl5) al5VarY.b, i);
        al5VarY.e();
        B(al5VarY, volumeApp);
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            al5VarY.c();
            fl5.A((fl5) al5VarY.b, i2);
        } catch (Throwable th) {
            z65.i("BillingClient", th, "Error getting app version code.");
        }
        this.h = new ps3(this.g, (fl5) al5VarY.a());
        z65.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new nv1(this.g, (ye2) null, this.h);
        this.x = z51Var;
        this.g.getPackageName();
        this.y = ttVar.d;
    }
}
