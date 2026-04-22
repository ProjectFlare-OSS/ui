package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ec5 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ec5(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void a(Activity activity) {
    }

    private final void b(Activity activity) {
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004b A[Catch: all -> 0x0028, RuntimeException -> 0x002c, TryCatch #1 {RuntimeException -> 0x002c, blocks: (B:3:0x0005, B:5:0x0019, B:7:0x001f, B:22:0x004b, B:25:0x0052, B:27:0x0065, B:29:0x006d, B:35:0x007d, B:40:0x008a, B:15:0x0030, B:17:0x0037, B:19:0x0043), top: B:49:0x0005, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(defpackage.u95 r9, android.os.Bundle r10) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.b
            r1 = r0
            do5 r1 = (defpackage.do5) r1
            java.lang.Object r0 = r1.b     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            ji5 r0 = (defpackage.ji5) r0     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            if5 r2 = r0.f     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            defpackage.ji5.l(r2)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            sb0 r2 = r2.o     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            java.lang.String r3 = "onActivityCreated"
            r2.b(r3)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            android.content.Intent r2 = r9.h     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            if (r2 == 0) goto L99
            android.net.Uri r3 = r2.getData()     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            if (r3 == 0) goto L30
            boolean r4 = r3.isHierarchical()     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            if (r4 != 0) goto L26
            goto L30
        L26:
            r5 = r3
            goto L49
        L28:
            r0 = move-exception
            r8 = r0
            goto Lbb
        L2c:
            r0 = move-exception
            r8 = r0
            goto La6
        L30:
            android.os.Bundle r3 = r2.getExtras()     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            r4 = 0
            if (r3 == 0) goto L48
            java.lang.String r5 = "com.android.vending.referral_url"
            java.lang.String r3 = r3.getString(r5)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            boolean r5 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            if (r5 != 0) goto L48
            android.net.Uri r3 = android.net.Uri.parse(r3)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            goto L26
        L48:
            r5 = r4
        L49:
            if (r5 == 0) goto L99
            boolean r3 = r5.isHierarchical()     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            if (r3 != 0) goto L52
            goto L99
        L52:
            iu5 r3 = r0.i     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            defpackage.ji5.j(r3)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            java.lang.String r3 = "android.intent.extra.REFERRER_NAME"
            java.lang.String r2 = r2.getStringExtra(r3)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            java.lang.String r3 = "android-app://com.google.android.googlequicksearchbox/https/www.google.com"
            boolean r3 = r3.equals(r2)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            if (r3 != 0) goto L7a
            java.lang.String r3 = "https://www.google.com"
            boolean r3 = r3.equals(r2)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            if (r3 != 0) goto L7a
            java.lang.String r3 = "android-app://com.google.appcrawler"
            boolean r2 = r3.equals(r2)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            if (r2 == 0) goto L76
            goto L7a
        L76:
            java.lang.String r2 = "auto"
        L78:
            r6 = r2
            goto L7d
        L7a:
            java.lang.String r2 = "gs"
            goto L78
        L7d:
            java.lang.String r2 = "referrer"
            java.lang.String r7 = r5.getQueryParameter(r2)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            if (r10 != 0) goto L88
            r2 = 1
        L86:
            r4 = r2
            goto L8a
        L88:
            r2 = 0
            goto L86
        L8a:
            ci5 r0 = r0.g     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            defpackage.ji5.l(r0)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            am5 r2 = new am5     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            r3 = r8
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            r0.y(r2)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2c
            goto Lb6
        L99:
            java.lang.Object r8 = r1.b
            ji5 r8 = (defpackage.ji5) r8
        L9d:
            hp5 r8 = r8.l
            defpackage.ji5.k(r8)
            r8.x(r9, r10)
            return
        La6:
            java.lang.Object r0 = r1.b     // Catch: java.lang.Throwable -> L28
            ji5 r0 = (defpackage.ji5) r0     // Catch: java.lang.Throwable -> L28
            if5 r0 = r0.f     // Catch: java.lang.Throwable -> L28
            defpackage.ji5.l(r0)     // Catch: java.lang.Throwable -> L28
            sb0 r0 = r0.g     // Catch: java.lang.Throwable -> L28
            java.lang.String r2 = "Throwable caught in onActivityCreated"
            r0.c(r8, r2)     // Catch: java.lang.Throwable -> L28
        Lb6:
            java.lang.Object r8 = r1.b
            ji5 r8 = (defpackage.ji5) r8
            goto L9d
        Lbb:
            java.lang.Object r0 = r1.b
            ji5 r0 = (defpackage.ji5) r0
            hp5 r0 = r0.l
            defpackage.ji5.k(r0)
            r0.x(r9, r10)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec5.c(u95, android.os.Bundle):void");
    }

    public void d(u95 u95Var) {
        hp5 hp5Var = ((ji5) ((do5) this.b).b).l;
        ji5.k(hp5Var);
        synchronized (hp5Var.m) {
            try {
                if (Objects.equals(hp5Var.h, u95Var)) {
                    hp5Var.h = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((ji5) hp5Var.b).d.D()) {
            hp5Var.g.remove(Integer.valueOf(u95Var.f));
        }
    }

    public void e(u95 u95Var) {
        ji5 ji5Var = (ji5) ((do5) this.b).b;
        hp5 hp5Var = ji5Var.l;
        ji5.k(hp5Var);
        synchronized (hp5Var.m) {
            hp5Var.l = false;
            hp5Var.i = true;
        }
        ji5 ji5Var2 = (ji5) hp5Var.b;
        ji5Var2.k.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (ji5Var2.d.D()) {
            to5 to5VarU = hp5Var.u(u95Var);
            hp5Var.e = hp5Var.d;
            hp5Var.d = null;
            ci5 ci5Var = ji5Var2.g;
            ji5.l(ci5Var);
            ci5Var.y(new g25(hp5Var, to5VarU, jElapsedRealtime));
        } else {
            hp5Var.d = null;
            ci5 ci5Var2 = ji5Var2.g;
            ji5.l(ci5Var2);
            ci5Var2.y(new q65(hp5Var, jElapsedRealtime));
        }
        cs5 cs5Var = ji5Var.h;
        ji5.k(cs5Var);
        ji5 ji5Var3 = (ji5) cs5Var.b;
        ji5Var3.k.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        ci5 ci5Var3 = ji5Var3.g;
        ji5.l(ci5Var3);
        ci5Var3.y(new lr5(cs5Var, jElapsedRealtime2, 1));
    }

    public void f(u95 u95Var) {
        ji5 ji5Var = (ji5) ((do5) this.b).b;
        cs5 cs5Var = ji5Var.h;
        ji5.k(cs5Var);
        ji5 ji5Var2 = (ji5) cs5Var.b;
        ji5Var2.k.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ci5 ci5Var = ji5Var2.g;
        ji5.l(ci5Var);
        ci5Var.y(new lr5(cs5Var, jElapsedRealtime, 0));
        hp5 hp5Var = ji5Var.l;
        ji5.k(hp5Var);
        Object obj = hp5Var.m;
        synchronized (obj) {
            hp5Var.l = true;
            if (!Objects.equals(u95Var, hp5Var.h)) {
                synchronized (obj) {
                    hp5Var.h = u95Var;
                    hp5Var.i = false;
                    ji5 ji5Var3 = (ji5) hp5Var.b;
                    if (ji5Var3.d.D()) {
                        hp5Var.j = null;
                        ci5 ci5Var2 = ji5Var3.g;
                        ji5.l(ci5Var2);
                        ci5Var2.y(new zo5(hp5Var, 1));
                    }
                }
            }
        }
        ji5 ji5Var4 = (ji5) hp5Var.b;
        if (!ji5Var4.d.D()) {
            hp5Var.d = hp5Var.j;
            ci5 ci5Var3 = ji5Var4.g;
            ji5.l(ci5Var3);
            ci5Var3.y(new zo5(hp5Var, 0));
            return;
        }
        hp5Var.y(u95Var.g, hp5Var.u(u95Var), false);
        z85 z85Var = ((ji5) hp5Var.b).n;
        ji5.i(z85Var);
        ji5 ji5Var5 = (ji5) z85Var.b;
        ji5Var5.k.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        ci5 ci5Var4 = ji5Var5.g;
        ji5.l(ci5Var4);
        ci5Var4.y(new q65(z85Var, jElapsedRealtime2));
    }

    public void g(u95 u95Var, Bundle bundle) {
        to5 to5Var;
        hp5 hp5Var = ((ji5) ((do5) this.b).b).l;
        ji5.k(hp5Var);
        if (!((ji5) hp5Var.b).d.D() || bundle == null || (to5Var = (to5) hp5Var.g.get(Integer.valueOf(u95Var.f))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", to5Var.c);
        bundle2.putString("name", to5Var.a);
        bundle2.putString("referrer_name", to5Var.b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.a) {
            case 0:
                ((gc5) this.b).c(new ea5(this, bundle, activity));
                break;
            default:
                c(u95.a(activity), bundle);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        switch (this.a) {
            case 0:
                ((gc5) this.b).c(new ub5(this, activity, 4));
                break;
            default:
                d(u95.a(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        switch (this.a) {
            case 0:
                ((gc5) this.b).c(new ub5(this, activity, 2));
                break;
            default:
                e(u95.a(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        switch (this.a) {
            case 0:
                ((gc5) this.b).c(new ub5(this, activity, 1));
                break;
            default:
                f(u95.a(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        switch (this.a) {
            case 0:
                a85 a85Var = new a85();
                ((gc5) this.b).c(new ea5(this, activity, a85Var));
                Bundle bundleF = a85Var.F(50L);
                if (bundleF != null) {
                    bundle.putAll(bundleF);
                }
                break;
            default:
                g(u95.a(activity), bundle);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.a) {
            case 0:
                ((gc5) this.b).c(new ub5(this, activity, 0));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        switch (this.a) {
            case 0:
                ((gc5) this.b).c(new ub5(this, activity, 3));
                break;
        }
    }
}
