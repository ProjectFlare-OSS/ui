package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.d2;
import defpackage.dw0;
import defpackage.en4;
import defpackage.is3;
import defpackage.kw4;
import defpackage.mk5;
import defpackage.mr4;
import defpackage.sp3;
import defpackage.tu4;
import defpackage.xk4;
import defpackage.z03;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w23 implements tu4 {
    public final Context a;
    public final cm0 b;
    public final mr4 c;
    public final g33 d;
    public final eh0 e;
    public final String f;
    public final String g;
    public final String h;
    public final xk4 i;
    public final le0 j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public Map o;

    public w23(Context context, cm0 cm0Var, mr4 mr4Var, g33 g33Var, eh0 eh0Var, String str, String str2, String str3, xk4 xk4Var, le0 le0Var) {
        context.getClass();
        cm0Var.getClass();
        mr4Var.getClass();
        g33Var.getClass();
        eh0Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        xk4Var.getClass();
        le0Var.getClass();
        this.a = context;
        this.b = cm0Var;
        this.c = mr4Var;
        this.d = g33Var;
        this.e = eh0Var;
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.i = xk4Var;
        this.j = le0Var;
        this.o = dw0.a;
    }

    public final void a(defpackage.kf0 kf0Var) {
        String str;
        Double d;
        long j;
        PackageInfo packageInfo;
        Double dValueOf = Double.valueOf(0.01d);
        Double dValueOf2 = Double.valueOf(0.2d);
        Double dValueOf3 = Double.valueOf(0.1d);
        Double dValueOf4 = Double.valueOf(1.0d);
        kf0Var.getClass();
        this.j.a();
        q23.a = this;
        String packageName = this.a.getPackageName();
        PackageManager packageManager = this.a.getPackageManager();
        if (packageManager == null || (packageInfo = packageManager.getPackageInfo(this.a.getPackageName(), UserMetadata.MAX_ROLLOUT_ASSIGNMENTS)) == null || (str = packageInfo.versionName) == null) {
            str = "";
        }
        en4 en4VarO = qq0.o();
        en4VarO.getClass();
        lq0 lq0Var = lq0.OS_ANDROID;
        lq0Var.getClass();
        en4VarO.b();
        qq0 qq0Var = (qq0) en4VarO.b;
        qq0Var.getClass();
        qq0Var.os_ = lq0Var.getNumber();
        String str2 = Build.VERSION.RELEASE;
        str2.getClass();
        en4VarO.b();
        qq0 qq0Var2 = (qq0) en4VarO.b;
        qq0Var2.getClass();
        qq0Var2.osVersion_ = Build.VERSION.RELEASE;
        String str3 = Build.MODEL;
        str3.getClass();
        en4VarO.b();
        qq0 qq0Var3 = (qq0) en4VarO.b;
        qq0Var3.getClass();
        qq0Var3.deviceModel_ = Build.MODEL;
        int i = Build.VERSION.SDK_INT;
        en4VarO.b();
        ((qq0) en4VarO.b).targetVersion_ = i;
        String str4 = this.g;
        str4.getClass();
        en4VarO.b();
        qq0 qq0Var4 = (qq0) en4VarO.b;
        qq0Var4.getClass();
        qq0Var4.sdkVersion_ = str4;
        String str5 = this.h;
        str5.getClass();
        en4VarO.b();
        qq0 qq0Var5 = (qq0) en4VarO.b;
        qq0Var5.getClass();
        qq0Var5.canonicalSdkVersion_ = str5;
        packageName.getClass();
        en4VarO.b();
        qq0 qq0Var6 = (qq0) en4VarO.b;
        qq0Var6.getClass();
        qq0Var6.appName_ = packageName;
        en4VarO.b();
        qq0 qq0Var7 = (qq0) en4VarO.b;
        qq0Var7.getClass();
        qq0Var7.appVersionName_ = str;
        String str6 = this.f;
        str6.getClass();
        en4VarO.b();
        qq0 qq0Var8 = (qq0) en4VarO.b;
        qq0Var8.getClass();
        qq0Var8.appId_ = str6;
        String country = Locale.getDefault().getCountry();
        country.getClass();
        en4VarO.b();
        qq0 qq0Var9 = (qq0) en4VarO.b;
        qq0Var9.getClass();
        qq0Var9.country_ = country;
        Object obj = this.j.b.get();
        obj.getClass();
        en4VarO.b();
        qq0 qq0Var10 = (qq0) en4VarO.b;
        qq0Var10.getClass();
        qq0Var10.deviceAdvertisedMemTier_ = ((wd0) obj).getNumber();
        Object obj2 = this.j.c.get();
        obj2.getClass();
        en4VarO.b();
        qq0 qq0Var11 = (qq0) en4VarO.b;
        qq0Var11.getClass();
        qq0Var11.deviceAvailableProcessorTier_ = ((xd0) obj2).getNumber();
        boolean z = ((el) this.b.a).p;
        en4VarO.b();
        ((qq0) en4VarO.b).isFirstSessionAfterInstall_ = z;
        boolean z2 = ((el) this.b.a).n;
        en4VarO.b();
        ((qq0) en4VarO.b).hadCachedFlags_ = z2;
        boolean z3 = ((el) this.b.a).o;
        en4VarO.b();
        ((qq0) en4VarO.b).wereCachedFlagsReset_ = z3;
        cm0 cm0Var = this.b;
        cm0Var.getClass();
        hl hlVar = vl.c;
        if (((Number) cm0Var.a("gads:cui_monitoring_session_sample_rate", dValueOf3, hlVar)).doubleValue() > 0.0d) {
            cm0 cm0Var2 = this.b;
            cm0Var2.getClass();
            double dDoubleValue = ((Number) cm0Var2.a("gads:cui_monitoring_session_sample_rate", dValueOf3, hlVar)).doubleValue();
            d = dValueOf;
            j = (long) (1.0d / dDoubleValue);
        } else {
            d = dValueOf;
            j = 0;
        }
        en4VarO.b();
        ((qq0) en4VarO.b).samplingDenominator_ = j;
        ro0 ro0VarA = en4VarO.a();
        ro0VarA.getClass();
        qq0 qq0Var12 = (qq0) ro0VarA;
        kw4 kw4VarP = xp0.p();
        kw4VarP.getClass();
        be1 be1Var = be1.OS_ANDROID;
        be1Var.getClass();
        kw4VarP.b();
        xp0 xp0Var = (xp0) kw4VarP.b;
        xp0Var.getClass();
        xp0Var.os_ = be1Var.getNumber();
        kw4VarP.b();
        xp0 xp0Var2 = (xp0) kw4VarP.b;
        xp0Var2.getClass();
        xp0Var2.osVersion_ = str2;
        kw4VarP.b();
        xp0 xp0Var3 = (xp0) kw4VarP.b;
        xp0Var3.getClass();
        xp0Var3.deviceModel_ = str3;
        kw4VarP.b();
        ((xp0) kw4VarP.b).targetVersion_ = i;
        String str7 = this.h;
        str7.getClass();
        kw4VarP.b();
        xp0 xp0Var4 = (xp0) kw4VarP.b;
        xp0Var4.getClass();
        xp0Var4.sdkVersion_ = str7;
        String str8 = this.g;
        str8.getClass();
        kw4VarP.b();
        xp0 xp0Var5 = (xp0) kw4VarP.b;
        xp0Var5.getClass();
        xp0Var5.afmaVersion_ = str8;
        kw4VarP.b();
        xp0 xp0Var6 = (xp0) kw4VarP.b;
        xp0Var6.getClass();
        xp0Var6.appName_ = packageName;
        kw4VarP.b();
        xp0 xp0Var7 = (xp0) kw4VarP.b;
        xp0Var7.getClass();
        xp0Var7.appVersionName_ = str;
        String str9 = this.f;
        str9.getClass();
        kw4VarP.b();
        xp0 xp0Var8 = (xp0) kw4VarP.b;
        xp0Var8.getClass();
        xp0Var8.appId_ = str9;
        String country2 = Locale.getDefault().getCountry();
        country2.getClass();
        kw4VarP.b();
        xp0 xp0Var9 = (xp0) kw4VarP.b;
        xp0Var9.getClass();
        xp0Var9.country_ = country2;
        ro0 ro0VarA2 = kw4VarP.a();
        ro0VarA2.getClass();
        xp0 xp0Var10 = (xp0) ro0VarA2;
        d2 d2Var = z03.a;
        double dC = d2Var.c();
        cm0 cm0Var3 = this.b;
        cm0Var3.getClass();
        this.k = dC < ((Number) cm0Var3.a("gads:cui_monitoring_session_sample_rate", dValueOf3, hlVar)).doubleValue();
        double dC2 = d2Var.c();
        cm0 cm0Var4 = this.b;
        cm0Var4.getClass();
        this.l = dC2 < ((Number) cm0Var4.a("gads:trapped_exception_monitoring_session_sample_rate", dValueOf3, hlVar)).doubleValue();
        double dC3 = d2Var.c();
        cm0 cm0Var5 = this.b;
        cm0Var5.getClass();
        this.m = dC3 < ((Number) cm0Var5.a("gads:untrapped_exception_monitoring_session_sample_rate", dValueOf4, hlVar)).doubleValue();
        double dC4 = d2Var.c();
        cm0 cm0Var6 = this.b;
        cm0Var6.getClass();
        this.n = dC4 < ((Number) cm0Var6.a("gads:cui_monitoring_trace_failure_stacktrace_rate", d, hlVar)).doubleValue();
        cm0 cm0Var7 = this.b;
        cm0Var7.getClass();
        Map map = (Map) cm0Var7.a("gads:per_trace_sample_rate_up_sampling", defpackage.y32.M(new defpackage.gm2(String.valueOf(iq0.CUI_NAME_ADREQUEST.getNumber()), dValueOf2), new defpackage.gm2(String.valueOf(iq0.CUI_NAME_SDKINIT_SDKCORE.getNumber()), dValueOf2), new defpackage.gm2(String.valueOf(iq0.CUI_NAME_WEBVIEW_INITIALIZATION.getNumber()), dValueOf2), new defpackage.gm2(String.valueOf(iq0.CUI_NAME_WEBVIEW_LOAD.getNumber()), dValueOf2), new defpackage.gm2(String.valueOf(iq0.CUI_NAME_INSTALL_REFERRER_DETAILS.getNumber()), dValueOf4), new defpackage.gm2(String.valueOf(iq0.CUI_NAME_INSTALL_REFERRER_TASK.getNumber()), dValueOf4), new defpackage.gm2(String.valueOf(iq0.CUI_NAME_POST_CLICK_LIFECYCLE_MONITORING.getNumber()), dValueOf4)), vl.q);
        LinkedHashMap linkedHashMap = new LinkedHashMap(defpackage.y32.L(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), Boolean.valueOf(z03.a.c() < ((Number) entry.getValue()).doubleValue()));
        }
        this.o = linkedHashMap;
        rp rpVar = (rp) this.i.get();
        g33 g33Var = this.d;
        rpVar.getClass();
        g33Var.getClass();
        cm0 cm0Var8 = g33Var.c;
        cm0Var8.getClass();
        Map map2 = (Map) cm0Var8.a("gads:per_trace_sample_rate_down_sampling", defpackage.y32.M(new defpackage.gm2(String.valueOf(iq0.CUI_NAME_SIGNAL.getNumber()), dValueOf3), new defpackage.gm2(String.valueOf(iq0.CUI_NAME_SIGNAL_UPDATE_SIGNALS.getNumber()), d)), vl.q);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(defpackage.y32.L(map2.size()));
        for (Map.Entry entry2 : map2.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), Boolean.valueOf(z03.a.c() < ((Number) entry2.getValue()).doubleValue()));
        }
        g33Var.k = linkedHashMap2;
        g33Var.a(kf0Var, qq0Var12, rpVar);
        eh0 eh0Var = this.e;
        eh0Var.getClass();
        cm0 cm0Var9 = eh0Var.c;
        cm0Var9.getClass();
        hl hlVar2 = vl.c;
        if (((Number) cm0Var9.a("gads:trapped_exception_monitoring_session_sample_rate", dValueOf3, hlVar2)).doubleValue() > 0.0d) {
            cm0 cm0Var10 = eh0Var.c;
            cm0Var10.getClass();
            eh0Var.k = (long) (1.0d / ((Number) cm0Var10.a("gads:trapped_exception_monitoring_session_sample_rate", dValueOf3, hlVar2)).doubleValue());
        }
        cm0 cm0Var11 = eh0Var.c;
        cm0Var11.getClass();
        if (((Number) cm0Var11.a("gads:untrapped_exception_monitoring_session_sample_rate", dValueOf4, hlVar2)).doubleValue() > 0.0d) {
            cm0 cm0Var12 = eh0Var.c;
            cm0Var12.getClass();
            eh0Var.l = (long) (1.0d / ((Number) cm0Var12.a("gads:untrapped_exception_monitoring_session_sample_rate", dValueOf4, hlVar2)).doubleValue());
        }
        eh0Var.a(kf0Var, xp0Var10, rpVar);
    }

    public final void a(String str, Throwable th) {
        th.getClass();
        str.getClass();
        sp3 sp3Var = fp0.a;
        fp0.a(new t23(str, th));
        if (this.l) {
            eh0 eh0Var = this.e;
            p23 p23Var = c33.b().a;
            e33 e33Var = p23Var != null ? p23Var.a : null;
            this.c.getClass();
            eh0Var.a(new gh0(th, str, e33Var, true, System.currentTimeMillis()));
        }
    }

    public final void a(Throwable th) throws Throwable {
        th.getClass();
        sp3 sp3Var = fp0.a;
        fp0.a(new u23(th));
        if (this.m) {
            boolean z = false;
            boolean z2 = false;
            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                StackTraceElement[] stackTrace = cause.getStackTrace();
                stackTrace.getClass();
                for (StackTraceElement stackTraceElement : stackTrace) {
                    String className = stackTraceElement.getClassName();
                    className.getClass();
                    if (is3.K(className, "com.google.android.libraries.ads.mobile.sdk", false)) {
                        z = true;
                    }
                    if (defpackage.um1.d(stackTraceElement.getClassName(), w23.class.getName()) || defpackage.um1.d(stackTraceElement.getClassName(), eh0.class.getName())) {
                        z2 = true;
                        break;
                    }
                }
            }
            if (z && !z2) {
                eh0 eh0Var = this.e;
                this.c.getClass();
                eh0Var.a(new gh0(th, "UNTRAPPED_EXCEPTION", null, false, System.currentTimeMillis()));
            }
        }
        mk5.d0(defpackage.cg2.b, new v23(this, null));
    }
}
