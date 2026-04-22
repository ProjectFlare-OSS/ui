package defpackage;

import android.view.View;
import android.view.Window;
import com.tombayley.volumepanel.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h93 extends nv {
    @Override // defpackage.nv, android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            k85.E(window, false);
            window.setNavigationBarColor(0);
        }
        View viewFindViewById = findViewById(R.id.container);
        if (viewFindViewById != null) {
            viewFindViewById.setFitsSystemWindows(false);
            m23 m23Var = new m23(11);
            WeakHashMap weakHashMap = s94.a;
            j94.l(viewFindViewById, m23Var);
        }
        View viewFindViewById2 = findViewById(R.id.coordinator);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setFitsSystemWindows(false);
        }
    }
}
