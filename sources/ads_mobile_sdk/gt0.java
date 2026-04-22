package ads_mobile_sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import defpackage.pk4;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gt0 {
    public static gt0 c;
    public final String a;
    public final SharedPreferences b;

    public gt0(Context context) {
        this.a = context.getPackageName();
        this.b = context.getSharedPreferences("paid_storage_sp", 0);
    }

    public final void a(Object obj, String str) throws IOException {
        boolean zCommit;
        if (obj instanceof String) {
            zCommit = this.b.edit().putString(str, (String) obj).commit();
        } else if (obj instanceof Long) {
            zCommit = this.b.edit().putLong(str, ((Long) obj).longValue()).commit();
        } else if (obj instanceof Boolean) {
            zCommit = this.b.edit().putBoolean(str, ((Boolean) obj).booleanValue()).commit();
        } else {
            if (!(obj instanceof Integer)) {
                Log.e("GpidLifecycleSPHandler", "Unexpected object class " + obj.getClass() + " for app " + this.a);
                StringBuilder sbS = pk4.s("Failed to store ", str, " for app ");
                sbS.append(this.a);
                throw new IOException(sbS.toString());
            }
            zCommit = this.b.edit().putInt(str, ((Integer) obj).intValue()).commit();
        }
        if (zCommit) {
            return;
        }
        StringBuilder sbS2 = pk4.s("Failed to store ", str, " for app ");
        sbS2.append(this.a);
        throw new IOException(sbS2.toString());
    }

    public final void a(String str) throws IOException {
        if (this.b.edit().remove(str).commit()) {
            return;
        }
        StringBuilder sbS = pk4.s("Failed to remove ", str, " for app ");
        sbS.append(this.a);
        throw new IOException(sbS.toString());
    }

    public static gt0 a(Context context) {
        if (c == null) {
            c = new gt0(context);
        }
        return c;
    }
}
