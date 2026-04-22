package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class in implements ug2 {
    public static final in a = new in();
    public static final hz0 b;
    public static final hz0 c;

    static {
        pm pmVar = new pm(1);
        HashMap map = new HashMap();
        map.put(oy2.class, pmVar);
        b = new hz0("logSource", Collections.unmodifiableMap(new HashMap(map)));
        pm pmVar2 = new pm(2);
        HashMap map2 = new HashMap();
        map2.put(oy2.class, pmVar2);
        c = new hz0("logEventDropped", Collections.unmodifiableMap(new HashMap(map2)));
    }

    @Override // defpackage.iw0
    public final void encode(Object obj, Object obj2) {
        d02 d02Var = (d02) obj;
        vg2 vg2Var = (vg2) obj2;
        vg2Var.a(b, d02Var.a);
        vg2Var.a(c, d02Var.b);
    }
}
