package ads_mobile_sdk;

import android.util.Base64;
import defpackage.as4;
import defpackage.cn4;
import defpackage.co4;
import defpackage.ct4;
import defpackage.cv4;
import defpackage.cx4;
import defpackage.ei4;
import defpackage.k85;
import defpackage.vp4;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cm0 extends vl {
    public static final defpackage.fq1 A;
    public static final defpackage.fq1 B;
    public static final defpackage.fq1 C;
    public static final defpackage.fq1 D;
    public static final defpackage.fq1 E;
    public static final defpackage.fq1 F;
    public static final defpackage.fq1 G;
    public static final long y;
    public static final long z;
    public final co4 r;
    public final cn4 s;
    public final cv4 t;
    public final vp4 u;
    public boolean v;
    public double w;
    public int x;

    static {
        int i = defpackage.es0.d;
        defpackage.gs0 gs0Var = defpackage.gs0.SECONDS;
        y = as4.G(20, gs0Var);
        z = as4.G(2, gs0Var);
        defpackage.fq1 fq1Var = new defpackage.fq1();
        oq0 oq0Var = oq0.AD_ID_INFO;
        fq1Var.u(500, String.valueOf(oq0Var.getNumber()));
        oq0 oq0Var2 = oq0.AD_REQUEST;
        su2 su2Var = su2.b;
        k85.c(fq1Var, oq0Var2, su2Var);
        oq0 oq0Var3 = oq0.AD_SPAM;
        su2 su2Var2 = su2.e;
        k85.c(fq1Var, oq0Var3, su2Var2);
        k85.c(fq1Var, oq0.AD_SIZE, su2Var);
        k85.c(fq1Var, oq0.AD_TYPE, su2Var);
        k85.c(fq1Var, oq0.APP_OPEN, su2Var);
        k85.c(fq1Var, oq0.APP_PERMISSIONS, su2Var);
        k85.c(fq1Var, oq0.APP_SET_ID, su2Var);
        oq0 oq0Var4 = oq0.AUDIO;
        su2 su2Var3 = su2.d;
        k85.c(fq1Var, oq0Var4, su2Var3);
        oq0 oq0Var5 = oq0.BATTERY;
        k85.c(fq1Var, oq0Var5, su2Var);
        oq0 oq0Var6 = oq0.CLD;
        su2 su2Var4 = su2.c;
        k85.c(fq1Var, oq0Var6, su2Var4);
        k85.c(fq1Var, oq0.DEBUG_SIGNAL, su2Var);
        k85.c(fq1Var, oq0.EXPERIMENT_IDS, su2Var);
        k85.c(fq1Var, oq0.IN_MEMORY_SDK_CORE_DATA, su2Var);
        k85.c(fq1Var, oq0.MEMORY, su2Var);
        k85.c(fq1Var, oq0.OMID, su2Var);
        k85.c(fq1Var, oq0.PACKAGE_INFO, su2Var);
        k85.c(fq1Var, oq0.PER_APP_ID_V1, su2Var);
        k85.c(fq1Var, oq0.PER_APP_ID_V2, su2Var);
        k85.c(fq1Var, oq0.STATIC_DEVICE, su2Var);
        k85.c(fq1Var, oq0.TELEPHONY, su2Var);
        k85.c(fq1Var, oq0.CONSENT_STRINGS, su2Var);
        k85.c(fq1Var, oq0.AD_ID_PERMISSION, su2Var);
        k85.c(fq1Var, oq0.QUALITY, su2Var);
        k85.c(fq1Var, oq0.REQUEST_ID, su2Var);
        k85.c(fq1Var, oq0.SDK_ENV, su2Var);
        k85.c(fq1Var, oq0.ADAPTER_VERSIONS, su2Var);
        k85.c(fq1Var, oq0.RTB_SIGNAL, su2Var2);
        k85.c(fq1Var, oq0.SESSION_ID, su2Var);
        oq0 oq0Var7 = oq0.TRUSTLESS_TOKEN;
        k85.c(fq1Var, oq0Var7, su2Var);
        oq0 oq0Var8 = oq0.AD_SERVICES_EXTENSION_VERSION;
        k85.c(fq1Var, oq0Var8, su2Var);
        k85.c(fq1Var, oq0.FIREBASE_ANALYTICS, su2Var4);
        k85.c(fq1Var, oq0.INSPECTOR_SIGNAL, su2Var4);
        k85.c(fq1Var, oq0.AMAZON_FIRE_AD_ID, su2Var);
        k85.c(fq1Var, oq0.DISPLAY_COUNT, su2Var);
        k85.c(fq1Var, oq0.CSRB_ECO_DATA, su2Var);
        k85.c(fq1Var, oq0.PARENT_AD_CONFIG, su2Var);
        k85.c(fq1Var, oq0.TOPICS, su2Var4);
        k85.c(fq1Var, oq0.NATIVE_AD, su2Var4);
        k85.c(fq1Var, oq0.ICON_AD, su2Var);
        oq0 oq0Var9 = oq0.UNDEFINED;
        k85.c(fq1Var, oq0Var9, su2Var4);
        k85.c(fq1Var, oq0.AD_RESPONSE_ENCRYPTION_KEY, su2Var3);
        k85.c(fq1Var, oq0.SCAR_SIGNAL_TYPE, su2Var);
        A = fq1Var;
        defpackage.fq1 fq1Var2 = new defpackage.fq1();
        String strValueOf = String.valueOf(oq0Var.getNumber());
        Boolean bool = Boolean.TRUE;
        fq1Var2.v(strValueOf, bool);
        String strValueOf2 = String.valueOf(oq0Var8.getNumber());
        Boolean bool2 = Boolean.FALSE;
        fq1Var2.v(strValueOf2, bool2);
        fq1Var2.v(String.valueOf(oq0Var4.getNumber()), bool2);
        fq1Var2.v(String.valueOf(oq0Var5.getNumber()), bool2);
        fq1Var2.v(String.valueOf(oq0Var7.getNumber()), bool2);
        fq1Var2.v(String.valueOf(oq0Var9.getNumber()), bool2);
        B = fq1Var2;
        defpackage.fq1 fq1Var3 = new defpackage.fq1();
        fq1Var3.v(String.valueOf(oq0Var.getNumber()), bool);
        fq1Var3.v(String.valueOf(oq0Var8.getNumber()), bool2);
        fq1Var3.v(String.valueOf(oq0Var4.getNumber()), bool2);
        fq1Var3.v(String.valueOf(oq0Var5.getNumber()), bool2);
        fq1Var3.v(String.valueOf(oq0Var7.getNumber()), bool2);
        fq1Var3.v(String.valueOf(oq0Var9.getNumber()), bool2);
        C = fq1Var3;
        defpackage.fq1 fq1Var4 = new defpackage.fq1();
        fq1Var4.u(0, String.valueOf(oq0Var.getNumber()));
        fq1Var4.u(0, String.valueOf(oq0Var8.getNumber()));
        fq1Var4.u(0, String.valueOf(oq0Var4.getNumber()));
        fq1Var4.u(0, String.valueOf(oq0Var5.getNumber()));
        long jG = as4.G(30, gs0Var);
        fq1Var4.u(Long.valueOf(defpackage.es0.e(jG)), String.valueOf(oq0Var7.getNumber()));
        fq1Var4.u(0, String.valueOf(oq0Var9.getNumber()));
        D = fq1Var4;
        defpackage.fq1 fq1Var5 = new defpackage.fq1();
        defpackage.gs0 gs0Var2 = defpackage.gs0.MINUTES;
        long jG2 = as4.G(10, gs0Var2);
        fq1Var5.u(Long.valueOf(defpackage.es0.e(jG2)), String.valueOf(oq0Var.getNumber()));
        long jG3 = as4.G(365, defpackage.gs0.DAYS);
        fq1Var5.u(Long.valueOf(defpackage.es0.e(jG3)), String.valueOf(oq0Var8.getNumber()));
        long jG4 = as4.G(30, gs0Var);
        fq1Var5.u(Long.valueOf(defpackage.es0.e(jG4)), String.valueOf(oq0Var4.getNumber()));
        long jG5 = as4.G(5, gs0Var2);
        fq1Var5.u(Long.valueOf(defpackage.es0.e(jG5)), String.valueOf(oq0Var5.getNumber()));
        long jG6 = as4.G(300, gs0Var);
        fq1Var5.u(Long.valueOf(defpackage.es0.e(jG6)), String.valueOf(oq0Var7.getNumber()));
        fq1Var5.u(0, String.valueOf(oq0Var9.getNumber()));
        E = fq1Var5;
        defpackage.fq1 fq1Var6 = new defpackage.fq1();
        fq1Var6.v(String.valueOf(oq0Var.getNumber()), bool);
        fq1Var6.v(String.valueOf(oq0Var8.getNumber()), bool2);
        fq1Var6.v(String.valueOf(oq0Var4.getNumber()), bool2);
        fq1Var6.v(String.valueOf(oq0Var5.getNumber()), bool2);
        fq1Var6.v(String.valueOf(oq0Var7.getNumber()), bool);
        fq1Var6.v(String.valueOf(oq0Var9.getNumber()), bool2);
        F = fq1Var6;
        defpackage.fq1 fq1Var7 = new defpackage.fq1();
        fq1Var7.v(String.valueOf(oq0Var.getNumber()), bool2);
        fq1Var7.v(String.valueOf(oq0Var8.getNumber()), bool2);
        fq1Var7.v(String.valueOf(oq0Var4.getNumber()), bool2);
        fq1Var7.v(String.valueOf(oq0Var5.getNumber()), bool2);
        fq1Var7.v(String.valueOf(oq0Var7.getNumber()), bool2);
        fq1Var7.v(String.valueOf(oq0Var9.getNumber()), bool2);
        G = fq1Var7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm0(co4 co4Var, cn4 cn4Var, cv4 cv4Var, vp4 vp4Var, cx4 cx4Var) {
        super(cx4Var);
        co4Var.getClass();
        cn4Var.getClass();
        cv4Var.getClass();
        vp4Var.getClass();
        cx4Var.getClass();
        this.r = co4Var;
        this.s = cn4Var;
        this.t = cv4Var;
        this.u = vp4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.cm0 r5, defpackage.ye0 r6, defpackage.kf0 r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof ads_mobile_sdk.zl0
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.zl0 r0 = (ads_mobile_sdk.zl0) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.zl0 r0 = new ads_mobile_sdk.zl0
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.b
            int r1 = r0.d
            r2 = 0
            y44 r3 = defpackage.y44.a
            r4 = 1
            if (r1 == 0) goto L30
            if (r1 != r4) goto L2a
            ads_mobile_sdk.cm0 r5 = r0.a
            defpackage.wx4.L(r8)
            goto L50
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r2
        L30:
            defpackage.wx4.L(r8)
            cx4 r8 = r5.a
            r0.a = r5
            r0.d = r4
            ads_mobile_sdk.el r8 = (ads_mobile_sdk.el) r8
            r8.getClass()
            ads_mobile_sdk.rk r1 = new ads_mobile_sdk.rk
            r1.<init>(r8, r7, r2)
            java.lang.Object r6 = defpackage.mk5.p0(r6, r1, r0)
            lf0 r7 = defpackage.lf0.a
            if (r6 != r7) goto L4c
            goto L4d
        L4c:
            r6 = r3
        L4d:
            if (r6 != r7) goto L50
            return r7
        L50:
            cx4 r6 = r5.a
            ads_mobile_sdk.fl r7 = ads_mobile_sdk.vl.b
            ads_mobile_sdk.el r6 = (ads_mobile_sdk.el) r6
            java.lang.String r8 = "gads:csrb:enabled"
            java.lang.Object r6 = r6.a(r8, r7)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            if (r6 == 0) goto L64
            boolean r4 = r6.booleanValue()
        L64:
            r5.v = r4
            cx4 r6 = r5.a
            ads_mobile_sdk.am0 r7 = ads_mobile_sdk.am0.a
            ads_mobile_sdk.el r6 = (ads_mobile_sdk.el) r6
            java.lang.String r8 = "gads:csrb_abtest_enabled:ratio"
            java.lang.Object r6 = r6.a(r8, r7)
            java.lang.Double r6 = (java.lang.Double) r6
            if (r6 == 0) goto L7b
            double r6 = r6.doubleValue()
            goto L7d
        L7b:
            r6 = 0
        L7d:
            r5.w = r6
            cx4 r6 = r5.a
            ads_mobile_sdk.bm0 r7 = ads_mobile_sdk.bm0.a
            ads_mobile_sdk.el r6 = (ads_mobile_sdk.el) r6
            java.lang.String r8 = "gads:csrb_break_glass_mode"
            java.lang.Object r6 = r6.a(r8, r7)
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L94
            int r6 = r6.intValue()
            goto L95
        L94:
            r6 = 0
        L95:
            r5.x = r6
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.cm0.a(ads_mobile_sdk.cm0, ye0, kf0, ee0):java.lang.Object");
    }

    public final boolean A() {
        return ((Boolean) a("gads:post_click_lifecycle_monitoring:enabled", Boolean.FALSE, vl.b)).booleanValue();
    }

    public final List C() {
        return (List) a("gad:scar_encryption:enabled_list", ei4.r("2"), vl.g);
    }

    public final String D() {
        return (String) a("gads:firebase_analytics_class_name", "com.google.android.gms.measurement.api.AppMeasurementSdk", vl.o);
    }

    public final String E() {
        return (String) a("gads_firebase_analytics_url_macro", "%5Bgw_fbsaeid%5D", vl.o);
    }

    public final boolean F() {
        return this.v;
    }

    public final cn4 G() {
        return this.s;
    }

    public final List H() {
        return (List) a("gad:scar_gks:enabled_list", ei4.s("2", "8"), vl.g);
    }

    public final long K() {
        int i = defpackage.es0.d;
        return ((defpackage.es0) a("gads:immersive_video_media_data_timeout_ms", new defpackage.es0(as4.G(5, defpackage.gs0.SECONDS)), vl.j)).a;
    }

    public final boolean L() {
        return ((Boolean) a("gads:include_ping_attempts:enabled", Boolean.TRUE, vl.b)).booleanValue();
    }

    public final boolean M() {
        return ((Boolean) a("gads:inspector:enabled", Boolean.TRUE, vl.b)).booleanValue();
    }

    public final List N() {
        ct4 ct4Var = rh2.b;
        return (List) a("gads:lock_screen_viewable_formats", ei4.r("native"), vl.g);
    }

    public final List O() {
        return (List) a("gads:logged_adapter_version_classes", ei4.s("com.google.ads.mediation.inmobi.InMobiMediationAdapter", "com.google.ads.mediation.imobile.IMobileMediationAdapter", "com.google.ads.mediation.nend.NendMediationAdapter", "com.google.ads.mediation.adcolony.AdColonyMediationAdapter", "com.google.ads.mediation.facebook.FacebookMediationAdapter", "com.google.ads.mediation.mopub.MoPubMediationAdapter", "com.google.ads.mediation.applovin.AppLovinMediationAdapter", "com.google.ads.mediation.tapjoy.TapjoyMediationAdapter", "com.google.ads.mediation.vungle.VungleMediationAdapter", "com.google.ads.mediation.unity.UnityMediationAdapter", "com.google.ads.mediation.chartboost.ChartboostMediationAdapter", "com.google.ads.mediation.mytarget.MyTargetMediationAdapter", "com.google.ads.mediation.maio.MaioMediationAdapter", "com.google.ads.mediation.ironsource.IronSourceMediationAdapter", "com.google.ads.mediation.fyber.FyberMediationAdapter", "com.google.ads.mediation.verizon.VerizonMediationAdapter"), vl.n);
    }

    public final String P() {
        return (String) a("gad:mraid:version", "3.0", vl.o);
    }

    public final boolean Q() {
        return ((Boolean) a("gads:nas_collect_alpha:enabled", Boolean.TRUE, vl.b)).booleanValue();
    }

    public final boolean R() {
        return ((Boolean) a("gads:nas_collect_layout_params:enabled", Boolean.FALSE, vl.b)).booleanValue();
    }

    public final List S() {
        return (List) a("gads:omid_instant_app_incompatible_versions", ei4.s("1.5.2", "1.4.14"), vl.g);
    }

    public final boolean T() {
        return ((Boolean) a("gads:omid_javascript_session_service:enabled", Boolean.FALSE, vl.b)).booleanValue();
    }

    public final String U() {
        return (String) a("gads:omid_partner_name_prefix", "Google/", vl.o);
    }

    public final boolean V() {
        return ((Boolean) a("gads:inspector:out_of_context_testing_request_params_enabled", Boolean.TRUE, vl.b)).booleanValue();
    }

    public final String W() {
        return (String) a("gads:pact_active_exp_id:enabled", "[]", vl.o);
    }

    public final u22 X() {
        return (u22) ((el) this.a).j.get();
    }

    public final g52 Y() {
        return (g52) ((el) this.a).k.get();
    }

    public final String b0() {
        return (String) a("gads:remote_capture_service_url", "https://pagead2.googlesyndication.com/pagead/ping?e=2&f=1", vl.o);
    }

    public final boolean c0() {
        return ((Boolean) a("gads:request_throttler:enabled", Boolean.TRUE, vl.b)).booleanValue();
    }

    public final long d0() {
        int i = defpackage.es0.d;
        return ((defpackage.es0) a("gads:request_throttler_retry_delay_ms", new defpackage.es0(as4.G(500, defpackage.gs0.MILLISECONDS)), vl.j)).a;
    }

    public final long e0() {
        int i = defpackage.es0.d;
        return ((defpackage.es0) a("(gads:rtb_v1_1:signal_timeout_ms", new defpackage.es0(as4.G(900, defpackage.gs0.MILLISECONDS)), vl.j)).a;
    }

    public final double f0() {
        return ((Number) a("gads:rtb_timeout_multiplier", Double.valueOf(0.95d), vl.c)).doubleValue();
    }

    public final boolean g0() {
        return ((Boolean) a("gad:scar_encryption_allowlist:enabled", Boolean.FALSE, vl.b)).booleanValue();
    }

    public final boolean h0() {
        return ((Boolean) a("gads:paw_cache:enabled", Boolean.TRUE, vl.b)).booleanValue();
    }

    public final boolean i() {
        return ((Boolean) a("gads:ad_request_preconnect_during_signals_enabled", Boolean.FALSE, vl.b)).booleanValue();
    }

    public final long i0() {
        int i = defpackage.es0.d;
        return ((defpackage.es0) a("gads:paw_cache:ttl_ms", new defpackage.es0(as4.G(60, defpackage.gs0.SECONDS)), vl.j)).a;
    }

    public final long j() {
        int i = defpackage.es0.d;
        return ((defpackage.es0) a("gads:adapter_initialization:timeout", new defpackage.es0(as4.G(30, defpackage.gs0.SECONDS)), vl.l)).a;
    }

    public final List j0() {
        return (List) a("gad:scar_rtb_signal:enabled_list", ei4.r("8"), vl.g);
    }

    public final int k() {
        return ((Number) a("gads:app_event_queue_size", 20, vl.f)).intValue();
    }

    public final long k0() {
        int i = defpackage.es0.d;
        return ((defpackage.es0) a("gad:signal_collection_timeout_ms", new defpackage.es0(as4.G(60, defpackage.gs0.SECONDS)), vl.j)).a;
    }

    public final String l() {
        return (String) a("gads:gads:blob_encryption_public_key", "MIGdMA0GCSqGSIb3DQEBAQUAA4GLADCBhwKBgQDILejyvRuVmPUcwUTpEVaE8A_-D7bZPnTOMs91 WZ0iSLQrK0lcICNKeWom1jWNBxjw89oyra30BlZCDEu7nfGacaTmzX74wD_RJV3xh81_9l2PWr46 0J9DJcXSi4yGzJyyUYp7Q1YXam8J6DYWV6PoemmP71T2fbm9i1VQy1NFgQIBAw", vl.o);
    }

    public final int l0() {
        return ((Number) a("gads:maximum_query_json_cache_size", 200, vl.f)).intValue();
    }

    public final String m() {
        String strEncodeToString = Base64.encodeToString(new byte[]{0, 19, -48, -88, -79}, 0);
        strEncodeToString.getClass();
        return (String) a("gads:blob_encryption_public_key_first_hashed_bytes", strEncodeToString, vl.o);
    }

    public final long m0() {
        int i = defpackage.es0.d;
        return ((defpackage.es0) a("gads:timeout_query_json_cache:millis", new defpackage.es0(as4.G(1, defpackage.gs0.HOURS)), vl.j)).a;
    }

    public final String n() {
        return (String) a("gads:blob_url_key", "blob", vl.o);
    }

    public final long n0() {
        int i = defpackage.es0.d;
        return ((defpackage.es0) a("gads:integration_signal_timeout:ms", new defpackage.es0(0L), vl.j)).a;
    }

    public final boolean o() {
        return ((Boolean) a("gads:clear_webview_cache:enabled", Boolean.FALSE, vl.b)).booleanValue();
    }

    public final String o0() {
        return (String) a("pps_rg", "\\d+=([a-zA-Z0-9]+)(\\|[a-zA-Z0-9]+)*$", vl.o);
    }

    public final String p() {
        return (String) a("gads:client_default_content_url_domain_suffix", "adsenseformobileapps.com", vl.o);
    }

    public final String p0() {
        return (String) a("gads:webview_cookie_url", "https://googleads.g.doubleclick.net", vl.o);
    }

    public final Map q() {
        return (Map) ((el) this.a).l.get();
    }

    public final String r() {
        return (String) a("gads:sdk_csi_server", "https://csi.gstatic.com/csi", vl.o);
    }

    public final List s() {
        return (List) a("gads:pact_navigation_event_to_request_channel", ei4.r("1"), vl.g);
    }

    public final long t() {
        int i = defpackage.es0.d;
        return ((defpackage.es0) a("gads:banner_refresh_time:seconds", new defpackage.es0(as4.G(60, defpackage.gs0.SECONDS)), vl.j)).a;
    }

    public final long u() {
        int i = defpackage.es0.d;
        return ((defpackage.es0) a("gads:banner_refresh_load_ad_delay:seconds", new defpackage.es0(as4.G(30, defpackage.gs0.SECONDS)), vl.j)).a;
    }

    public final boolean v() {
        return ((Boolean) a("gads:webview_sound_effects:disabled", Boolean.TRUE, vl.b)).booleanValue();
    }

    public final boolean w() {
        return ((Boolean) a("gads:disable_webview_request_network_tracing", Boolean.FALSE, vl.b)).booleanValue();
    }

    public final boolean x() {
        return ((Boolean) a("gads:cct_v2_optimization:enabled", Boolean.FALSE, vl.b)).booleanValue();
    }

    public final boolean y() {
        return ((Boolean) a("gads:cct_v2_connection:enabled", Boolean.FALSE, vl.b)).booleanValue();
    }

    public final boolean z() {
        return ((Boolean) a("gads:csrb_abtest_exception:enabled", Boolean.FALSE, vl.b)).booleanValue();
    }
}
