package defpackage;

import android.graphics.Rect;
import android.view.autofill.AutofillManager;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dc extends nt1 implements g91 {
    public final /* synthetic */ ec i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc(ec ecVar, int i) {
        super(4);
        this.i = ecVar;
        this.j = i;
    }

    @Override // defpackage.g91
    public final Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        int iIntValue3 = ((Number) obj3).intValue();
        int iIntValue4 = ((Number) obj4).intValue();
        ec ecVar = this.i;
        gj2 gj2Var = ecVar.a;
        ((AutofillManager) gj2Var.a).notifyViewEntered(ecVar.c, this.j, new Rect(iIntValue, iIntValue2, iIntValue3, iIntValue4));
        return y44.a;
    }
}
