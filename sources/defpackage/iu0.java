package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.insets.ProtectionLayout;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class iu0 extends hu0 {
    @Override // defpackage.gu0, defpackage.eu0, defpackage.d55
    public void D(gw3 gw3Var, gw3 gw3Var2, Window window, View view, boolean z, boolean z2) {
        gw3Var.getClass();
        gw3Var2.getClass();
        window.getClass();
        view.getClass();
        k85.E(window, false);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if ((attributes.flags & 256) != 0 || attributes.width != -2 || attributes.height != -2) {
            window.setStatusBarColor(0);
            window.setNavigationBarColor(0);
            ViewGroup viewGroup = (ViewGroup) view;
            viewGroup.addView(new ProtectionLayout(viewGroup.getContext(), ei4.s(new s60(2, 0), new s60(1, 0), new s60(4, 0), new s60(8, 0))));
        }
        window.setNavigationBarContrastEnforced(true);
        gj2 gj2Var = new gj2(view);
        int i = Build.VERSION.SDK_INT;
        mk5 ze4Var = i >= 35 ? new ze4(window, gj2Var) : i >= 30 ? new ye4(window, gj2Var) : i >= 26 ? new we4(window, gj2Var) : new ve4(window, gj2Var);
        ze4Var.g0(!z);
        ze4Var.f0(!z2);
    }
}
