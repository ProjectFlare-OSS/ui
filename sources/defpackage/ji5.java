package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ji5 implements lk5 {
    public static volatile ji5 E;
    public int A;
    public int B;
    public final long D;
    public final Context a;
    public final boolean b;
    public final p14 c;
    public final u35 d;
    public final ug5 e;
    public final if5 f;
    public final ci5 g;
    public final cs5 h;
    public final iu5 i;
    public final we5 j;
    public final ke1 k;
    public final hp5 l;
    public final do5 m;
    public final z85 n;
    public final lo5 o;
    public final String p;
    public ue5 q;
    public yq5 r;
    public f55 s;
    public le5 t;
    public no5 u;
    public Boolean w;
    public long x;
    public volatile Boolean y;
    public volatile boolean z;
    public boolean v = false;
    public final AtomicInteger C = new AtomicInteger(0);

    public ji5(hl5 hl5Var) {
        ku3 lu3Var;
        Context context;
        boolean z = false;
        Context context2 = hl5Var.a;
        p14 p14Var = new p14(10);
        this.c = p14Var;
        t83.e = p14Var;
        this.a = context2;
        this.b = hl5Var.e;
        this.y = hl5Var.b;
        this.p = hl5Var.g;
        int i = 1;
        this.z = true;
        if (hm5.h == null && context2 != null) {
            Object obj = hm5.g;
            synchronized (obj) {
                try {
                    if (hm5.h == null) {
                        synchronized (obj) {
                            xk5 xk5Var = hm5.h;
                            Context applicationContext = context2.getApplicationContext();
                            if (applicationContext == null) {
                                applicationContext = context2;
                            }
                            if (xk5Var == null || xk5Var.a != applicationContext) {
                                if (xk5Var != null) {
                                    el5.c();
                                    ym5.a();
                                    synchronized (rl5.class) {
                                        try {
                                            rl5 rl5Var = rl5.e;
                                            if (rl5Var != null && (context = (Context) rl5Var.c) != null && ((nl5) rl5Var.d) != null && rl5Var.b) {
                                                context.getContentResolver().unregisterContentObserver((nl5) rl5.e.d);
                                            }
                                            rl5.e = null;
                                        } finally {
                                        }
                                    }
                                }
                                tu tuVar = new tu(applicationContext, z);
                                if (tuVar instanceof Serializable) {
                                    lu3Var = new lu3(tuVar);
                                } else {
                                    mu3 mu3Var = new mu3();
                                    mu3Var.a = tuVar;
                                    lu3Var = mu3Var;
                                }
                                hm5.h = new xk5(applicationContext, lu3Var);
                                hm5.i.incrementAndGet();
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                } finally {
                }
            }
        }
        this.k = ke1.g;
        Long l = hl5Var.f;
        this.D = l != null ? l.longValue() : System.currentTimeMillis();
        u35 u35Var = new u35(this);
        u35Var.e = k14.b;
        this.d = u35Var;
        ug5 ug5Var = new ug5(this);
        ug5Var.s();
        this.e = ug5Var;
        if5 if5Var = new if5(this);
        if5Var.s();
        this.f = if5Var;
        iu5 iu5Var = new iu5(this);
        iu5Var.s();
        this.i = iu5Var;
        this.j = new we5(new gl5(hl5Var, this));
        this.n = new z85(this);
        hp5 hp5Var = new hp5(this);
        hp5Var.r();
        this.l = hp5Var;
        do5 do5Var = new do5(this);
        do5Var.r();
        this.m = do5Var;
        cs5 cs5Var = new cs5(this);
        cs5Var.r();
        this.h = cs5Var;
        lo5 lo5Var = new lo5(this);
        lo5Var.s();
        this.o = lo5Var;
        ci5 ci5Var = new ci5(this);
        ci5Var.s();
        this.g = ci5Var;
        s95 s95Var = hl5Var.d;
        boolean z2 = s95Var == null || s95Var.g == 0;
        if (context2.getApplicationContext() instanceof Application) {
            k(do5Var);
            if (((ji5) do5Var.b).a.getApplicationContext() instanceof Application) {
                Application application = (Application) ((ji5) do5Var.b).a.getApplicationContext();
                if (do5Var.d == null) {
                    do5Var.d = new ec5(i, do5Var);
                }
                if (z2) {
                    application.unregisterActivityLifecycleCallbacks(do5Var.d);
                    application.registerActivityLifecycleCallbacks(do5Var.d);
                    if5 if5Var2 = ((ji5) do5Var.b).f;
                    l(if5Var2);
                    if5Var2.o.b("Registered activity lifecycle callback");
                }
            }
        } else {
            l(if5Var);
            if5Var.j.b("Application context is not an Application");
        }
        ci5Var.y(new q85(23, this, hl5Var, z));
    }

    public static final void i(cc5 cc5Var) {
        if (cc5Var != null) {
            return;
        }
        xw.p("Component not created");
    }

    public static final void j(wq wqVar) {
        if (wqVar != null) {
            return;
        }
        xw.p("Component not created");
    }

    public static final void k(vd5 vd5Var) {
        if (vd5Var == null) {
            xw.p("Component not created");
        } else {
            if (vd5Var.c) {
                return;
            }
            xw.p("Component not initialized: ".concat(String.valueOf(vd5Var.getClass())));
        }
    }

    public static final void l(ik5 ik5Var) {
        if (ik5Var == null) {
            xw.p("Component not created");
        } else {
            if (ik5Var.c) {
                return;
            }
            xw.p("Component not initialized: ".concat(String.valueOf(ik5Var.getClass())));
        }
    }

    public static ji5 r(Context context, s95 s95Var, Long l) {
        Bundle bundle;
        if (s95Var != null) {
            Bundle bundle2 = s95Var.i;
            s95Var = new s95(s95Var.f, s95Var.g, s95Var.h, bundle2, null);
        }
        n95.j(context);
        n95.j(context.getApplicationContext());
        if (E == null) {
            synchronized (ji5.class) {
                try {
                    if (E == null) {
                        E = new ji5(new hl5(context, s95Var, l));
                    }
                } finally {
                }
            }
        } else if (s95Var != null && (bundle = s95Var.i) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            n95.j(E);
            E.y = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled"));
        }
        n95.j(E);
        return E;
    }

    @Override // defpackage.lk5
    public final if5 a() {
        if5 if5Var = this.f;
        l(if5Var);
        return if5Var;
    }

    @Override // defpackage.lk5
    public final ci5 b() {
        ci5 ci5Var = this.g;
        l(ci5Var);
        return ci5Var;
    }

    @Override // defpackage.lk5
    public final p14 c() {
        return this.c;
    }

    public final boolean d() {
        return g() == 0;
    }

    @Override // defpackage.lk5
    public final Context e() {
        return this.a;
    }

    @Override // defpackage.lk5
    public final ke1 f() {
        return this.k;
    }

    public final int g() {
        ci5 ci5Var = this.g;
        l(ci5Var);
        ci5Var.p();
        u35 u35Var = this.d;
        if (u35Var.C()) {
            return 1;
        }
        l(ci5Var);
        ci5Var.p();
        if (!this.z) {
            return 8;
        }
        ug5 ug5Var = this.e;
        j(ug5Var);
        ug5Var.p();
        Boolean boolValueOf = ug5Var.t().contains("measurement_enabled") ? Boolean.valueOf(ug5Var.t().getBoolean("measurement_enabled", true)) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue() ? 0 : 3;
        }
        p14 p14Var = ((ji5) u35Var.b).c;
        Boolean boolB = u35Var.B("firebase_analytics_collection_enabled");
        return boolB != null ? boolB.booleanValue() ? 0 : 4 : (this.y == null || this.y.booleanValue()) ? 0 : 7;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h() {
        /*
            r7 = this;
            boolean r0 = r7.v
            r1 = 0
            if (r0 == 0) goto L96
            ci5 r0 = r7.g
            l(r0)
            r0.p()
            java.lang.Boolean r0 = r7.w
            ke1 r2 = r7.k
            if (r0 == 0) goto L35
            long r3 = r7.x
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L35
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L8f
            r2.getClass()
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r5 = r7.x
            long r3 = r3 - r5
            long r3 = java.lang.Math.abs(r3)
            r5 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto L8f
        L35:
            r2.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            r7.x = r2
            iu5 r0 = r7.i
            j(r0)
            java.lang.String r2 = "android.permission.INTERNET"
            boolean r2 = r0.M(r2)
            if (r2 == 0) goto L75
            java.lang.String r2 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r2 = r0.M(r2)
            if (r2 == 0) goto L75
            android.content.Context r2 = r7.a
            tu r3 = defpackage.jh4.a(r2)
            boolean r3 = r3.d()
            r4 = 1
            if (r3 != 0) goto L74
            u35 r3 = r7.d
            boolean r3 = r3.s()
            if (r3 != 0) goto L74
            boolean r3 = defpackage.iu5.f0(r2)
            if (r3 == 0) goto L75
            boolean r2 = defpackage.iu5.I(r2)
            if (r2 == 0) goto L75
        L74:
            r1 = r4
        L75:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            r7.w = r2
            if (r1 == 0) goto L8f
            le5 r1 = r7.q()
            java.lang.String r1 = r1.w()
            boolean r0 = r0.t(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r7.w = r0
        L8f:
            java.lang.Boolean r7 = r7.w
            boolean r7 = r7.booleanValue()
            return r7
        L96:
            java.lang.String r7 = "AppMeasurement is not initialized"
            defpackage.xw.p(r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji5.h():boolean");
    }

    public final we5 m() {
        return this.j;
    }

    public final ue5 n() {
        k(this.q);
        return this.q;
    }

    public final yq5 o() {
        k(this.r);
        return this.r;
    }

    public final f55 p() {
        l(this.s);
        return this.s;
    }

    public final le5 q() {
        k(this.t);
        return this.t;
    }
}
