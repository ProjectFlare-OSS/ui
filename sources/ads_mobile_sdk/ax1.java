package ads_mobile_sdk;

import android.view.View;
import defpackage.xq4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ax1 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ xq4 a;
    public final /* synthetic */ View b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax1(xq4 xq4Var, View view) {
        super(0);
        this.a = xq4Var;
        this.b = view;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        this.a.a(this.b);
        return y44.a;
    }
}
