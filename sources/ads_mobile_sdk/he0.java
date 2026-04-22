package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class he0 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ je0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he0(je0 je0Var) {
        super(0);
        this.a = je0Var;
    }

    @Override // defpackage.o81
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        ActivityInfo activityInfo;
        Context applicationContext = this.a.c.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = this.a.c;
        }
        je0 je0Var = this.a;
        PackageManager packageManager = je0Var.c.getPackageManager();
        packageManager.getClass();
        ResolveInfo resolveInfoA = je0.a(je0Var, packageManager);
        if (resolveInfoA == null || (activityInfo = resolveInfoA.activityInfo) == null) {
            return null;
        }
        try {
            PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(activityInfo.packageName, 0);
            if (packageInfo != null) {
                return packageInfo.versionCode + "." + activityInfo.packageName;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }
}
