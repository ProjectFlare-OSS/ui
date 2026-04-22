package ads_mobile_sdk;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ft0 {
    public static ft0 b;
    public final gt0 a;

    public ft0(Context context) {
        this.a = gt0.a(context);
    }

    public static final ft0 a(Context context) {
        ft0 ft0Var;
        synchronized (ft0.class) {
            try {
                if (b == null) {
                    b = new ft0(context);
                }
                ft0Var = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ft0Var;
    }

    public final boolean b() {
        boolean z;
        synchronized (ft0.class) {
            z = this.a.b.getBoolean("paidv2_user_option", true);
        }
        return z;
    }

    public final boolean a() {
        boolean z;
        synchronized (ft0.class) {
            z = this.a.b.getBoolean("paidv2_publisher_option", true);
        }
        return z;
    }
}
