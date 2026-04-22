package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qo0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ to0 a;

    public qo0(to0 to0Var) {
        this.a = to0Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        to0 to0Var = this.a;
        Dialog dialog = to0Var.g0;
        if (dialog != null) {
            to0Var.onDismiss(dialog);
        }
    }
}
