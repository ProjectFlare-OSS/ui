package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hn implements ug2 {
    public static final hn a = new hn();
    public static final hz0 b;
    public static final hz0 c;

    static {
        pm pmVar = new pm(1);
        HashMap map = new HashMap();
        map.put(oy2.class, pmVar);
        b = new hz0("eventsDroppedCount", Collections.unmodifiableMap(new HashMap(map)));
        pm pmVar2 = new pm(3);
        HashMap map2 = new HashMap();
        map2.put(oy2.class, pmVar2);
        c = new hz0("reason", Collections.unmodifiableMap(new HashMap(map2)));
    }

    @Override // defpackage.iw0
    public final void encode(Object obj, Object obj2) {
        b02 b02Var = (b02) obj;
        vg2 vg2Var = (vg2) obj2;
        vg2Var.g(b, b02Var.a);
        vg2Var.a(c, b02Var.b);
    }
}
