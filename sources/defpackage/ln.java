package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ln implements ug2 {
    public static final ln a = new ln();
    public static final hz0 b;
    public static final hz0 c;

    static {
        pm pmVar = new pm(1);
        HashMap map = new HashMap();
        map.put(oy2.class, pmVar);
        b = new hz0("startMs", Collections.unmodifiableMap(new HashMap(map)));
        pm pmVar2 = new pm(2);
        HashMap map2 = new HashMap();
        map2.put(oy2.class, pmVar2);
        c = new hz0("endMs", Collections.unmodifiableMap(new HashMap(map2)));
    }

    @Override // defpackage.iw0
    public final void encode(Object obj, Object obj2) {
        f04 f04Var = (f04) obj;
        vg2 vg2Var = (vg2) obj2;
        vg2Var.g(b, f04Var.a);
        vg2Var.g(c, f04Var.b);
    }
}
