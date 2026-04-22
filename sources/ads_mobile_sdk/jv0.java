package ads_mobile_sdk;

import defpackage.q81;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jv0 extends defpackage.nt1 implements q81 {
    public final /* synthetic */ defpackage.wy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv0(defpackage.wy wyVar) {
        super(1);
        this.a = wyVar;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        ((defpackage.q13) this.a).cancel();
        return y44.a;
    }
}
