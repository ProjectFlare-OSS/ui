package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tw implements hw4 {
    public final cw4 a;

    public tw(e41 e41Var) {
        this.a = e41Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        PackageInfo packageInfo;
        Context context = (Context) this.a.get();
        context.getClass();
        PackageManager packageManager = context.getPackageManager();
        return Integer.valueOf((packageManager == null || (packageInfo = packageManager.getPackageInfo(context.getPackageName(), UserMetadata.MAX_ROLLOUT_ASSIGNMENTS)) == null) ? 0 : packageInfo.versionCode);
    }
}
