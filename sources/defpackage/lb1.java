package defpackage;

import android.app.NotificationChannel;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class lb1 {
    public static /* synthetic */ NotificationChannel B(String str) {
        return new NotificationChannel("VolumeBlurService", str, 1);
    }

    public static /* synthetic */ NotificationChannel a(String str) {
        return new NotificationChannel("com.google.android.gms.availability", str, 4);
    }
}
