package defpackage;

import android.app.Dialog;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ov extends ti {
    @Override // defpackage.ti, defpackage.to0
    public Dialog e0(Bundle bundle) {
        return new nv(q(), d0());
    }

    public final void h0() {
        Dialog dialog = this.g0;
        if (dialog instanceof nv) {
            nv nvVar = (nv) dialog;
            if (nvVar.g == null) {
                nvVar.f();
            }
            boolean z = nvVar.g.J;
        }
        c0(false, false);
    }
}
