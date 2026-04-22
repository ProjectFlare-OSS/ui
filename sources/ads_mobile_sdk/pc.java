package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.os.Build;
import android.view.WindowManager;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.kw4;
import defpackage.mr4;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pc {
    public final Context a;
    public final mr4 b;
    public final fw c;
    public final rp d;
    public final cm0 e;
    public final xp0 f;

    public pc(Context context, String str, String str2, String str3, mr4 mr4Var, fw fwVar, rp rpVar, cm0 cm0Var) {
        PackageInfo packageInfo;
        context.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        mr4Var.getClass();
        fwVar.getClass();
        rpVar.getClass();
        cm0Var.getClass();
        this.a = context;
        this.b = mr4Var;
        this.c = fwVar;
        this.d = rpVar;
        this.e = cm0Var;
        Rect rectA = a();
        PackageManager packageManager = context.getPackageManager();
        String str4 = (packageManager == null || (packageInfo = packageManager.getPackageInfo(context.getPackageName(), UserMetadata.MAX_ROLLOUT_ASSIGNMENTS)) == null || (str4 = packageInfo.versionName) == null) ? "" : str4;
        kw4 kw4VarP = xp0.p();
        kw4VarP.getClass();
        zp0 zp0Var = new zp0(kw4VarP);
        zp0Var.b();
        zp0Var.c();
        String str5 = Build.VERSION.RELEASE;
        str5.getClass();
        zp0Var.g(str5);
        String str6 = Build.MODEL;
        str6.getClass();
        zp0Var.f(str6);
        zp0Var.c(Build.VERSION.SDK_INT);
        zp0Var.h(str3);
        zp0Var.a(str2);
        String packageName = context.getPackageName();
        packageName.getClass();
        zp0Var.c(packageName);
        zp0Var.d(str4);
        zp0Var.b(str);
        String country = Locale.getDefault().getCountry();
        country.getClass();
        zp0Var.e(country);
        zp0Var.b(rectA.width());
        zp0Var.a(rectA.height());
        this.f = zp0Var.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ee0 r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.pc.a(ee0):java.lang.Object");
    }

    public final Rect a() {
        Rect bounds;
        Object systemService = this.a.getSystemService("window");
        systemService.getClass();
        WindowManager windowManager = (WindowManager) systemService;
        if (Build.VERSION.SDK_INT >= 30) {
            bounds = windowManager.getMaximumWindowMetrics().getBounds();
        } else {
            Rect rect = new Rect();
            windowManager.getDefaultDisplay().getRectSize(rect);
            bounds = rect;
        }
        bounds.getClass();
        return bounds;
    }
}
