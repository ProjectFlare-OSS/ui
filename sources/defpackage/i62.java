package defpackage;

import android.media.MediaRouter2$RouteCallback;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i62 extends MediaRouter2$RouteCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ k62 b;

    public /* synthetic */ i62(k62 k62Var, int i) {
        this.a = i;
        this.b = k62Var;
    }

    public void onRoutesAdded(List list) {
        switch (this.a) {
            case 0:
                this.b.h();
                break;
            default:
                super.onRoutesAdded(list);
                break;
        }
    }

    public void onRoutesChanged(List list) {
        switch (this.a) {
            case 0:
                this.b.h();
                break;
            default:
                super.onRoutesChanged(list);
                break;
        }
    }

    public void onRoutesRemoved(List list) {
        switch (this.a) {
            case 0:
                this.b.h();
                break;
            default:
                super.onRoutesRemoved(list);
                break;
        }
    }

    public void onRoutesUpdated(List list) {
        switch (this.a) {
            case 1:
                this.b.h();
                break;
            default:
                super.onRoutesUpdated(list);
                break;
        }
    }
}
