package ads_mobile_sdk;

import android.view.View;
import defpackage.q81;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uf1 extends defpackage.nt1 implements q81 {
    public final /* synthetic */ ag1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf1(ag1 ag1Var) {
        super(1);
        this.a = ag1Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        View view = (View) obj;
        view.getClass();
        ag1 ag1Var = this.a;
        ag1Var.getClass();
        ag1Var.b = view;
        return y44.a;
    }
}
