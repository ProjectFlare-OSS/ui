package ads_mobile_sdk;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.SystemClock;
import defpackage.as4;
import defpackage.mk5;
import defpackage.sp3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yt1 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ eu1 a;

    public yt1(eu1 eu1Var) {
        this.a = eu1Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        network.getClass();
        int i = defpackage.es0.d;
        this.a.c.getClass();
        long jH = as4.H(SystemClock.elapsedRealtime(), defpackage.gs0.MILLISECONDS);
        sp3 sp3Var = fp0.a;
        fp0.a(new st1(jH, network));
        eu1 eu1Var = this.a;
        defpackage.kf0 kf0Var = eu1Var.b;
        tt1 tt1Var = new tt1(eu1Var, jH, network, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(tt1Var, null), 2);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        network.getClass();
        networkCapabilities.getClass();
        int i = defpackage.es0.d;
        this.a.c.getClass();
        long jH = as4.H(SystemClock.elapsedRealtime(), defpackage.gs0.MILLISECONDS);
        sp3 sp3Var = fp0.a;
        fp0.a(new ut1(jH, network, networkCapabilities));
        eu1 eu1Var = this.a;
        defpackage.kf0 kf0Var = eu1Var.b;
        vt1 vt1Var = new vt1(eu1Var, jH, network, networkCapabilities, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(vt1Var, null), 2);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        network.getClass();
        int i = defpackage.es0.d;
        this.a.c.getClass();
        long jH = as4.H(SystemClock.elapsedRealtime(), defpackage.gs0.MILLISECONDS);
        sp3 sp3Var = fp0.a;
        fp0.a(new wt1(jH, network));
        eu1 eu1Var = this.a;
        defpackage.kf0 kf0Var = eu1Var.b;
        xt1 xt1Var = new xt1(eu1Var, jH, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(xt1Var, null), 2);
    }
}
