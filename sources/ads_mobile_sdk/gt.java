package ads_mobile_sdk;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gt {
    public static final gt a = new gt();

    public final hh0 a(int i, long j, String str) {
        str.getClass();
        t13 t13Var = new t13(null, str);
        int i2 = kt.j;
        int i3 = defpackage.es0.d;
        return new hh0(new ThreadPoolExecutor(i, i, defpackage.es0.j(j, defpackage.gs0.SECONDS), TimeUnit.SECONDS, new LinkedBlockingQueue(), t13Var), t13Var);
    }
}
