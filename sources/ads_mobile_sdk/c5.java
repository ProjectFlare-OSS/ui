package ads_mobile_sdk;

import android.view.InputEvent;
import defpackage.fz4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c5 {
    public static final Object b = new Object();
    public static c5 c;
    public final f5 a;

    public c5(w50 w50Var) {
        this.a = w50Var.a();
    }

    public final void a(InputEvent inputEvent) {
        ev2 ev2Var = this.a.b;
        fz4 fz4Var = (fz4) ev2Var.f.get();
        if (fz4Var == null) {
            ev2Var.e.b(zg0.EVENT_ID_EARLY_INPUT_EVENT);
        } else {
            fz4Var.a(inputEvent);
        }
    }
}
