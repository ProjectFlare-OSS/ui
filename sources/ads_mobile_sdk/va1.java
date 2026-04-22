package ads_mobile_sdk;

import android.webkit.WebView;
import defpackage.bd4;
import defpackage.ed4;
import defpackage.ly4;
import defpackage.nx4;
import java.util.Timer;
import java.util.TimerTask;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class va1 extends TimerTask {
    public final /* synthetic */ ly4 a;
    public final /* synthetic */ Timer b;
    public final /* synthetic */ ya1 c;

    public va1(ya1 ya1Var, ly4 ly4Var, Timer timer) {
        this.c = ya1Var;
        this.a = ly4Var;
        this.b = timer;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        WebView webView = this.c.b;
        WeakHashMap weakHashMap = bd4.a;
        if (!ed4.d.b()) {
            throw ed4.a();
        }
        bd4.b(webView).a.removeWebMessageListener("omidJsSessionService");
        vx1.a(((nx4) this.a).a, true);
        this.b.cancel();
    }
}
