package ads_mobile_sdk;

import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class om1 implements Runnable {
    public final WebView a;

    public om1(pm1 pm1Var) {
        this.a = pm1Var.e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.destroy();
    }
}
