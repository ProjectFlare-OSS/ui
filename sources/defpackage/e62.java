package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e62 extends MediaRouter2$ControllerCallback {
    public final /* synthetic */ k62 a;

    public e62(k62 k62Var) {
        this.a = k62Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.i(routingController);
    }
}
