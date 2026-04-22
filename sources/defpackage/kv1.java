package defpackage;

import android.content.DialogInterface;
import com.tombayley.volumepanel.app.ui.permissions.PermissionActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kv1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int a = 1;

    public /* synthetic */ kv1() {
    }

    private final void a(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.a) {
            case 0:
                break;
            default:
                int i = PermissionActivity.D;
                dialogInterface.dismiss();
                break;
        }
    }

    public /* synthetic */ kv1(ov1 ov1Var) {
    }
}
