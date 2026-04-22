package defpackage;

import ads_mobile_sdk.ib;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.tombayley.volumepanel.VolumeApp;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r85 extends ut {
    public final VolumeApp E;
    public volatile int F;
    public volatile v45 G;
    public volatile n85 H;
    public volatile ScheduledExecutorService I;

    public r85(z51 z51Var, VolumeApp volumeApp, tt ttVar) {
        super(z51Var, volumeApp, ttVar);
        this.F = 0;
        this.E = volumeApp;
    }

    public final synchronized boolean J() {
        if (this.F == 2 && this.G != null) {
            if (this.H != null) {
                return true;
            }
        }
        return false;
    }

    public final q95 K(int i) {
        if (!J()) {
            z65.h("BillingClientTesting", "Billing Override Service is not ready.");
            L(94, 28, r95.a(-1, "Billing Override Service connection is disconnected."));
            return new m95(0);
        }
        y75 y75Var = new y75(i, 0, this);
        jt5 jt5Var = new jt5();
        jt5Var.c = new by5();
        tx5 tx5Var = new tx5(jt5Var);
        jt5Var.b = tx5Var;
        jt5Var.a = y75.class;
        try {
            y75Var.q(jt5Var);
            jt5Var.a = "billingOverrideService.getBillingOverride";
            return tx5Var;
        } catch (Exception e) {
            tx5Var.c(e);
            return tx5Var;
        }
    }

    public final void L(int i, int i2, zt ztVar) {
        int i3 = v85.a;
        qj5 qj5VarB = v85.b(i, i2, ztVar, null, rk5.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(qj5VarB, "ApiFailure should not be null");
        this.h.t(qj5VarB);
    }

    public final void M(int i) {
        int i2 = v85.a;
        bk5 bk5VarC = v85.c(i, rk5.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(bk5VarC, "ApiSuccess should not be null");
        ps3 ps3Var = this.h;
        ps3Var.getClass();
        try {
            ps3Var.C(bk5VarC, (fl5) ps3Var.b);
        } catch (Throwable th) {
            z65.i("BillingLogger", th, "Unable to log.");
        }
    }

    public final void N(int i, ld0 ld0Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        q95 q95VarK = K(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            try {
                if (this.I == null) {
                    this.I = Executors.newSingleThreadScheduledExecutor();
                }
                scheduledExecutorService = this.I;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!q95VarK.isDone()) {
            v95 v95Var = new v95();
            v95Var.h = q95VarK;
            wz4 wz4Var = new wz4();
            wz4Var.b = v95Var;
            v95Var.i = scheduledExecutorService.schedule(wz4Var, 28500L, timeUnit);
            q95VarK.b(wz4Var, j85.a);
            q95VarK = v95Var;
        }
        ig igVar = new ig(this, i, ld0Var, runnable);
        q95VarK.b(new q85(0, q95VarK, igVar), h());
    }

    @Override // defpackage.ut
    public final void a(n9 n9Var, te2 te2Var) {
        N(3, new q51(3, te2Var), new rc0(this, n9Var, te2Var, 15));
    }

    @Override // defpackage.ut
    public final void b(final v8 v8Var, final b93 b93Var) {
        N(4, new ld0() { // from class: m75
            @Override // defpackage.ld0
            public final void accept(Object obj) {
                String str = v8Var.b;
                b93Var.s((zt) obj, str);
            }
        }, new rc0(this, v8Var, b93Var, 14));
    }

    @Override // defpackage.ut
    public final void c() {
        synchronized (this) {
            M(27);
            try {
                try {
                    if (this.H != null && this.G != null) {
                        z65.g("BillingClientTesting", "Unbinding from Billing Override Service.");
                        this.E.unbindService(this.H);
                        this.H = new n85(0, this);
                    }
                    this.G = null;
                    if (this.I != null) {
                        this.I.shutdownNow();
                        this.I = null;
                    }
                } catch (RuntimeException e) {
                    z65.i("BillingClientTesting", e, "There was an exception while ending Billing Override Service connection!");
                }
                this.F = 3;
            } catch (Throwable th) {
                this.F = 3;
                throw th;
            }
        }
        super.c();
    }

    @Override // defpackage.ut
    public final zt e(Activity activity, xt xtVar) {
        int iIntValue = 0;
        try {
            iIntValue = ((Integer) K(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            L(ib.U0, 28, r95.r);
            z65.i("BillingClientTesting", e, "Asynchronous call to Billing Override Service timed out.");
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            L(95, 28, r95.r);
            z65.i("BillingClientTesting", e2, "An error occurred while retrieving billing override.");
        }
        if (iIntValue > 0) {
            zt ztVarA = r95.a(iIntValue, "Billing override value was set by a license tester.");
            L(93, 2, ztVarA);
            I(ztVarA);
            return ztVarA;
        }
        try {
            return super.e(activity, xtVar);
        } catch (Exception e3) {
            zt ztVar = r95.h;
            L(ib.K0, 2, ztVar);
            z65.i("BillingClientTesting", e3, "An internal error occurred.");
            return ztVar;
        }
    }

    @Override // defpackage.ut
    public final void f(s42 s42Var, wa1 wa1Var) {
        N(7, new q51(2, wa1Var), new rc0(this, s42Var, wa1Var, 13));
    }

    @Override // defpackage.ut
    public final void g(vt vtVar) {
        synchronized (this) {
            int i = 0;
            if (J()) {
                z65.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                M(26);
            } else {
                int i2 = 1;
                if (this.F == 1) {
                    z65.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.F == 3) {
                    z65.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    L(38, 26, r95.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.F = 1;
                    z65.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.H = new n85(i, this);
                    Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
                    intent.setPackage("com.google.android.apps.play.billingtestcompanion");
                    VolumeApp volumeApp = this.E;
                    List<ResolveInfo> listQueryIntentServices = volumeApp.getPackageManager().queryIntentServices(intent, 0);
                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                        i2 = 41;
                    } else {
                        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                                z65.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (volumeApp.bindService(intent2, this.H, 1)) {
                                    z65.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    z65.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i2 = 39;
                        }
                    }
                    this.F = 0;
                    z65.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    L(i2, 26, r95.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        x(vtVar, 0);
    }

    public r85(z51 z51Var, VolumeApp volumeApp, ye2 ye2Var, tt ttVar) {
        super(z51Var, volumeApp, ye2Var, ttVar);
        this.F = 0;
        this.E = volumeApp;
    }
}
