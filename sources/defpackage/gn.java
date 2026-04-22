package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gn implements ug2 {
    public static final gn a = new gn();
    public static final hz0 b;

    static {
        pm pmVar = new pm(1);
        HashMap map = new HashMap();
        map.put(oy2.class, pmVar);
        b = new hz0("storageMetrics", Collections.unmodifiableMap(new HashMap(map)));
    }

    @Override // defpackage.iw0
    public final void encode(Object obj, Object obj2) {
        ((vg2) obj2).a(b, ((ab1) obj).a);
    }
}
