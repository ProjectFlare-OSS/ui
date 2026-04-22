package ads_mobile_sdk;

import defpackage.ki4;
import defpackage.q81;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c50 extends defpackage.nt1 implements q81 {
    public final /* synthetic */ d50 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c50(d50 d50Var) {
        super(1);
        this.a = d50Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        y44 y44Var;
        if (obj != null) {
            ki4.p();
            return null;
        }
        synchronized (this.a.b.h()) {
            y44Var = y44.a;
        }
        return y44Var;
    }
}
