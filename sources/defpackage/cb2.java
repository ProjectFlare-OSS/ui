package defpackage;

import android.content.DialogInterface;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cb2 implements DialogInterface.OnMultiChoiceClickListener {
    public final /* synthetic */ db2 a;

    public cb2(db2 db2Var) {
        this.a = db2Var;
    }

    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
    public final void onClick(DialogInterface dialogInterface, int i, boolean z) {
        db2 db2Var = this.a;
        HashSet hashSet = db2Var.t0;
        boolean z2 = db2Var.u0;
        if (z) {
            db2Var.u0 = hashSet.add(db2Var.w0[i].toString()) | z2;
        } else {
            db2Var.u0 = hashSet.remove(db2Var.w0[i].toString()) | z2;
        }
    }
}
