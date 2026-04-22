package defpackage;

import ads_mobile_sdk.cc0;
import android.content.DialogInterface;
import android.os.Handler;
import com.tombayley.volumepanel.app.ui.TransparentActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                l24 l24Var = (l24) ((q7) obj).f;
                if (l24Var != null) {
                    TransparentActivity transparentActivity = l24Var.a;
                    int i2 = TransparentActivity.A;
                    transparentActivity.finish();
                }
                break;
            case 1:
                ((ma) obj).run();
                break;
            case 2:
                ((Handler) ((o14) obj).e).removeCallbacksAndMessages(null);
                break;
            case 3:
                ((d5) obj).run();
                break;
            case 4:
                int i3 = TransparentActivity.A;
                ((TransparentActivity) obj).finish();
                break;
            default:
                cc0.b((cc0) obj, dialogInterface);
                break;
        }
    }
}
