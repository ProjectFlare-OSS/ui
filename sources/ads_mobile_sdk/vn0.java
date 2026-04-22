package ads_mobile_sdk;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.textclassifier.TextClassifier;
import android.webkit.CookieManager;
import android.widget.RelativeLayout;
import android.widget.Toolbar;
import com.tombayley.volumepanel.R;
import defpackage.dx4;
import defpackage.ea4;
import defpackage.ex4;
import defpackage.fx4;
import defpackage.gr4;
import defpackage.jc2;
import defpackage.m81;
import defpackage.mk5;
import defpackage.n80;
import defpackage.nz4;
import defpackage.q81;
import defpackage.sp3;
import defpackage.tu4;
import defpackage.ve4;
import defpackage.we4;
import defpackage.y44;
import defpackage.yc2;
import defpackage.ye0;
import defpackage.ye4;
import defpackage.ze4;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vn0 extends defpackage.ei2 implements nz4, dx4 {
    public static final /* synthetic */ defpackage.dr1[] C;
    public defpackage.ep1 A;
    public boolean B;
    public final Context a;
    public final defpackage.kf0 b;
    public final ye0 c;
    public final defpackage.kf0 d;
    public final cm0 e;
    public final tu4 f;
    public final String g;
    public final dr0 h;
    public final gr4 i;
    public final Optional j;
    public defpackage.ep1 k;
    public n80 l;
    public final oy2 m;
    public final AtomicBoolean n;
    public final AtomicBoolean o;
    public RelativeLayout p;
    public View q;
    public rr r;
    public boolean s;
    public yr t;
    public boolean u;
    public boolean v;
    public boolean w;
    public Toolbar x;
    public final yc2 y;
    public boolean z;

    static {
        jc2 jc2Var = new jc2(vn0.class, "hasContentViewBeenSet", "getHasContentViewBeenSet()Z", 0);
        defpackage.x33.a.getClass();
        C = new defpackage.dr1[]{jc2Var};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vn0(Context context, defpackage.kf0 kf0Var, ye0 ye0Var, defpackage.kf0 kf0Var2, cm0 cm0Var, tu4 tu4Var, String str, dr0 dr0Var, gr4 gr4Var, Optional optional) {
        super(true);
        context.getClass();
        kf0Var.getClass();
        ye0Var.getClass();
        kf0Var2.getClass();
        cm0Var.getClass();
        tu4Var.getClass();
        str.getClass();
        dr0Var.getClass();
        gr4Var.getClass();
        optional.getClass();
        this.a = context;
        this.b = kf0Var;
        this.c = ye0Var;
        this.d = kf0Var2;
        this.e = cm0Var;
        this.f = tu4Var;
        this.g = str;
        this.h = dr0Var;
        this.i = gr4Var;
        this.j = optional;
        this.m = new oy2(Boolean.FALSE);
        this.n = new AtomicBoolean(false);
        this.o = new AtomicBoolean(false);
        this.y = defpackage.ll0.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f9, code lost:
    
        if (defpackage.mk5.p0(r10, r3, r0) != r7) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c4 A[Catch: all -> 0x0036, PHI: r1 r9
      0x00c4: PHI (r1v3 ??) = (r1v8 ??), (r1v9 ??) binds: [B:52:0x00c1, B:21:0x003f] A[DONT_GENERATE, DONT_INLINE]
      0x00c4: PHI (r9v8 yc2) = (r9v7 yc2), (r9v15 yc2) binds: [B:52:0x00c1, B:21:0x003f] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x0036, blocks: (B:15:0x0031, B:54:0x00c4, B:56:0x00c8, B:58:0x00cc, B:59:0x00e4), top: B:66:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r1v2, types: [ads_mobile_sdk.vn0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [ads_mobile_sdk.vn0] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [ads_mobile_sdk.vn0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1, types: [yc2] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Boolean, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v14, types: [ads_mobile_sdk.vn0] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3, types: [ads_mobile_sdk.vn0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.vn0 r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.vn0.a(ads_mobile_sdk.vn0, ee0):java.lang.Object");
    }

    public static final void f(q81 q81Var, Object obj) {
        q81Var.getClass();
        q81Var.invoke(obj);
    }

    public static final void h(q81 q81Var, Object obj) {
        q81Var.getClass();
        q81Var.invoke(obj);
    }

    public abstract Object a(defpackage.ee0 ee0Var);

    public abstract Object a(m81 m81Var, defpackage.ee0 ee0Var);

    public abstract void a(int i);

    public final RelativeLayout b(n80 n80Var) throws Throwable {
        o();
        if (i()) {
            j().setLayerType(1, null);
        } else {
            Window window = n80Var.getWindow();
            if (window != null) {
                window.setFlags(16777216, 16777216);
            }
        }
        RelativeLayout relativeLayout = new RelativeLayout(n80Var);
        relativeLayout.setId(View.generateViewId());
        relativeLayout.setBackgroundColor(this.v ? 0 : -16777216);
        this.p = relativeLayout;
        if (this.w) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(j(), false);
            cm0 cm0Var = this.e;
            cm0Var.getClass();
            Boolean bool = Boolean.FALSE;
            fl flVar = vl.b;
            if (((Boolean) cm0Var.a("gads:custom_webview_disable_text_classifier:enabled", bool, flVar)).booleanValue() && Build.VERSION.SDK_INT >= 27) {
                j().setTextClassifier(TextClassifier.NO_OP);
            }
            cm0 cm0Var2 = this.e;
            cm0Var2.getClass();
            if (((Boolean) cm0Var2.a("gads:custom_webview_disable_downloads:enabled", bool, flVar)).booleanValue()) {
                j().setDownloadListener(new ex4());
            }
            if (Build.VERSION.SDK_INT >= 28) {
                n80Var.setShowWhenLocked(true);
            } else {
                n80Var.getWindow().addFlags(524288);
            }
            this.x = a(relativeLayout);
        } else {
            relativeLayout.addView(g(), -1, -1);
            cm0 cm0Var3 = this.e;
            cm0Var3.getClass();
            int iIntValue = ((Number) cm0Var3.a("gad:interstitial:close_button_padding_dip", 20, vl.f)).intValue();
            cm0 cm0Var4 = this.e;
            cm0Var4.getClass();
            boolean zBooleanValue = ((Boolean) cm0Var4.a("gads:force_top_right_close_button:enabled", Boolean.TRUE, vl.b)).booleanValue();
            sr srVar = new sr(zBooleanValue ? iIntValue : 0, zBooleanValue ? 0 : iIntValue, iIntValue);
            cm0 cm0Var5 = this.e;
            cm0Var5.getClass();
            rr rrVar = new rr(n80Var, (String) cm0Var5.a("gads:close_button_asset_name", "white", vl.o), srVar);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(10);
            if (zBooleanValue) {
                layoutParams.addRule(11);
            } else {
                layoutParams.addRule(9);
            }
            this.r = rrVar;
            rrVar.a = new xm0(this);
            if ((!this.s || h()) && !f()) {
                rr rrVar2 = this.r;
                if (rrVar2 != null) {
                    rrVar2.setVisibility(0);
                }
                this.s = false;
            } else {
                rr rrVar3 = this.r;
                if (rrVar3 != null) {
                    rrVar3.setVisibility(8);
                }
                this.s = true;
            }
            RelativeLayout relativeLayout2 = this.p;
            if (relativeLayout2 != null) {
                relativeLayout2.addView(rrVar, layoutParams);
            }
            a(rrVar);
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(10);
        layoutParams2.addRule(9);
        n80Var.setContentView(relativeLayout, layoutParams2);
        mk5.d0(defpackage.zv0.a, new ym0(this, null));
        return relativeLayout;
    }

    public abstract Object c(defpackage.ee0 ee0Var);

    @Override // defpackage.nz4
    public final void c() {
        this.j.ifPresent(new fx4(sn0.a, 0));
    }

    @Override // defpackage.nz4
    public final void d() {
        this.j.ifPresent(new fx4(on0.a, 2));
    }

    @Override // defpackage.nz4
    public final void e() {
        this.m.setValue(this, C[0], Boolean.TRUE);
    }

    public final View g() {
        View view = this.q;
        if (view != null) {
            return view;
        }
        defpackage.um1.w("contentView");
        throw null;
    }

    @Override // defpackage.ei2
    public final void handleOnBackPressed() {
        defpackage.ii2 ii2VarJ;
        if (j().canGoBack()) {
            j().goBack();
            return;
        }
        if (!((ni) this.i).a.get() && !j().j.get()) {
            defpackage.kf0 kf0Var = this.b;
            gn0 gn0Var = new gn0(this, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(gn0Var, null), 2);
            return;
        }
        this.t = yr.BACK_BUTTON;
        setEnabled(false);
        n80 n80Var = this.l;
        if (n80Var == null || (ii2VarJ = n80Var.j()) == null) {
            return;
        }
        ii2VarJ.c();
    }

    public boolean i() {
        return false;
    }

    public abstract bs0 j();

    public abstract int k();

    public final void l() {
        defpackage.kf0 kf0Var = this.d;
        jn0 jn0Var = new jn0(this, null);
        kf0Var.getClass();
        this.k = mk5.T(kf0Var, defpackage.zv0.a, new q33(jn0Var, null), 2);
    }

    public final void m() {
        this.u = true;
    }

    public final void n() {
        n80 n80Var = this.l;
        if (n80Var == null || !n80Var.isFinishing() || this.o.get()) {
            return;
        }
        defpackage.kf0 kf0Var = this.b;
        tn0 tn0Var = new tn0(this, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(tn0Var, null), 2);
    }

    public final void o() {
        try {
            n80 n80Var = this.l;
            if (n80Var == null) {
                return;
            }
            n80Var.setRequestedOrientation(k());
        } catch (IllegalStateException e) {
            sp3 sp3Var = fp0.a;
            fp0.c("Unable to update orientation: " + e, null);
        }
    }

    @Override // defpackage.nz4
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
    }

    @Override // defpackage.nz4
    public final void onDestroy() {
        n();
        this.j.ifPresent(new fx4(mn0.a, 7));
    }

    @Override // defpackage.nz4
    public final void onPause() {
        n();
        this.j.ifPresent(new fx4(nn0.a, 5));
    }

    @Override // defpackage.nz4
    public final void onResume() {
        n80 n80Var;
        Window window;
        n80 n80Var2 = this.l;
        if (n80Var2 != null && !n80Var2.isInMultiWindowMode() && (n80Var = this.l) != null && (window = n80Var.getWindow()) != null) {
            defpackage.gj2 gj2Var = new defpackage.gj2(window.getDecorView());
            int i = Build.VERSION.SDK_INT;
            mk5 ze4Var = i >= 35 ? new ze4(window, gj2Var) : i >= 30 ? new ye4(window, gj2Var) : i >= 26 ? new we4(window, gj2Var) : new ve4(window, gj2Var);
            if (this.u) {
                ze4Var.h0();
            }
            ze4Var.L(this.u ? 519 : 1);
        }
        if (!j().j.get()) {
            j().onResume();
        }
        this.j.ifPresent(new fx4(pn0.a, 1));
    }

    public boolean f() {
        return false;
    }

    public boolean h() {
        return false;
    }

    public static final void g(q81 q81Var, Object obj) {
        q81Var.getClass();
        q81Var.invoke(obj);
    }

    public static final void e(q81 q81Var, Object obj) {
        q81Var.getClass();
        q81Var.invoke(obj);
    }

    public static final void c(q81 q81Var, Object obj) {
        q81Var.getClass();
        q81Var.invoke(obj);
    }

    public static final void d(q81 q81Var, Object obj) {
        q81Var.getClass();
        q81Var.invoke(obj);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ vn0(Context context, defpackage.kf0 kf0Var, ye0 ye0Var, defpackage.kf0 kf0Var2, cm0 cm0Var, tu4 tu4Var, String str, dr0 dr0Var, gr4 gr4Var) {
        Optional optionalEmpty = Optional.empty();
        optionalEmpty.getClass();
        this(context, kf0Var, ye0Var, kf0Var2, cm0Var, tu4Var, str, dr0Var, gr4Var, optionalEmpty);
    }

    public static final void a(String str, String str2, String str3, String str4, long j) {
    }

    public Toolbar a(RelativeLayout relativeLayout) {
        relativeLayout.getClass();
        return a(relativeLayout, "");
    }

    public final Toolbar a(RelativeLayout relativeLayout, String str) {
        relativeLayout.getClass();
        Toolbar toolbar = new Toolbar(this.l);
        toolbar.setId(View.generateViewId());
        g().setId(View.generateViewId());
        toolbar.setBackgroundColor(-12303292);
        toolbar.setTitleMarginStart(0);
        toolbar.setSubtitle(str);
        toolbar.setVisibility(0);
        toolbar.setContentDescription("gma_custom_webview_toolbar");
        try {
            toolbar.setNavigationIcon(this.a.getResources().getDrawable(R.drawable.admob_close_button_white_cross, null));
        } catch (Resources.NotFoundException e) {
            fp0.a("Error obtaining close icon.", e, null, 4);
        } catch (NullPointerException e2) {
            fp0.a("Error obtaining close icon.", e2, null, 4);
        }
        toolbar.setNavigationOnClickListener(new ea4(19, this));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(10);
        relativeLayout.addView(toolbar, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(3, toolbar.getId());
        layoutParams2.addRule(12);
        relativeLayout.addView(g(), layoutParams2);
        return toolbar;
    }

    public static final void a(vn0 vn0Var, View view) {
        vn0Var.getClass();
        yr yrVar = yr.CLOSE_BUTTON;
        yrVar.getClass();
        vn0Var.t = yrVar;
        n80 n80Var = vn0Var.l;
        if (n80Var != null) {
            n80Var.finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf A[PHI: r12 r13
      0x00bf: PHI (r12v4 ads_mobile_sdk.bs0) = (r12v3 ads_mobile_sdk.bs0), (r12v10 ads_mobile_sdk.bs0) binds: [B:39:0x00bc, B:18:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r13v4 ads_mobile_sdk.vn0) = (r13v3 ads_mobile_sdk.vn0), (r13v10 ads_mobile_sdk.vn0) binds: [B:39:0x00bc, B:18:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.bs0 r13, defpackage.ee0 r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.vn0.a(ads_mobile_sdk.bs0, ee0):java.lang.Object");
    }

    public final boolean a(Context context) {
        context.getClass();
        try {
            j().m = this;
            context.startActivity(this.h.a(context, this));
            l();
            return true;
        } catch (ActivityNotFoundException e) {
            r33.a(this.d, new hn0(this, null));
            r33.a("Exception starting Activity", e, 4);
            ((w23) this.f).a("AdActivityLauncher.show", e);
            return false;
        } catch (SecurityException e2) {
            r33.a(this.d, new in0(this, null));
            r33.a("Exception starting Activity", e2, 4);
            ((w23) this.f).a("AdActivityLauncher.show", e2);
            return false;
        }
    }

    public void a(rr rrVar) {
        rrVar.getClass();
    }

    @Override // defpackage.nz4
    public final void a(n80 n80Var) throws Throwable {
        n80Var.getClass();
        this.l = n80Var;
        if (this.o.get()) {
            n80Var.finish();
            return;
        }
        if (!this.n.getAndSet(true)) {
            defpackage.ep1 ep1Var = this.k;
            if (ep1Var != null) {
                ep1Var.c(null);
            }
            n80Var.j().a(n80Var, this);
            RelativeLayout relativeLayoutB = b(n80Var);
            defpackage.kf0 kf0Var = this.d;
            kn0 kn0Var = new kn0(this, relativeLayoutB, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(kn0Var, null), 2);
        }
        this.j.ifPresent(new fx4(ln0.a, 4));
    }

    public static final void a(q81 q81Var, Object obj) {
        q81Var.getClass();
        q81Var.invoke(obj);
    }

    public void a() {
        if (!j().j.get()) {
            j().onPause();
        }
        n();
        this.j.ifPresent(new fx4(rn0.a, 6));
    }

    public final void a(View view) {
        view.getClass();
        this.q = view;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        if (r6.a(r0) == r5) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007b A[Catch: all -> 0x002f, TryCatch #1 {all -> 0x002f, blocks: (B:13:0x002b, B:35:0x0077, B:37:0x007b, B:38:0x007e, B:40:0x0082), top: B:47:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(boolean r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.un0
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.un0 r0 = (ads_mobile_sdk.un0) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.un0 r0 = new ads_mobile_sdk.un0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.d
            int r1 = r0.f
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L43
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            yc2 r6 = r0.b
            ads_mobile_sdk.vn0 r7 = r0.a
            defpackage.wx4.L(r8)     // Catch: java.lang.Throwable -> L2f
            goto L77
        L2f:
            r7 = move-exception
            goto L88
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r4
        L37:
            boolean r7 = r0.c
            yc2 r6 = r0.b
            ads_mobile_sdk.vn0 r1 = r0.a
            defpackage.wx4.L(r8)
            r8 = r6
            r6 = r1
            goto L57
        L43:
            defpackage.wx4.L(r8)
            yc2 r8 = r6.y
            r0.a = r6
            r0.b = r8
            r0.c = r7
            r0.f = r3
            java.lang.Object r1 = r8.b(r0)
            if (r1 != r5) goto L57
            goto L71
        L57:
            boolean r1 = r6.B     // Catch: java.lang.Throwable -> L72
            if (r1 != 0) goto L81
            r6.z = r7     // Catch: java.lang.Throwable -> L72
            if (r7 != 0) goto L81
            r6.B = r3     // Catch: java.lang.Throwable -> L72
            ep1 r7 = r6.A     // Catch: java.lang.Throwable -> L72
            if (r7 == 0) goto L75
            r0.a = r6     // Catch: java.lang.Throwable -> L72
            r0.b = r8     // Catch: java.lang.Throwable -> L72
            r0.f = r2     // Catch: java.lang.Throwable -> L72
            java.lang.Object r7 = r6.a(r0)     // Catch: java.lang.Throwable -> L72
            if (r7 != r5) goto L75
        L71:
            return r5
        L72:
            r7 = move-exception
            r6 = r8
            goto L88
        L75:
            r7 = r6
            r6 = r8
        L77:
            ep1 r8 = r7.A     // Catch: java.lang.Throwable -> L2f
            if (r8 == 0) goto L7e
            r8.c(r4)     // Catch: java.lang.Throwable -> L2f
        L7e:
            r7.A = r4     // Catch: java.lang.Throwable -> L2f
            goto L82
        L81:
            r6 = r8
        L82:
            y44 r7 = defpackage.y44.a     // Catch: java.lang.Throwable -> L2f
            r6.c(r4)
            return r7
        L88:
            r6.c(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.vn0.a(boolean, ee0):java.lang.Object");
    }

    public Object a(View view, defpackage.ee0 ee0Var) {
        return y44.a;
    }

    public Object b(defpackage.ee0 ee0Var) {
        return a(this, ee0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006e, code lost:
    
        if (r4 == r5) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(ads_mobile_sdk.bs0 r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.en0
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.en0 r0 = (ads_mobile_sdk.en0) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.en0 r0 = new ads_mobile_sdk.en0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.b
            int r1 = r0.d
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L37
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.wx4.L(r8)
            goto L71
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r4
        L31:
            ads_mobile_sdk.bs0 r7 = r0.a
            defpackage.wx4.L(r8)
            goto L5b
        L37:
            defpackage.wx4.L(r8)
            fq1 r8 = new fq1
            r8.<init>()
            java.lang.String r6 = r6.g
            java.lang.String r1 = "version"
            r8.w(r1, r6)
            ads_mobile_sdk.fn0 r6 = new ads_mobile_sdk.fn0
            r6.<init>(r7, r8, r4)
            defpackage.mk5.e0(r6)
            r0.a = r7
            r0.d = r3
            java.lang.String r6 = "aes2"
            java.lang.Object r6 = r7.c(r6, r0)
            if (r6 != r5) goto L5b
            goto L70
        L5b:
            r0.a = r4
            r0.d = r2
            ads_mobile_sdk.n40 r6 = r7.d
            if (r6 == 0) goto L6e
            java.lang.String r7 = "native:view_show"
            java.lang.Object r4 = r6.a(r7, r0)
            if (r4 != r5) goto L6c
            goto L6e
        L6c:
            ads_mobile_sdk.u13 r4 = (ads_mobile_sdk.u13) r4
        L6e:
            if (r4 != r5) goto L71
        L70:
            return r5
        L71:
            y44 r6 = defpackage.y44.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.vn0.b(ads_mobile_sdk.bs0, ee0):java.lang.Object");
    }

    public static final void b(q81 q81Var, Object obj) {
        q81Var.getClass();
        q81Var.invoke(obj);
    }

    @Override // defpackage.nz4
    public final void b() {
        if (!j().j.get()) {
            j().onResume();
        }
        this.j.ifPresent(new fx4(qn0.a, 3));
    }
}
