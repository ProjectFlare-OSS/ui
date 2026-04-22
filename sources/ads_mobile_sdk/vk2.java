package ads_mobile_sdk;

import android.view.View;
import defpackage.q81;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vk2 extends defpackage.nt1 implements q81 {
    public final /* synthetic */ bl2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk2(bl2 bl2Var) {
        super(1);
        this.a = bl2Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        View view = (View) obj;
        view.getClass();
        bl2 bl2Var = this.a;
        bl2Var.getClass();
        bl2Var.c = view;
        return y44.a;
    }
}
