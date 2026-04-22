package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.lu4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dr1 implements hw4 {
    public final cw4 a;

    public dr1(we1 we1Var) {
        this.a = we1Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        Map map = (Map) this.a.get();
        map.getClass();
        return new lu4(map);
    }
}
