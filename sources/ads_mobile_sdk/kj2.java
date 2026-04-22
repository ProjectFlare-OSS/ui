package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.mp4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kj2 implements hw4 {
    public final cw4 a;
    public final cw4 b;

    public kj2(ad0 ad0Var, hw4 hw4Var) {
        this.a = ad0Var;
        this.b = hw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        defpackage.kf0 kf0Var = (defpackage.kf0) this.a.get();
        Map map = (Map) this.b.get();
        kf0Var.getClass();
        map.getClass();
        return new mp4(kf0Var, map);
    }
}
