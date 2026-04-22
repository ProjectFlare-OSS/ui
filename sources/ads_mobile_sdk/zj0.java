package ads_mobile_sdk;

import android.content.Context;
import android.view.View;
import defpackage.cw0;
import defpackage.ei4;
import defpackage.gm4;
import defpackage.gv4;
import defpackage.i04;
import defpackage.jw4;
import defpackage.m81;
import defpackage.ow;
import defpackage.ow4;
import defpackage.tu4;
import defpackage.uq4;
import defpackage.y44;
import defpackage.ye0;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zj0 extends tm0 implements jw4 {
    public final g6 L;
    public final e2 M;
    public final kk2 N;
    public final e33 O;
    public final AtomicBoolean P;

    /* JADX WARN: Illegal instructions before constructor call */
    public zj0(Context context, defpackage.kf0 kf0Var, ye0 ye0Var, defpackage.kf0 kf0Var2, cm0 cm0Var, tu4 tu4Var, g6 g6Var, String str, e2 e2Var, uq4 uq4Var, ss0 ss0Var, kk2 kk2Var, e33 e33Var, rh2 rh2Var, h1 h1Var, ow4 ow4Var, dr0 dr0Var, gv4 gv4Var) {
        context.getClass();
        kf0Var.getClass();
        ye0Var.getClass();
        kf0Var2.getClass();
        cm0Var.getClass();
        tu4Var.getClass();
        g6Var.getClass();
        str.getClass();
        e2Var.getClass();
        uq4Var.getClass();
        ss0Var.getClass();
        kk2Var.getClass();
        e33Var.getClass();
        rh2Var.getClass();
        h1Var.getClass();
        ow4Var.getClass();
        dr0Var.getClass();
        gv4Var.getClass();
        Optional optionalOf = Optional.of(uq4Var);
        optionalOf.getClass();
        super(context, kf0Var, ye0Var, kf0Var2, cm0Var, tu4Var, str, rh2Var, h1Var, ow4Var, dr0Var, gv4Var, optionalOf);
        this.L = g6Var;
        this.M = e2Var;
        this.N = kk2Var;
        this.O = e33Var;
        a((View) ss0Var);
        a(ss0Var);
        this.P = new AtomicBoolean(false);
    }

    @Override // defpackage.jw4
    public final void a(Context context, boolean z, boolean z2) {
        context.getClass();
        kk2 kk2Var = this.N;
        iq0 iq0Var = iq0.CUI_NAME_ADSHOW;
        List listR = ei4.r(this.D.toString());
        e33 e33Var = this.O;
        if (c33.b().a == null) {
            o82 o82VarA = kk2.a(kk2Var, iq0Var, listR, e33Var);
            try {
                g6 g6Var = this.L;
                StackTraceElement[] stackTrace = new Exception().getStackTrace();
                stackTrace.getClass();
                g6Var.b(defpackage.bm.p0(stackTrace));
                if (!p()) {
                    defpackage.t83.g(o82VarA, null);
                    return;
                }
                cm0 cm0Var = this.e;
                cm0Var.getClass();
                Boolean bool = Boolean.FALSE;
                fl flVar = vl.b;
                if (((Boolean) cm0Var.a("gads:default_to_immersive:enabled", bool, flVar)).booleanValue()) {
                    cm0 cm0Var2 = this.e;
                    cm0Var2.getClass();
                    if (((Boolean) cm0Var2.a("gads:override_pub_immersive_setting:enabled", bool, flVar)).booleanValue() || !z2) {
                        this.u = true;
                    } else {
                        this.u = z;
                    }
                } else {
                    this.u = z;
                }
                a(context);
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
                    if (!(th instanceof tp0)) {
                        throw new bp0(th);
                    }
                    throw th;
                } finally {
                }
            }
        } else {
            p23 p23VarA = c33.a(iq0Var, cw0.a, true);
            try {
                g6 g6Var2 = this.L;
                StackTraceElement[] stackTrace2 = new Exception().getStackTrace();
                stackTrace2.getClass();
                g6Var2.b(defpackage.bm.p0(stackTrace2));
                if (!p()) {
                    defpackage.t83.g(p23VarA, null);
                    return;
                }
                cm0 cm0Var3 = this.e;
                cm0Var3.getClass();
                Boolean bool2 = Boolean.FALSE;
                fl flVar2 = vl.b;
                if (((Boolean) cm0Var3.a("gads:default_to_immersive:enabled", bool2, flVar2)).booleanValue()) {
                    cm0 cm0Var4 = this.e;
                    cm0Var4.getClass();
                    if (((Boolean) cm0Var4.a("gads:override_pub_immersive_setting:enabled", bool2, flVar2)).booleanValue() || !z2) {
                        this.u = true;
                    } else {
                        this.u = z;
                    }
                } else {
                    this.u = z;
                }
                a(context);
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
                    if (!(th2 instanceof tp0)) {
                        throw new bp0(th2);
                    }
                    throw th2;
                } finally {
                }
            }
        }
    }

    @Override // ads_mobile_sdk.vn0
    public final Object c(defpackage.ee0 ee0Var) {
        Object objA = a(new m81(1, "There was an internal error when attempting to show fullscreen content."), ee0Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    public final boolean p() {
        if (ow.c(this.a)) {
            fp0.a("Fullscreen ads that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://goo.gle/admob-interstitial-policies", (Throwable) null);
            r33.a(this.d, new vj0(this, null));
            r33.a("Application process is in background", null, 6);
            return false;
        }
        if (!this.P.getAndSet(true)) {
            return true;
        }
        fp0.a("This ad has already been shown.", (Throwable) null);
        r33.a(this.d, new wj0(this, null));
        r33.a("The ad has already been shown", null, 6);
        return false;
    }

    @Override // ads_mobile_sdk.vn0, defpackage.nz4
    public final Object a(m81 m81Var, defpackage.ee0 ee0Var) {
        Object objA = this.M.a(m81Var, ee0Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ads_mobile_sdk.vn0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(android.view.View r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof ads_mobile_sdk.yj0
            if (r0 == 0) goto L13
            r0 = r9
            ads_mobile_sdk.yj0 r0 = (ads_mobile_sdk.yj0) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.yj0 r0 = new ads_mobile_sdk.yj0
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.b
            int r1 = r0.d
            y44 r2 = defpackage.y44.a
            r3 = 2
            r4 = 1
            r5 = 0
            lf0 r6 = defpackage.lf0.a
            if (r1 == 0) goto L39
            if (r1 == r4) goto L33
            if (r1 != r3) goto L2d
            defpackage.wx4.L(r9)
            return r2
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r5
        L33:
            ads_mobile_sdk.zj0 r7 = r0.a
            defpackage.wx4.L(r9)
            goto L57
        L39:
            defpackage.wx4.L(r9)
            r0.a = r7
            r0.d = r4
            kf0 r9 = r7.d
            ads_mobile_sdk.sm0 r1 = new ads_mobile_sdk.sm0
            r1.<init>(r7, r8, r5)
            r9.getClass()
            ads_mobile_sdk.q33 r8 = new ads_mobile_sdk.q33
            r8.<init>(r1, r5)
            zv0 r1 = defpackage.zv0.a
            defpackage.mk5.T(r9, r1, r8, r3)
            if (r2 != r6) goto L57
            goto L63
        L57:
            ads_mobile_sdk.e2 r7 = r7.M
            r0.a = r5
            r0.d = r3
            y44 r7 = r7.o(r0)
            if (r7 != r6) goto L64
        L63:
            return r6
        L64:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.zj0.a(android.view.View, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0073 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ads_mobile_sdk.vn0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r9 instanceof ads_mobile_sdk.xj0
            if (r0 == 0) goto L13
            r0 = r9
            ads_mobile_sdk.xj0 r0 = (ads_mobile_sdk.xj0) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.xj0 r0 = new ads_mobile_sdk.xj0
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.b
            int r1 = r0.d
            y44 r2 = defpackage.y44.a
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            lf0 r7 = defpackage.lf0.a
            if (r1 == 0) goto L42
            if (r1 == r6) goto L3c
            if (r1 == r5) goto L36
            if (r1 != r4) goto L30
            defpackage.wx4.L(r9)
            goto L74
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r3
        L36:
            ads_mobile_sdk.zj0 r8 = r0.a
            defpackage.wx4.L(r9)
            goto L67
        L3c:
            ads_mobile_sdk.zj0 r8 = r0.a
            defpackage.wx4.L(r9)
            goto L52
        L42:
            defpackage.wx4.L(r9)
            r0.a = r8
            r0.d = r6
            ads_mobile_sdk.bs0 r9 = r8.j()
            r9.m = r3
            if (r2 != r7) goto L52
            goto L73
        L52:
            java.util.concurrent.atomic.AtomicBoolean r9 = r8.n
            boolean r9 = r9.get()
            if (r9 == 0) goto L67
            ads_mobile_sdk.e2 r9 = r8.M
            r0.a = r8
            r0.d = r5
            y44 r9 = r9.g(r0)
            if (r9 != r7) goto L67
            goto L73
        L67:
            ads_mobile_sdk.e2 r8 = r8.M
            r0.a = r3
            r0.d = r4
            java.lang.Object r8 = r8.a(r0)
            if (r8 != r7) goto L74
        L73:
            return r7
        L74:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.zj0.a(ee0):java.lang.Object");
    }
}
