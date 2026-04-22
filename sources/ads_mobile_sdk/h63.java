package ads_mobile_sdk;

import defpackage.bp4;
import defpackage.cw4;
import defpackage.hw4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h63 implements hw4 {
    public final cw4 a;

    public h63(we1 we1Var) {
        this.a = we1Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        Map map = (Map) this.a.get();
        map.getClass();
        return new bp4(map);
    }
}
