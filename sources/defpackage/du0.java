package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class du0 extends d55 {
    @Override // defpackage.d55
    public void D(gw3 gw3Var, gw3 gw3Var2, Window window, View view, boolean z, boolean z2) {
        gw3Var.getClass();
        gw3Var2.getClass();
        window.getClass();
        view.getClass();
        k85.E(window, false);
        window.setStatusBarColor(z ? gw3Var.b : gw3Var.a);
        window.setNavigationBarColor(gw3Var2.b);
        gj2 gj2Var = new gj2(view);
        int i = Build.VERSION.SDK_INT;
        (i >= 35 ? new ze4(window, gj2Var) : i >= 30 ? new ye4(window, gj2Var) : i >= 26 ? new we4(window, gj2Var) : new ve4(window, gj2Var)).g0(!z);
    }
}
