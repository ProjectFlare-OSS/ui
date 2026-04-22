package defpackage;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nb implements mb {
    public static volatile nb c;
    public final AppMeasurementSdk a;
    public final ConcurrentHashMap b;

    public nb(AppMeasurementSdk appMeasurementSdk) {
        n95.j(appMeasurementSdk);
        this.a = appMeasurementSdk;
        this.b = new ConcurrentHashMap();
    }

    public final void a(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!t65.c.contains(str) && t65.a(str2, bundle) && t65.b(str, str2, bundle)) {
            if ("clx".equals(str) && "_ae".equals(str2)) {
                bundle.putLong("_r", 1L);
            }
            this.a.logEvent(str, str2, bundle);
        }
    }

    public final xm5 b(String str, kb kbVar) {
        n95.j(kbVar);
        if (!t65.c.contains(str)) {
            boolean zIsEmpty = str.isEmpty();
            ConcurrentHashMap concurrentHashMap = this.b;
            if (zIsEmpty || !concurrentHashMap.containsKey(str) || concurrentHashMap.get(str) == null) {
                boolean zEquals = "fiam".equals(str);
                AppMeasurementSdk appMeasurementSdk = this.a;
                zx5 ps3Var = zEquals ? new ps3(appMeasurementSdk, kbVar) : "clx".equals(str) ? new v15(appMeasurementSdk, kbVar) : null;
                if (ps3Var != null) {
                    concurrentHashMap.put(str, ps3Var);
                    return new xm5(10);
                }
            }
        }
        return null;
    }
}
