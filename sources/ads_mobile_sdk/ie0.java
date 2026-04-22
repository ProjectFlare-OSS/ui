package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ie0 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ je0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie0(je0 je0Var) {
        super(0);
        this.a = je0Var;
    }

    @Override // defpackage.o81
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        try {
            Context applicationContext = this.a.c.getApplicationContext();
            if (applicationContext == null) {
                applicationContext = this.a.c;
            }
            PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo("com.android.vending", UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.versionCode + "." + packageInfo.packageName;
        } catch (Exception unused) {
            return null;
        }
    }
}
