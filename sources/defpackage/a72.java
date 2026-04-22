package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a72 extends MediaRouter.Callback {
    public final zs2 a;

    public a72(zs2 zs2Var) {
        this.a = zs2Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        zs2 zs2Var = this.a;
        if (zs2Var.h(routeInfo)) {
            zs2Var.q();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        zs2 zs2Var = this.a;
        zs2Var.getClass();
        if (zs2.m(routeInfo) != null || (i = zs2Var.i(routeInfo)) < 0) {
            return;
        }
        zs2Var.r((bt2) zs2Var.q.get(i));
        zs2Var.q();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        zs2 zs2Var = this.a;
        int i = zs2Var.i(routeInfo);
        if (i >= 0) {
            bt2 bt2Var = (bt2) zs2Var.q.get(i);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != bt2Var.c.a.getInt("presentationDisplayId", -1)) {
                l62 l62Var = bt2Var.c;
                new ArrayList();
                new ArrayList();
                new HashSet();
                if (l62Var == null) {
                    xw.l("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(l62Var.a);
                ArrayList arrayListC = l62Var.c();
                ArrayList arrayListB = l62Var.b();
                HashSet hashSetA = l62Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(arrayListB));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(arrayListC));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(hashSetA));
                bt2Var.c = new l62(bundle);
                zs2Var.q();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        zs2 zs2Var = this.a;
        zs2Var.getClass();
        if (zs2.m(routeInfo) != null || (i = zs2Var.i(routeInfo)) < 0) {
            return;
        }
        zs2Var.q.remove(i);
        zs2Var.q();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        x62 x62VarA;
        zs2 zs2Var = this.a;
        if (routeInfo != zs2Var.j.getSelectedRoute(8388611)) {
            return;
        }
        ct2 ct2VarM = zs2.m(routeInfo);
        if (ct2VarM != null) {
            x62 x62Var = ct2VarM.a;
            x62Var.getClass();
            y62.a();
            y62.b().g(x62Var, 3, false);
            return;
        }
        int i2 = zs2Var.i(routeInfo);
        if (i2 >= 0) {
            bt2 bt2Var = (bt2) zs2Var.q.get(i2);
            za1 za1Var = zs2Var.i;
            String str = bt2Var.b;
            za1Var.a.removeMessages(262);
            w62 w62VarD = za1Var.d(za1Var.q);
            if (w62VarD == null || (x62VarA = w62VarD.a(str)) == null) {
                return;
            }
            y62.a();
            y62.b().g(x62VarA, 3, false);
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUngrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUnselected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteVolumeChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        zs2 zs2Var = this.a;
        zs2Var.getClass();
        if (zs2.m(routeInfo) != null || (i = zs2Var.i(routeInfo)) < 0) {
            return;
        }
        bt2 bt2Var = (bt2) zs2Var.q.get(i);
        int volume = routeInfo.getVolume();
        if (volume != bt2Var.c.a.getInt("volume")) {
            l62 l62Var = bt2Var.c;
            new ArrayList();
            new ArrayList();
            new HashSet();
            if (l62Var == null) {
                xw.l("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(l62Var.a);
            ArrayList arrayListC = l62Var.c();
            ArrayList arrayListB = l62Var.b();
            HashSet hashSetA = l62Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(arrayListB));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(arrayListC));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(hashSetA));
            bt2Var.c = new l62(bundle);
            zs2Var.q();
        }
    }
}
