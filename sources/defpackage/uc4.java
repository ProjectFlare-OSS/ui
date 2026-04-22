package defpackage;

import android.os.Build;
import android.util.Log;
import android.webkit.WebSettings;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uc4 {
    public static void a(WebSettings webSettings, int i) {
        vm2 vc4Var;
        mh mhVar = ed4.c;
        if (mhVar.a()) {
            webSettings.setForceDark(i);
            return;
        }
        if (!mhVar.b()) {
            throw ed4.a();
        }
        try {
            vc4Var = new vm2(22, (WebSettingsBoundaryInterface) ow.i(WebSettingsBoundaryInterface.class, ((WebkitToCompatConverterBoundaryInterface) fd4.a.b).convertSettings(webSettings)));
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                throw e;
            }
            Log.e("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e);
            vc4Var = new vc4(22, null);
        }
        vc4Var.x(i);
    }
}
