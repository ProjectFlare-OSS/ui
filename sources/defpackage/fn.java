package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fn implements ug2 {
    public static final fn a = new fn();
    public static final hz0 b;
    public static final hz0 c;
    public static final hz0 d;
    public static final hz0 e;

    static {
        pm pmVar = new pm(1);
        HashMap map = new HashMap();
        map.put(oy2.class, pmVar);
        b = new hz0("window", Collections.unmodifiableMap(new HashMap(map)));
        pm pmVar2 = new pm(2);
        HashMap map2 = new HashMap();
        map2.put(oy2.class, pmVar2);
        c = new hz0("logSourceMetrics", Collections.unmodifiableMap(new HashMap(map2)));
        pm pmVar3 = new pm(3);
        HashMap map3 = new HashMap();
        map3.put(oy2.class, pmVar3);
        d = new hz0("globalMetrics", Collections.unmodifiableMap(new HashMap(map3)));
        pm pmVar4 = new pm(4);
        HashMap map4 = new HashMap();
        map4.put(oy2.class, pmVar4);
        e = new hz0("appNamespace", Collections.unmodifiableMap(new HashMap(map4)));
    }

    @Override // defpackage.iw0
    public final void encode(Object obj, Object obj2) {
        f40 f40Var = (f40) obj;
        vg2 vg2Var = (vg2) obj2;
        vg2Var.a(b, f40Var.a);
        vg2Var.a(c, f40Var.b);
        vg2Var.a(d, f40Var.c);
        vg2Var.a(e, f40Var.d);
    }
}
