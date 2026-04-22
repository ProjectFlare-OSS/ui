package defpackage;

import android.app.Dialog;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ti extends to0 {
    @Override // defpackage.to0
    public Dialog e0(Bundle bundle) {
        return new si(q(), d0());
    }

    @Override // defpackage.to0
    public final void f0(Dialog dialog, int i) {
        if (!(dialog instanceof si)) {
            super.f0(dialog, i);
            return;
        }
        si siVar = (si) dialog;
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        siVar.d().g(1);
    }
}
