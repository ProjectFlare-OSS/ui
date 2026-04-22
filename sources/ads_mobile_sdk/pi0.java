package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import defpackage.aw3;
import defpackage.cw0;
import defpackage.gm4;
import defpackage.i04;
import defpackage.ow;
import defpackage.s82;
import defpackage.tu4;
import defpackage.y44;
import defpackage.yc2;
import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pi0 {
    public final Context a;
    public final tu4 b;
    public final kk2 c;
    public final cm0 d;
    public final defpackage.ku1 e;
    public final yc2 f;
    public String g;

    public pi0(Context context, tu4 tu4Var, kk2 kk2Var, cm0 cm0Var) {
        context.getClass();
        tu4Var.getClass();
        kk2Var.getClass();
        cm0Var.getClass();
        this.a = context;
        this.b = tu4Var;
        this.c = kk2Var;
        this.d = cm0Var;
        this.e = new aw3(new ni0(this));
        this.f = defpackage.ll0.a();
    }

    public static y44 a(pi0 pi0Var, mi0 mi0Var, Bundle bundle, String str) {
        kk2 kk2Var = pi0Var.c;
        iq0 iq0Var = iq0.CUI_NAME_LOG_EVENT_TO_FIREBASE_ANALYTICS;
        e33 e33VarB = ow.b();
        p23 p23VarC = c33.c();
        y44 y44Var = y44.a;
        cw0 cw0Var = cw0.a;
        if (p23VarC == null) {
            o82 o82VarA = kk2.a(kk2Var, iq0Var, cw0Var, e33VarB);
            try {
                try {
                    if (pi0Var.e.getValue() != null) {
                        Method method = Class.forName(pi0Var.d.D()).getMethod("logEvent", String.class, String.class, Bundle.class);
                        Bundle bundle2 = bundle.getBundle(mi0Var.a());
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putLong("_aeid", Long.parseLong(str));
                        String str2 = mi0Var.a;
                        mi0 mi0Var2 = mi0.b;
                        if (defpackage.um1.d(str2, "_ac")) {
                            bundle2.putInt("_r", 1);
                        }
                        method.invoke(pi0Var.e.getValue(), "am", mi0Var.a(), bundle2);
                    }
                } catch (Exception e) {
                    r33.a("Exception while calling Firebase Analytics SDK logEvent method", e, 4);
                    ((w23) pi0Var.b).a("FirebaseAnalyticsAdapter.invokeMethod logEvent for " + mi0Var, e);
                }
                defpackage.t83.g(o82VarA, null);
            } catch (Throwable th) {
                try {
                    o82VarA.b(th);
                    if (th instanceof gm4) {
                        throw th;
                    }
                    o82VarA.a(th);
                    if (th instanceof i04) {
                        throw new xq0(th);
                    }
                    if (th instanceof CancellationException) {
                        throw new vo0(th);
                    }
                    if (th instanceof tp0) {
                        throw th;
                    }
                    throw new bp0(th);
                } finally {
                }
            }
        } else {
            p23 p23VarA = c33.a(iq0Var, cw0Var, true);
            try {
                try {
                    if (pi0Var.e.getValue() != null) {
                        Method method2 = Class.forName(pi0Var.d.D()).getMethod("logEvent", String.class, String.class, Bundle.class);
                        Bundle bundle3 = bundle.getBundle(mi0Var.a());
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putLong("_aeid", Long.parseLong(str));
                        String str3 = mi0Var.a;
                        mi0 mi0Var3 = mi0.b;
                        if (defpackage.um1.d(str3, "_ac")) {
                            bundle3.putInt("_r", 1);
                        }
                        method2.invoke(pi0Var.e.getValue(), "am", mi0Var.a(), bundle3);
                    }
                } catch (Exception e2) {
                    r33.a("Exception while calling Firebase Analytics SDK logEvent method", e2, 4);
                    ((w23) pi0Var.b).a("FirebaseAnalyticsAdapter.invokeMethod logEvent for " + mi0Var, e2);
                }
                defpackage.t83.g(p23VarA, null);
            } catch (Throwable th2) {
                try {
                    p23VarA.b(th2);
                    if (th2 instanceof gm4) {
                        throw th2;
                    }
                    p23VarA.a(th2);
                    if (th2 instanceof i04) {
                        throw new xq0(th2);
                    }
                    if (th2 instanceof CancellationException) {
                        throw new vo0(th2);
                    }
                    if (th2 instanceof tp0) {
                        throw th2;
                    }
                    throw new bp0(th2);
                } finally {
                }
            }
        }
        return y44Var;
    }

    public final Object a(String str) {
        try {
            if (this.e.getValue() != null) {
                return Class.forName(this.d.D()).getMethod(str, null).invoke(this.e.getValue(), null);
            }
        } catch (Exception e) {
            r33.a("Exception while calling Firebase Analytics SDK method", e, 4);
            ((w23) this.b).a(s82.p("FirebaseAnalyticsAdapter.invokeMethod ", str), e);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.pi0 r4, defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof ads_mobile_sdk.oi0
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.oi0 r0 = (ads_mobile_sdk.oi0) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.oi0 r0 = new ads_mobile_sdk.oi0
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r4 = r0.b
            ads_mobile_sdk.pi0 r0 = r0.a
            defpackage.wx4.L(r5)
            r5 = r4
            r4 = r0
            goto L46
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L32:
            defpackage.wx4.L(r5)
            yc2 r5 = r4.f
            r0.a = r4
            r0.b = r5
            r0.e = r2
            java.lang.Object r0 = r5.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            java.lang.String r0 = r4.g     // Catch: java.lang.Throwable -> L58
            if (r0 == 0) goto L4b
            goto L5d
        L4b:
            java.lang.String r0 = "getGmpAppId"
            java.lang.Object r0 = r4.a(r0)     // Catch: java.lang.Throwable -> L58
            if (r0 == 0) goto L5a
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L58
            goto L5b
        L58:
            r4 = move-exception
            goto L61
        L5a:
            r0 = r3
        L5b:
            r4.g = r0     // Catch: java.lang.Throwable -> L58
        L5d:
            r5.c(r3)
            return r0
        L61:
            r5.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.pi0.a(ads_mobile_sdk.pi0, ee0):java.lang.Object");
    }
}
