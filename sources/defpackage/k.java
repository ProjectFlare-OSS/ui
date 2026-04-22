package defpackage;

import android.content.DialogInterface;
import com.tombayley.volumepanel.app.ui.TransparentActivity;
import com.tombayley.volumepanel.app.ui.permissions.PermissionActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;

    public /* synthetic */ k(int i) {
        this.a = i;
    }

    private final void a(DialogInterface dialogInterface, int i) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.a) {
            case 0:
                dialogInterface.dismiss();
                break;
            case 1:
                dialogInterface.dismiss();
                break;
            case 2:
                break;
            case 3:
                dialogInterface.dismiss();
                break;
            case 4:
                dialogInterface.dismiss();
                break;
            case 5:
                dialogInterface.dismiss();
                break;
            case 6:
                dialogInterface.dismiss();
                break;
            case 7:
                dialogInterface.dismiss();
                break;
            case 8:
                dialogInterface.dismiss();
                break;
            case 9:
                dialogInterface.dismiss();
                break;
            case 10:
                int i2 = PermissionActivity.D;
                dialogInterface.dismiss();
                break;
            case 11:
                dialogInterface.dismiss();
                break;
            case 12:
                dialogInterface.dismiss();
                break;
            case 13:
                dialogInterface.dismiss();
                break;
            case 14:
                dialogInterface.dismiss();
                break;
            case 15:
                int i3 = TransparentActivity.A;
                dialogInterface.dismiss();
                break;
            default:
                int i4 = TransparentActivity.A;
                dialogInterface.dismiss();
                break;
        }
    }
}
