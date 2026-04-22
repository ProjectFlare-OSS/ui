package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class df2 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ ef2 a;

    public df2(ef2 ef2Var) {
        this.a = ef2Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        g02.e().b(ef2.i, "Network capabilities changed: " + networkCapabilities, new Throwable[0]);
        ef2 ef2Var = this.a;
        ef2Var.c(ef2Var.f());
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        g02.e().b(ef2.i, "Network connection lost", new Throwable[0]);
        ef2 ef2Var = this.a;
        ef2Var.c(ef2Var.f());
    }
}
