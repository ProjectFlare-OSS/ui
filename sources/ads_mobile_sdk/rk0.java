package ads_mobile_sdk;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import defpackage.as4;
import defpackage.cw0;
import defpackage.gm4;
import defpackage.i04;
import defpackage.lw4;
import defpackage.mk5;
import defpackage.mr4;
import defpackage.tl4;
import defpackage.tu4;
import defpackage.ud2;
import defpackage.yx4;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rk0 extends tl1 {
    public final zl2 A;
    public final com.google.gson.a B;
    public final tu4 C;
    public final t32 D;
    public Point E;
    public Point F;
    public long G;
    public long H;
    public final AtomicBoolean I;
    public final defpackage.fq1 g;
    public final defpackage.kf0 h;
    public final defpackage.kf0 i;
    public final g6 j;
    public final cl1 k;
    public final sn1 l;
    public final defpackage.xd2 m;
    public final kk2 n;
    public final e33 o;
    public final mr4 p;
    public final lw4 q;
    public final qa3 r;
    public final mz1 s;
    public final pd0 t;
    public final rr1 u;
    public final xr1 v;
    public final rh2 w;
    public final h1 x;
    public final boolean y;
    public final cm0 z;

    public rk0(defpackage.fq1 fq1Var, defpackage.kf0 kf0Var, defpackage.kf0 kf0Var2, g6 g6Var, cl1 cl1Var, sn1 sn1Var, defpackage.xd2 xd2Var, kk2 kk2Var, e33 e33Var, mr4 mr4Var, lw4 lw4Var, qa3 qa3Var, mz1 mz1Var, pd0 pd0Var, ki2 ki2Var, e2 e2Var, rr1 rr1Var, xr1 xr1Var, rh2 rh2Var, h1 h1Var, boolean z, cm0 cm0Var, zl2 zl2Var, com.google.gson.a aVar, tu4 tu4Var, t32 t32Var) {
        fq1Var.getClass();
        kf0Var.getClass();
        kf0Var2.getClass();
        g6Var.getClass();
        cl1Var.getClass();
        sn1Var.getClass();
        xd2Var.getClass();
        kk2Var.getClass();
        e33Var.getClass();
        mr4Var.getClass();
        lw4Var.getClass();
        qa3Var.getClass();
        mz1Var.getClass();
        pd0Var.getClass();
        ki2Var.getClass();
        e2Var.getClass();
        rr1Var.getClass();
        xr1Var.getClass();
        rh2Var.getClass();
        h1Var.getClass();
        cm0Var.getClass();
        zl2Var.getClass();
        aVar.getClass();
        tu4Var.getClass();
        t32Var.getClass();
        this.g = fq1Var;
        this.h = kf0Var;
        this.i = kf0Var2;
        this.j = g6Var;
        this.k = cl1Var;
        this.l = sn1Var;
        this.m = xd2Var;
        this.n = kk2Var;
        this.o = e33Var;
        this.p = mr4Var;
        this.q = lw4Var;
        this.r = qa3Var;
        this.s = mz1Var;
        this.t = pd0Var;
        this.u = rr1Var;
        this.v = xr1Var;
        this.w = rh2Var;
        this.x = h1Var;
        this.y = z;
        this.z = cm0Var;
        this.A = zl2Var;
        this.B = aVar;
        this.C = tu4Var;
        this.D = t32Var;
        this.E = new Point();
        this.F = new Point();
        new AtomicBoolean(false);
        this.I = new AtomicBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(ads_mobile_sdk.rk0 r5, defpackage.yx4 r6, defpackage.ee0 r7) {
        /*
            r5.getClass()
            boolean r0 = r7 instanceof ads_mobile_sdk.pk0
            if (r0 == 0) goto L16
            r0 = r7
            ads_mobile_sdk.pk0 r0 = (ads_mobile_sdk.pk0) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.e = r1
            goto L1b
        L16:
            ads_mobile_sdk.pk0 r0 = new ads_mobile_sdk.pk0
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r7 = r0.c
            int r1 = r0.e
            r2 = 1
            y44 r3 = defpackage.y44.a
            r4 = 0
            if (r1 == 0) goto L36
            if (r1 != r2) goto L30
            yx4 r6 = r0.b
            ads_mobile_sdk.rk0 r5 = r0.a
            defpackage.wx4.L(r7)
            goto La4
        L30:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r4
        L36:
            defpackage.wx4.L(r7)
            ads_mobile_sdk.rh2 r7 = r5.w
            ads_mobile_sdk.rh2 r1 = ads_mobile_sdk.rh2.g
            if (r7 != r1) goto L40
            return r3
        L40:
            fq1 r7 = r5.g
            java.lang.String r1 = "overlay"
            if (r7 != 0) goto L47
            goto L4c
        L47:
            fq1 r7 = r7.D(r1)     // Catch: java.lang.Exception -> L4c
            goto L4d
        L4c:
            r7 = r4
        L4d:
            if (r7 == 0) goto Lbb
            jx1 r7 = r7.a
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L58
            goto Lbb
        L58:
            java.lang.ref.WeakReference r7 = r5.d
            java.lang.Object r7 = r7.get()
            ads_mobile_sdk.bs0 r7 = (ads_mobile_sdk.bs0) r7
            if (r7 == 0) goto L6e
            java.util.concurrent.atomic.AtomicBoolean r1 = r7.j
            if (r1 == 0) goto L6e
            boolean r1 = r1.get()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
        L6e:
            if (r7 == 0) goto L79
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r1 = defpackage.um1.d(r4, r1)
            if (r1 == 0) goto L79
            goto Lbb
        L79:
            if (r7 == 0) goto L8f
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r1 = defpackage.um1.d(r4, r1)
            if (r1 == 0) goto L8f
            r1 = r6
            ads_mobile_sdk.xn1 r1 = (ads_mobile_sdk.xn1) r1
            android.widget.FrameLayout r1 = r1.d()
            if (r1 == 0) goto L8f
            r1.removeView(r7)
        L8f:
            ads_mobile_sdk.rr1 r7 = r5.u
            r0.a = r5
            r0.b = r6
            r0.e = r2
            r7.getClass()
            java.lang.Object r7 = ads_mobile_sdk.rr1.a(r7, r0)
            lf0 r0 = defpackage.lf0.a
            if (r7 != r0) goto La4
            r3 = r0
            goto Lbb
        La4:
            ads_mobile_sdk.bs0 r7 = (ads_mobile_sdk.bs0) r7
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r7)
            r5.getClass()
            r5.d = r0
            ads_mobile_sdk.xn1 r6 = (ads_mobile_sdk.xn1) r6
            android.widget.FrameLayout r5 = r6.d()
            if (r5 == 0) goto Lbb
            r5.addView(r7)
        Lbb:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.rk0.b(ads_mobile_sdk.rk0, yx4, ee0):java.lang.Object");
    }

    @Override // ads_mobile_sdk.tl1
    public final void a(View view, int i) {
        boolean zB;
        ((ud2) this.m).getClass();
        defpackage.fq1 fq1Var = this.g;
        if (fq1Var == null) {
            zB = false;
        } else {
            try {
                zB = fq1Var.A("allow_sdk_custom_click_gesture").b();
            } catch (Exception unused) {
                zB = false;
            }
        }
        defpackage.fq1 fq1Var2 = null;
        if (!zB) {
            if (!j()) {
                fp0.c("Custom click reporting failed. Ad unit id is not in the allow list.", null);
                return;
            } else if (!this.I.get()) {
                fp0.c("Custom click reporting failed. enableCustomClickGesture is not set.", null);
                return;
            }
        }
        yx4 yx4Var = (yx4) this.c.get();
        if (yx4Var == null) {
            fp0.a("Ad should be associated with an ad view before calling performClickForCustomGesture()", null, null, 6);
            return;
        }
        kk2 kk2Var = this.n;
        e33 e33Var = this.o;
        sn1 sn1Var = this.l;
        xn1 xn1Var = (xn1) yx4Var;
        FrameLayout frameLayoutC = xn1Var.c();
        Map mapB = xn1Var.b();
        ImageView.ScaleType scaleTypeE = xn1Var.e();
        if (scaleTypeE == null) {
            scaleTypeE = ImageView.ScaleType.CENTER_INSIDE;
        }
        on1 on1VarD = as4.d(kk2Var, e33Var, sn1Var, frameLayoutC, mapB, scaleTypeE);
        String strA = a(view, xn1Var.b());
        defpackage.fq1 fq1VarA = this.l.a(strA, this.F, this.E);
        if (zB) {
            defpackage.fq1 fq1Var3 = this.g;
            sn1 sn1Var2 = this.l;
            Point point = this.F;
            Point point2 = this.E;
            sn1Var2.getClass();
            try {
                defpackage.fq1 fq1Var4 = new defpackage.fq1();
                if (point != null) {
                    fq1Var4.u(Integer.valueOf(point.x), "x");
                    fq1Var4.u(Integer.valueOf(point.y), "y");
                }
                defpackage.fq1 fq1Var5 = new defpackage.fq1();
                if (point2 != null) {
                    fq1Var5.u(Integer.valueOf(point2.x), "x");
                    fq1Var5.u(Integer.valueOf(point2.y), "y");
                }
                defpackage.fq1 fq1Var6 = new defpackage.fq1();
                fq1Var6.t("start_point", fq1Var4);
                fq1Var6.t("end_point", fq1Var5);
                fq1Var6.u(Integer.valueOf(i), "duration_ms");
                fq1Var2 = fq1Var6;
            } catch (Exception e) {
                fp0.a("Error occurred while grabbing custom click gesture signals.", e);
            }
            fq1Var3.t("custom_click_gesture_signal", fq1Var2);
        }
        a(this, xn1Var.c(), on1VarD, strA, fq1VarA, true, 16);
    }

    @Override // ads_mobile_sdk.tl1
    public final void c() {
        yx4 yx4Var = (yx4) this.c.get();
        if (yx4Var == null) {
            fp0.a("Ad should be associated with an ad view before click happens.", null, null, 6);
            return;
        }
        kk2 kk2Var = this.n;
        e33 e33Var = this.o;
        sn1 sn1Var = this.l;
        xn1 xn1Var = (xn1) yx4Var;
        FrameLayout frameLayoutC = xn1Var.c();
        Map mapB = xn1Var.b();
        ImageView.ScaleType scaleTypeE = xn1Var.e();
        if (scaleTypeE == null) {
            scaleTypeE = ImageView.ScaleType.CENTER_INSIDE;
        }
        on1 on1VarD = as4.d(kk2Var, e33Var, sn1Var, frameLayoutC, mapB, scaleTypeE);
        String strA = a((View) this.f.get(), xn1Var.b());
        a(this, xn1Var.c(), on1VarD, strA, this.l.a(strA, this.F, this.E), false, 48);
    }

    @Override // ads_mobile_sdk.tl1
    public final boolean d() {
        if (e() == 0) {
            return true;
        }
        ((ud2) this.m).getClass();
        return false;
    }

    @Override // ads_mobile_sdk.tl1
    public final int e() {
        ((ud2) this.m).getClass();
        return 0;
    }

    public final boolean j() {
        defpackage.fq1 fq1Var = this.g;
        if (fq1Var == null) {
            return false;
        }
        try {
            return fq1Var.A("allow_custom_click_gesture").b();
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // ads_mobile_sdk.tl1
    public final boolean k() {
        return (this.k.p.isEmpty() || this.k.q == null) ? false : true;
    }

    @Override // ads_mobile_sdk.tl1
    public final void b(FrameLayout frameLayout, ImageView.ScaleType scaleType, Map map) {
        frameLayout.getClass();
        map.getClass();
        scaleType.getClass();
        mk5.T(this.h, null, new jk0(this, as4.d(this.n, this.o, this.l, frameLayout, map, scaleType), null, a(frameLayout), !this.x.o0 ? false : !this.y, null), 3);
    }

    @Override // ads_mobile_sdk.tl1
    public final defpackage.fq1 b(FrameLayout frameLayout, ImageView.ScaleType scaleType, LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        scaleType.getClass();
        defpackage.fq1 fq1Var = new defpackage.fq1();
        fq1Var.t("nas", a(frameLayout, scaleType, linkedHashMap));
        if (this.I.get() && j()) {
            fq1Var.v("custom_click_gesture_eligible", Boolean.TRUE);
        }
        return fq1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.rk0 r12, defpackage.yx4 r13, defpackage.ee0 r14) throws java.lang.Throwable {
        /*
            r12.getClass()
            boolean r0 = r14 instanceof ads_mobile_sdk.ok0
            if (r0 == 0) goto L16
            r0 = r14
            ads_mobile_sdk.ok0 r0 = (ads_mobile_sdk.ok0) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.e = r1
            goto L1b
        L16:
            ads_mobile_sdk.ok0 r0 = new ads_mobile_sdk.ok0
            r0.<init>(r12, r14)
        L1b:
            java.lang.Object r14 = r0.c
            int r1 = r0.e
            r2 = 0
            r3 = 1
            y44 r4 = defpackage.y44.a
            if (r1 == 0) goto L38
            if (r1 != r3) goto L32
            android.view.WindowManager r12 = r0.b
            ads_mobile_sdk.rk0 r13 = r0.a
            defpackage.wx4.L(r14)
            r11 = r13
            r13 = r12
            r12 = r11
            goto L7b
        L32:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r12)
            return r2
        L38:
            defpackage.wx4.L(r14)
            ads_mobile_sdk.h1 r14 = r12.x
            boolean r14 = r14.o0
            if (r14 != 0) goto L42
            goto L46
        L42:
            boolean r14 = r12.y
            if (r14 == 0) goto L47
        L46:
            return r4
        L47:
            ads_mobile_sdk.xn1 r13 = (ads_mobile_sdk.xn1) r13
            android.widget.FrameLayout r13 = r13.c()
            if (r13 == 0) goto L54
            android.content.Context r13 = r13.getContext()
            goto L55
        L54:
            r13 = r2
        L55:
            boolean r14 = r13 instanceof android.app.Activity
            if (r14 == 0) goto L5c
            r2 = r13
            android.app.Activity r2 = (android.app.Activity) r2
        L5c:
            if (r2 != 0) goto L5f
            return r4
        L5f:
            java.lang.Class<android.view.WindowManager> r13 = android.view.WindowManager.class
            java.lang.Object r13 = r2.getSystemService(r13)
            android.view.WindowManager r13 = (android.view.WindowManager) r13
            ads_mobile_sdk.xr1 r14 = r12.v
            r0.a = r12
            r0.b = r13
            r0.e = r3
            r14.getClass()
            java.lang.Object r14 = ads_mobile_sdk.xr1.a(r14, r0)
            lf0 r0 = defpackage.lf0.a
            if (r14 != r0) goto L7b
            return r0
        L7b:
            ads_mobile_sdk.bs0 r14 = (ads_mobile_sdk.bs0) r14
            ads_mobile_sdk.sn1 r0 = r12.l
            r0.getClass()
            android.view.WindowManager$LayoutParams r5 = new android.view.WindowManager$LayoutParams
            r9 = 0
            r10 = -2
            r6 = -2
            r7 = -2
            r8 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            ads_mobile_sdk.cm0 r0 = r0.b
            r0.getClass()
            r1 = 808(0x328, float:1.132E-42)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            ads_mobile_sdk.kl r2 = ads_mobile_sdk.vl.f
            java.lang.String r3 = "gads:policy_validator_layoutparam:flags"
            java.lang.Object r0 = r0.a(r3, r1, r2)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r5.flags = r0
            r0 = 2
            r5.type = r0
            r0 = 8388659(0x800033, float:1.1755015E-38)
            r5.gravity = r0
            r13.addView(r14, r5)
            java.lang.ref.WeakReference r13 = new java.lang.ref.WeakReference
            r13.<init>(r14)
            r12.e = r13
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.rk0.a(ads_mobile_sdk.rk0, yx4, ee0):java.lang.Object");
    }

    @Override // ads_mobile_sdk.tl1
    public final void a(String str) {
        str.getClass();
        a(this, null, null, str, null, false, 48);
    }

    @Override // ads_mobile_sdk.tl1
    public final void a(View view, FrameLayout frameLayout, LinkedHashMap linkedHashMap, ImageView.ScaleType scaleType) {
        view.getClass();
        linkedHashMap.getClass();
        scaleType.getClass();
        mk5.T(this.h, null, new fk0(this, null), 3);
        on1 on1VarD = as4.d(this.n, this.o, this.l, frameLayout, linkedHashMap, scaleType);
        String strA = a(view, linkedHashMap);
        a(this, frameLayout, on1VarD, strA, this.l.a(strA, this.F, this.E), false, 48);
    }

    public static void a(rk0 rk0Var, FrameLayout frameLayout, on1 on1Var, String str, defpackage.fq1 fq1Var, boolean z, int i) {
        if ((i & 32) != 0) {
            z = false;
        }
        mk5.T(rk0Var.h, null, new gk0(rk0Var, on1Var, fq1Var, null, str, frameLayout, z, null), 3);
    }

    @Override // ads_mobile_sdk.tl1
    public final void a(FrameLayout frameLayout, ImageView.ScaleType scaleType, Map map) {
        frameLayout.getClass();
        map.getClass();
        scaleType.getClass();
        mk5.T(this.h, null, new hk0(this, null), 3);
        mk5.T(this.h, null, new ik0(this, as4.d(this.n, this.o, this.l, frameLayout, map, scaleType), null, a(frameLayout), !this.x.o0 ? false : !this.y, null), 3);
    }

    public final String a(FrameLayout frameLayout) {
        kk2 kk2Var = this.n;
        iq0 iq0Var = iq0.CUI_NAME_VIEW_SIGNALS;
        e33 e33Var = this.o;
        p23 p23Var = c33.b().a;
        cw0 cw0Var = cw0.a;
        if (p23Var == null) {
            o82 o82VarA = kk2.a(kk2Var, iq0Var, cw0Var, e33Var);
            try {
                String strA = this.j.a(frameLayout);
                defpackage.t83.g(o82VarA, null);
                return strA;
            } catch (Throwable th) {
                try {
                    o82VarA.b(th);
                    if (!(th instanceof gm4)) {
                        o82VarA.a(th);
                        if (!(th instanceof i04)) {
                            if (!(th instanceof CancellationException)) {
                                if (th instanceof tp0) {
                                    throw th;
                                }
                                throw new bp0(th);
                            }
                            throw new vo0(th);
                        }
                        throw new xq0(th);
                    }
                    throw th;
                } finally {
                }
            }
        } else {
            p23 p23VarA = c33.a(iq0Var, cw0Var, true);
            try {
                String strA2 = this.j.a(frameLayout);
                defpackage.t83.g(p23VarA, null);
                return strA2;
            } catch (Throwable th2) {
                try {
                    p23VarA.b(th2);
                    if (!(th2 instanceof gm4)) {
                        p23VarA.a(th2);
                        if (!(th2 instanceof i04)) {
                            if (!(th2 instanceof CancellationException)) {
                                if (th2 instanceof tp0) {
                                    throw th2;
                                }
                                throw new bp0(th2);
                            }
                            throw new vo0(th2);
                        }
                        throw new xq0(th2);
                    }
                    throw th2;
                } finally {
                }
            }
        }
    }

    public final String a(View view, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (defpackage.um1.d(view, (View) ((WeakReference) entry.getValue()).get())) {
                return str;
            }
        }
        al1 al1Var = this.k.b;
        if (al1Var != null && tl4.a[al1Var.ordinal()] == 1) {
            return "3099";
        }
        return null;
    }

    @Override // ads_mobile_sdk.tl1
    public final defpackage.fq1 a(FrameLayout frameLayout, ImageView.ScaleType scaleType, LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        scaleType.getClass();
        on1 on1VarD = as4.d(this.n, this.o, this.l, frameLayout, linkedHashMap, scaleType);
        defpackage.fq1 fq1Var = new defpackage.fq1();
        fq1Var.t("asset_view_signal", on1VarD.a);
        fq1Var.t("ad_view_signal", on1VarD.b);
        fq1Var.t("scroll_view_signal", on1VarD.c);
        fq1Var.t("lock_screen_signal", on1VarD.d);
        return fq1Var;
    }

    @Override // ads_mobile_sdk.tl1
    public final void a() {
    }

    @Override // ads_mobile_sdk.tl1
    public final void a(FrameLayout frameLayout, MotionEvent motionEvent) {
        motionEvent.getClass();
        this.l.getClass();
        int[] iArr = new int[2];
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(iArr);
        }
        this.E = new Point(((int) motionEvent.getRawX()) - iArr[0], ((int) motionEvent.getRawY()) - iArr[1]);
        this.p.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.H = jCurrentTimeMillis;
        if (motionEvent.getAction() == 0) {
            this.r.a = motionEvent;
            this.G = jCurrentTimeMillis;
            this.F = this.E;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        Point point = this.E;
        motionEventObtain.setLocation(point.x, point.y);
        g6 g6Var = this.j;
        g6Var.getClass();
        g6Var.b().a(motionEventObtain);
        motionEventObtain.recycle();
    }

    @Override // ads_mobile_sdk.tl1
    public final void a(WeakReference weakReference, FrameLayout frameLayout, LinkedHashMap linkedHashMap, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        weakReference.getClass();
        linkedHashMap.getClass();
        onTouchListener.getClass();
        onClickListener.getClass();
        this.c = weakReference;
        this.E = new Point();
        this.F = new Point();
        if (frameLayout != null) {
            mk5.T(this.i, null, new qk0(this, frameLayout, weakReference, null), 3);
        }
        if (frameLayout != null) {
            frameLayout.setOnTouchListener(onTouchListener);
            frameLayout.setClickable(true);
            frameLayout.setOnClickListener(onClickListener);
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            View view = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
            if (view != null) {
                view.setOnTouchListener(onTouchListener);
                view.setClickable(true);
                view.setOnClickListener(onClickListener);
            }
        }
    }

    @Override // ads_mobile_sdk.tl1
    public final void a(FrameLayout frameLayout, LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        this.c = new WeakReference(null);
        this.d = new WeakReference(null);
        this.E = new Point();
        this.F = new Point();
    }
}
