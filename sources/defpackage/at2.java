package defpackage;

import android.media.MediaRouter;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class at2 extends p62 {
    public final MediaRouter.RouteInfo a;

    public at2(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // defpackage.p62
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // defpackage.p62
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
