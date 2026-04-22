package defpackage;

import ads_mobile_sdk.l43;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class up4 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        Handler handler = l43.i;
        if (handler != null) {
            handler.post(l43.j);
            l43.i.postDelayed(l43.k, 200L);
        }
    }
}
