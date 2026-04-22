package ads_mobile_sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import defpackage.ei4;
import defpackage.sp3;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ww2 extends ax2 {
    public final Context d;
    public final je0 e;
    public final cm0 f;
    public final dr0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww2(Context context, je0 je0Var, cm0 cm0Var, dr0 dr0Var) {
        super(iq0.CUI_NAME_SDKINIT_INIT_DEVICE_SIGNAL);
        context.getClass();
        je0Var.getClass();
        cm0Var.getClass();
        dr0Var.getClass();
        this.d = context;
        this.e = je0Var;
        this.f = cm0Var;
        this.g = dr0Var;
    }

    @Override // defpackage.zi4
    public final oq0 a() {
        return oq0.STATIC_DEVICE;
    }

    public final boolean b() {
        int identifier = this.d.getResources().getIdentifier("Theme.Translucent", "style", "android");
        int identifier2 = this.d.getResources().getIdentifier("Theme.GoogleMobileAds", "style", this.d.getPackageName());
        if (identifier == 0 && identifier2 == 0) {
            fp0.b("Please set theme of AdActivity to @style/Theme.GoogleMobileAds to enable\n      transparent background interstitial ads.", null);
            return false;
        }
        try {
            int i = this.d.getPackageManager().getActivityInfo(new ComponentName(this.d.getPackageName(), "com.google.android.libraries.ads.mobile.sdk.common.AdActivity"), 0).theme;
            if (i != identifier && i != identifier2) {
                fp0.b("Please set theme of AdActivity to @style/Theme.GoogleMobileAds to enable\n      transparent background interstitial ads.", null);
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            sp3 sp3Var = fp0.a;
            fp0.c("Failed to fetch AdActivity theme: " + e, null);
            fp0.b("Please set theme of AdActivity to @style/Theme.GoogleMobileAds to enable\n      transparent background interstitial ads.", null);
            return false;
        }
    }

    @Override // defpackage.zi4
    public final Object c(defpackage.ee0 ee0Var) {
        String str;
        String str2;
        String str3 = Build.FINGERPRINT;
        PackageManager packageManager = this.e.c.getPackageManager();
        packageManager.getClass();
        boolean z = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=donuts")), 65536) != null;
        PackageManager packageManager2 = this.e.c.getPackageManager();
        packageManager2.getClass();
        boolean z2 = packageManager2.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.google.com")), 65536) != null;
        String country = Locale.getDefault().getCountry();
        boolean zBooleanValue = ((Boolean) this.e.f.getValue()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) this.e.k.getValue()).booleanValue();
        boolean zBooleanValue3 = ((Boolean) this.e.h.getValue()).booleanValue();
        boolean zBooleanValue4 = ((Boolean) this.e.g.getValue()).booleanValue();
        String language = Locale.getDefault().getLanguage();
        defpackage.mx1 mx1VarI = ei4.i();
        LocaleList localeList = LocaleList.getDefault();
        localeList.getClass();
        int size = localeList.size();
        for (int i = 0; i < size; i++) {
            String language2 = localeList.get(i).getLanguage();
            language2.getClass();
            mx1VarI.add(language2);
        }
        defpackage.mx1 mx1VarF = ei4.f(mx1VarI);
        String str4 = (String) this.e.j.getValue();
        String str5 = (String) this.e.i.getValue();
        this.e.getClass();
        long availableBytes = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / 1024;
        boolean zBooleanValue5 = ((Boolean) this.e.m.getValue()).booleanValue();
        cm0 cm0Var = this.f;
        cm0Var.getClass();
        boolean z3 = z;
        if (((Boolean) cm0Var.a("gads:add_system_default_locale", Boolean.FALSE, vl.b)).booleanValue()) {
            dr0 dr0Var = this.g;
            Context context = this.d;
            dr0Var.getClass();
            cr0 cr0VarA = dr0.a(context);
            str = cr0VarA.b;
            str2 = cr0VarA.a;
        } else {
            str = null;
            str2 = null;
        }
        String str6 = Build.MODEL;
        int i2 = Build.VERSION.SDK_INT;
        boolean zB = b();
        country.getClass();
        language.getClass();
        str6.getClass();
        str3.getClass();
        return new op0(new vw2(z3, z2, country, str, zBooleanValue3, zBooleanValue4, language, mx1VarF, str2, str4, str6, str3, availableBytes, zBooleanValue2, str5, zBooleanValue, i2, zB, zBooleanValue5));
    }
}
