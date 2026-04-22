package ads_mobile_sdk;

import defpackage.ko4;
import defpackage.ry4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z3 implements ry4 {
    public final Map a;

    public z3(Map map) {
        map.getClass();
        this.a = map;
    }

    @Override // defpackage.ry4
    public final ko4 a(String str) {
        str.getClass();
        return (ko4) this.a.get(str);
    }
}
