package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ng2 {
    public final NotificationManager a;

    static {
        new HashSet();
    }

    public ng2(Context context) {
        this.a = (NotificationManager) context.getSystemService("notification");
    }
}
