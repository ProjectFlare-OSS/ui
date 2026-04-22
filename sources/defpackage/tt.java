package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.VolumeApp;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tt {
    public volatile z51 a;
    public final VolumeApp b;
    public volatile ye2 c;
    public volatile boolean d;

    public /* synthetic */ tt(VolumeApp volumeApp) {
        this.b = volumeApp;
    }

    public final boolean a() {
        try {
            VolumeApp volumeApp = this.b;
            return volumeApp.getPackageManager().getApplicationInfo(volumeApp.getPackageName(), UserMetadata.MAX_ROLLOUT_ASSIGNMENTS).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            z65.i("BillingClient", e, "Unable to retrieve metadata value for enableBillingOverridesTesting.");
            return false;
        }
    }
}
