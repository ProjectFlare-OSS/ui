package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b91 implements hw4 {
    public final cw4 a;

    public b91(cw4 cw4Var) {
        this.a = cw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        th thVar = (th) this.a.get();
        thVar.getClass();
        return Integer.valueOf(thVar.d.incrementAndGet());
    }
}
