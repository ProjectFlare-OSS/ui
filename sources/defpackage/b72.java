package defpackage;

import android.media.MediaRouter;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b72 extends MediaRouter.VolumeCallback {
    public final zs2 a;

    public b72(zs2 zs2Var) {
        this.a = zs2Var;
    }

    @Override // android.media.MediaRouter.VolumeCallback
    public final void onVolumeSetRequest(MediaRouter.RouteInfo routeInfo, int i) {
        this.a.getClass();
        ct2 ct2VarM = zs2.m(routeInfo);
        if (ct2VarM != null) {
            x62 x62Var = ct2VarM.a;
            x62Var.getClass();
            y62.a();
            za1 za1VarB = y62.b();
            int iMin = Math.min(x62Var.q, Math.max(0, i));
            p62 p62VarE = za1VarB.e(x62Var);
            if (p62VarE != null) {
                p62VarE.f(iMin);
            }
        }
    }

    @Override // android.media.MediaRouter.VolumeCallback
    public final void onVolumeUpdateRequest(MediaRouter.RouteInfo routeInfo, int i) {
        p62 p62VarE;
        this.a.getClass();
        ct2 ct2VarM = zs2.m(routeInfo);
        if (ct2VarM != null) {
            x62 x62Var = ct2VarM.a;
            x62Var.getClass();
            y62.a();
            if (i == 0 || (p62VarE = y62.b().e(x62Var)) == null) {
                return;
            }
            p62VarE.i(i);
        }
    }
}
