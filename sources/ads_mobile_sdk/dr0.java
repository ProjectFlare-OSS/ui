package ads_mobile_sdk;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.webkit.CookieManager;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.bs3;
import defpackage.dw0;
import defpackage.ei4;
import defpackage.is3;
import defpackage.mk5;
import defpackage.nq3;
import defpackage.nz4;
import defpackage.sj4;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dr0 {
    public static final sj4 f = new sj4();
    public static final AtomicReference g;
    public final Context a;
    public final x b;
    public final cm0 c;
    public final c0 d;
    public final Class e;

    static {
        ei4.s("/aclk", "/pcs/click", "/dbm/clk");
        g = new AtomicReference(null);
    }

    public dr0(Context context, x xVar, cm0 cm0Var, c0 c0Var, Class cls) {
        context.getClass();
        xVar.getClass();
        cm0Var.getClass();
        c0Var.getClass();
        cls.getClass();
        this.a = context;
        this.b = xVar;
        this.c = cm0Var;
        this.d = c0Var;
        this.e = cls;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static ads_mobile_sdk.cr0 a(android.content.Context r3) {
        /*
            r3.getClass()
            ads_mobile_sdk.cr0 r0 = new ads_mobile_sdk.cr0
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r1 = r1.getLanguage()
            java.util.Locale r2 = java.util.Locale.getDefault()
            java.lang.String r2 = r2.getCountry()
            r0.<init>(r1, r2)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r1 < r2) goto L31
            java.lang.Class r1 = defpackage.o3.n()
            java.lang.Object r3 = r3.getSystemService(r1)
            android.app.LocaleManager r3 = defpackage.o3.b(r3)
            if (r3 == 0) goto L42
            android.os.LocaleList r3 = defpackage.o3.f(r3)
            goto L43
        L31:
            android.content.res.Resources r3 = r3.getResources()
            if (r3 == 0) goto L42
            android.content.res.Configuration r3 = r3.getConfiguration()
            if (r3 == 0) goto L42
            android.os.LocaleList r3 = r3.getLocales()
            goto L43
        L42:
            r3 = 0
        L43:
            if (r3 == 0) goto L5d
            boolean r1 = r3.isEmpty()
            if (r1 != 0) goto L5d
            r0 = 0
            java.util.Locale r3 = r3.get(r0)
            ads_mobile_sdk.cr0 r0 = new ads_mobile_sdk.cr0
            java.lang.String r1 = r3.getLanguage()
            java.lang.String r3 = r3.getCountry()
            r0.<init>(r1, r3)
        L5d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dr0.a(android.content.Context):ads_mobile_sdk.cr0");
    }

    public final boolean b(Uri uri) {
        uri.getClass();
        String host = uri.getHost();
        if (host != null) {
            cm0 cm0Var = this.c;
            cm0Var.getClass();
            List list = (List) cm0Var.a("gads:google_ad_domain_suffixes", ei4.s(".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"), vl.g);
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (is3.F(host, (String) it.next(), false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean c(Uri uri) {
        uri.getClass();
        if (!b(uri)) {
            return false;
        }
        String string = uri.toString();
        cm0 cm0Var = this.c;
        cm0Var.getClass();
        List<String> list = (List) cm0Var.a("gads:impression_url_pattern_match", ei4.r("^[^?]*(/adview|/pcs/view).*"), vl.g);
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (String str : list) {
            str.getClass();
            Pattern patternCompile = Pattern.compile(str);
            patternCompile.getClass();
            string.getClass();
            if (patternCompile.matcher(string).find()) {
                return true;
            }
        }
        return false;
    }

    public final Map d(Uri uri) {
        String encodedQuery;
        uri.getClass();
        cm0 cm0Var = this.c;
        cm0Var.getClass();
        int i = 0;
        if (!((Boolean) cm0Var.a("gads:uri_query_to_map:enabled", Boolean.TRUE, vl.b)).booleanValue()) {
            if (uri.isOpaque()) {
                return dw0.a;
            }
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            queryParameterNames.getClass();
            defpackage.r50 r50Var = new defpackage.r50(i, queryParameterNames);
            ar0 ar0Var = ar0.a;
            ar0Var.getClass();
            defpackage.i01 i01Var = new defpackage.i01(r50Var, ar0Var);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            defpackage.h01 h01Var = new defpackage.h01(i01Var);
            while (h01Var.hasNext()) {
                Object next = h01Var.next();
                linkedHashMap.put(next, uri.getQueryParameter((String) next));
            }
            return linkedHashMap;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (!uri.isOpaque() && (encodedQuery = uri.getEncodedQuery()) != null) {
            int length = encodedQuery.length();
            while (true) {
                int iR = bs3.R(encodedQuery, '&', i, 4);
                int i2 = iR != -1 ? iR : length;
                int iR2 = bs3.R(encodedQuery, '=', i, 4);
                if (iR2 > i2 || iR2 == -1) {
                    iR2 = i2;
                }
                String strDecode = Uri.decode(encodedQuery.substring(i, iR2));
                String strDecode2 = iR2 == i2 ? "" : Uri.decode(encodedQuery.substring(iR2 + 1, i2));
                strDecode.getClass();
                strDecode2.getClass();
                linkedHashMap2.put(strDecode, strDecode2);
                if (iR == -1) {
                    break;
                }
                i = iR + 1;
            }
        }
        return linkedHashMap2;
    }

    public static CookieManager b() {
        int iMyUid = Process.myUid();
        if (iMyUid == 0 || iMyUid == 1000 || iMyUid == 1001 || iMyUid == 1002 || iMyUid == 1027) {
            return null;
        }
        return CookieManager.getInstance();
    }

    public final boolean c() {
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i >= 26) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.isInstantApp();
            }
            return false;
        }
        try {
            context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final Intent a(Context context, nz4 nz4Var) {
        context.getClass();
        nz4Var.getClass();
        Intent intent = new Intent(context, (Class<?>) this.e);
        Bundle bundle = new Bundle();
        c0 c0Var = this.d;
        c0Var.getClass();
        int andIncrement = c0Var.c.getAndIncrement();
        defpackage.kf0 kf0Var = c0Var.a;
        b0 b0Var = new b0(c0Var, andIncrement, null);
        kf0Var.getClass();
        nq3 nq3VarT = mk5.T(kf0Var, defpackage.zv0.a, new q33(b0Var, null), 2);
        c0Var.d.put(Integer.valueOf(andIncrement), new a0(nz4Var, nq3VarT));
        bundle.putInt("ad_activity_delegate", andIncrement);
        intent.putExtra("ad_activity_delegate_bundle", bundle);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        return intent;
    }

    public final boolean a(Uri uri) {
        uri.getClass();
        if (!b(uri)) {
            return false;
        }
        String string = uri.toString();
        cm0 cm0Var = this.c;
        cm0Var.getClass();
        List<String> list = (List) cm0Var.a("gads:click_url_pattern_match", ei4.r("^[^?]*(/aclk|/pcs/click|/dbm/clk).*"), vl.g);
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (String str : list) {
            str.getClass();
            Pattern patternCompile = Pattern.compile(str);
            patternCompile.getClass();
            string.getClass();
            if (patternCompile.matcher(string).find()) {
                return true;
            }
        }
        return false;
    }

    public final boolean a(Intent intent) {
        if (intent == null) {
            return false;
        }
        Context contextB = this.b.b();
        if (contextB == null) {
            contextB = this.a;
        }
        if (!(contextB instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            contextB.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            r33.a("Exception starting Activity: " + e, null, 6);
            return false;
        }
    }

    public final long a() {
        PackageInfo packageInfo;
        PackageInfo packageInfo2;
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i >= 33) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (packageInfo2 = packageManager.getPackageInfo(this.a.getPackageName(), PackageManager.PackageInfoFlags.of(128L))) == null) {
                return 0L;
            }
            return packageInfo2.getLongVersionCode();
        }
        PackageManager packageManager2 = context.getPackageManager();
        return (packageManager2 == null || (packageInfo = packageManager2.getPackageInfo(this.a.getPackageName(), UserMetadata.MAX_ROLLOUT_ASSIGNMENTS)) == null) ? 0 : packageInfo.versionCode;
    }
}
