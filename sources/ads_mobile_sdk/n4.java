package ads_mobile_sdk;

import android.view.View;
import android.webkit.WebView;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n4 extends qh {
    public static final n4 d = new n4();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ads_mobile_sdk.qh
    public final void a(boolean z) {
        Iterator it = Collections.unmodifiableCollection(s4.c.a).iterator();
        while (it.hasNext()) {
            t4 t4Var = ((r4) it.next()).d;
            if (t4Var.b.get() != 0) {
                kx1.a.a((WebView) t4Var.b.get(), "setState", z ? "foregrounded" : "backgrounded", t4Var.a);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ads_mobile_sdk.qh
    public final boolean a() {
        Iterator it = Collections.unmodifiableCollection(s4.c.b).iterator();
        while (it.hasNext()) {
            View view = (View) ((r4) it.next()).c.get();
            if (view != null && view.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
