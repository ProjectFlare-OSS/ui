package defpackage;

import ads_mobile_sdk.cc0;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ek4 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ cc0 b;

    public /* synthetic */ ek4(cc0 cc0Var, int i) {
        this.a = i;
        this.b = cc0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.a;
        cc0 cc0Var = this.b;
        switch (i2) {
            case 0:
                cc0.c(cc0Var, dialogInterface, i);
                break;
            case 1:
                cc0.b(cc0Var, dialogInterface, i);
                break;
            case 2:
                cc0.d(cc0Var, dialogInterface, i);
                break;
            default:
                cc0.a(cc0Var, dialogInterface, i);
                break;
        }
    }
}
