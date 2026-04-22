package defpackage;

import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j60 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ to0 b;

    public /* synthetic */ j60(to0 to0Var, int i) {
        this.a = i;
        this.b = to0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.a;
        to0 to0Var = this.b;
        switch (i2) {
            case 0:
                o60 o60Var = (o60) to0Var;
                o60.h0(o60Var, o60Var.o0);
                break;
            default:
                jy1 jy1Var = (jy1) to0Var;
                jy1Var.t0 = i;
                jy1Var.s0 = -1;
                dialogInterface.dismiss();
                break;
        }
    }
}
