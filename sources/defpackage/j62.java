package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j62 extends MediaRouter2$TransferCallback {
    public final /* synthetic */ k62 a;

    public j62(k62 k62Var) {
        this.a = k62Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        k62 k62Var = this.a;
        k62Var.r = null;
        p62 p62Var = (p62) k62Var.k.remove(routingController);
        if (p62Var == null) {
            Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
            return;
        }
        za1 za1Var = (za1) k62Var.j.b;
        if (p62Var != za1Var.d) {
            int i = za1.A;
            return;
        }
        x62 x62VarC = za1Var.c();
        x62 x62Var = za1Var.c;
        if (x62Var == null) {
            xw.p("There is no currently selected route.  The media router has not yet been fully initialized.");
        } else if (x62Var != x62VarC) {
            za1Var.h(x62VarC, 2, true);
        }
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        k62 k62Var = this.a;
        x62 x62Var = null;
        k62Var.r = null;
        k62Var.k.remove(routingController);
        if (routingController2 == k62Var.i.getSystemController()) {
            za1 za1Var = (za1) k62Var.j.b;
            x62 x62VarC = za1Var.c();
            x62 x62Var2 = za1Var.c;
            if (x62Var2 == null) {
                xw.p("There is no currently selected route.  The media router has not yet been fully initialized.");
                return;
            } else {
                if (x62Var2 != x62VarC) {
                    za1Var.h(x62VarC, 3, true);
                    return;
                }
                return;
            }
        }
        List selectedRoutes = routingController2.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "Selected routes are empty. This shouldn't happen.");
            return;
        }
        int i = 0;
        String id = m3.c(selectedRoutes.get(0)).getId();
        k62Var.k.put(routingController2, new g62(routingController2, id));
        za1 za1Var2 = (za1) k62Var.j.b;
        ArrayList arrayList = za1Var2.h;
        int size = arrayList.size();
        while (true) {
            if (i >= size) {
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            x62 x62Var3 = (x62) obj;
            if (x62Var3.a() == za1Var2.p && TextUtils.equals(id, x62Var3.b)) {
                x62Var = x62Var3;
                break;
            }
        }
        if (x62Var == null) {
            Log.w("AxMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            za1Var2.h(x62Var, 3, true);
        }
        k62Var.i(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        this.a.r = null;
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
