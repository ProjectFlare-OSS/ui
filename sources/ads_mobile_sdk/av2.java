package ads_mobile_sdk;

import defpackage.dm;
import defpackage.fz4;
import defpackage.wx4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class av2 implements dm {
    public final /* synthetic */ bv2 a;

    public av2(bv2 bv2Var) {
        this.a = bv2Var;
    }

    @Override // defpackage.dm
    public final defpackage.my1 apply(Object obj) {
        fz4 fz4Var = (fz4) obj;
        if (fz4Var != null) {
            return wx4.G(fz4Var);
        }
        this.a.e.b(zg0.EVENT_ID_INIT_FALLBACK_TO_DEFAULT_COLLECTOR);
        bv2 bv2Var = this.a;
        return bv2Var.a(bv2Var.f);
    }
}
