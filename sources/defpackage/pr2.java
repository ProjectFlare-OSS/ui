package defpackage;

import android.content.DialogInterface;
import com.tombayley.volumepanel.app.ui.permissions.PermissionActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pr2 implements DialogInterface.OnCancelListener {
    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i = PermissionActivity.D;
        dialogInterface.dismiss();
    }
}
