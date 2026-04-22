package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u35 extends wq {
    public Boolean c;
    public String d;
    public t35 e;
    public Boolean f;

    public final Bundle A() {
        ji5 ji5Var = (ji5) this.b;
        try {
            Context context = ji5Var.a;
            Context context2 = ji5Var.a;
            if5 if5Var = ji5Var.f;
            if (context.getPackageManager() == null) {
                ji5.l(if5Var);
                if5Var.g.b("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoB = jh4.a(context2).b(UserMetadata.MAX_ROLLOUT_ASSIGNMENTS, context2.getPackageName());
            if (applicationInfoB != null) {
                return applicationInfoB.metaData;
            }
            ji5.l(if5Var);
            if5Var.g.b("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            if5 if5Var2 = ji5Var.f;
            ji5.l(if5Var2);
            if5Var2.g.c(e, "Failed to load metadata: Package name not found");
            return null;
        }
    }

    public final Boolean B(String str) {
        n95.g(str);
        Bundle bundleA = A();
        if (bundleA != null) {
            if (bundleA.containsKey(str)) {
                return Boolean.valueOf(bundleA.getBoolean(str));
            }
            return null;
        }
        if5 if5Var = ((ji5) this.b).f;
        ji5.l(if5Var);
        if5Var.g.b("Failed to load metadata: Metadata bundle is null");
        return null;
    }

    public final boolean C() {
        ((ji5) this.b).getClass();
        Boolean boolB = B("firebase_analytics_collection_deactivated");
        return boolB != null && boolB.booleanValue();
    }

    public final boolean D() {
        Boolean boolB = B("google_analytics_automatic_screen_reporting_enabled");
        return boolB == null || boolB.booleanValue();
    }

    public final ok5 E(String str, boolean z) {
        Object obj;
        n95.g(str);
        ji5 ji5Var = (ji5) this.b;
        Bundle bundleA = A();
        if (bundleA == null) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.g.b("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleA.get(str);
        }
        ok5 ok5Var = ok5.b;
        if (obj == null) {
            return ok5Var;
        }
        if (Boolean.TRUE.equals(obj)) {
            return ok5.e;
        }
        if (Boolean.FALSE.equals(obj)) {
            return ok5.d;
        }
        if (z && "eu_consent_policy".equals(obj)) {
            return ok5.c;
        }
        if5 if5Var2 = ji5Var.f;
        ji5.l(if5Var2);
        if5Var2.j.c(str, "Invalid manifest metadata for");
        return ok5Var;
    }

    public final boolean q(String str) {
        return "1".equals(this.e.d(str, "gaia_collection_enabled"));
    }

    public final boolean r(String str) {
        return "1".equals(this.e.d(str, "measurement.event_sampling_enabled"));
    }

    public final boolean s() {
        if (this.c == null) {
            Boolean boolB = B("app_measurement_lite");
            this.c = boolB;
            if (boolB == null) {
                this.c = Boolean.FALSE;
            }
        }
        return this.c.booleanValue() || !((ji5) this.b).b;
    }

    public final String t(String str) {
        ji5 ji5Var = (ji5) this.b;
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            n95.j(str2);
            return str2;
        } catch (ClassNotFoundException e) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.g.c(e, "Could not find SystemProperties class");
            return "";
        } catch (IllegalAccessException e2) {
            if5 if5Var2 = ji5Var.f;
            ji5.l(if5Var2);
            if5Var2.g.c(e2, "Could not access SystemProperties.get()");
            return "";
        } catch (NoSuchMethodException e3) {
            if5 if5Var3 = ji5Var.f;
            ji5.l(if5Var3);
            if5Var3.g.c(e3, "Could not find SystemProperties.get() method");
            return "";
        } catch (InvocationTargetException e4) {
            if5 if5Var4 = ji5Var.f;
            ji5.l(if5Var4);
            if5Var4.g.c(e4, "SystemProperties.get() threw an exception");
            return "";
        }
    }

    public final void u() {
        ((ji5) this.b).getClass();
    }

    public final String v(String str, ld5 ld5Var) {
        return TextUtils.isEmpty(str) ? (String) ld5Var.a(null) : (String) ld5Var.a(this.e.d(str, ld5Var.a));
    }

    public final long w(String str, ld5 ld5Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) ld5Var.a(null)).longValue();
        }
        String strD = this.e.d(str, ld5Var.a);
        if (TextUtils.isEmpty(strD)) {
            return ((Long) ld5Var.a(null)).longValue();
        }
        try {
            return ((Long) ld5Var.a(Long.valueOf(Long.parseLong(strD)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) ld5Var.a(null)).longValue();
        }
    }

    public final int x(String str, ld5 ld5Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) ld5Var.a(null)).intValue();
        }
        String strD = this.e.d(str, ld5Var.a);
        if (TextUtils.isEmpty(strD)) {
            return ((Integer) ld5Var.a(null)).intValue();
        }
        try {
            return ((Integer) ld5Var.a(Integer.valueOf(Integer.parseInt(strD)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) ld5Var.a(null)).intValue();
        }
    }

    public final double y(String str, ld5 ld5Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) ld5Var.a(null)).doubleValue();
        }
        String strD = this.e.d(str, ld5Var.a);
        if (TextUtils.isEmpty(strD)) {
            return ((Double) ld5Var.a(null)).doubleValue();
        }
        try {
            return ((Double) ld5Var.a(Double.valueOf(Double.parseDouble(strD)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) ld5Var.a(null)).doubleValue();
        }
    }

    public final boolean z(String str, ld5 ld5Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) ld5Var.a(null)).booleanValue();
        }
        String strD = this.e.d(str, ld5Var.a);
        return TextUtils.isEmpty(strD) ? ((Boolean) ld5Var.a(null)).booleanValue() : ((Boolean) ld5Var.a(Boolean.valueOf("1".equals(strD)))).booleanValue();
    }
}
