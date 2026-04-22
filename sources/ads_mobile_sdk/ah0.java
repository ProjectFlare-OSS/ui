package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ah0 extends LinkedHashMap {
    public final int a;
    public final Object b;
    public final List c;

    public ah0(int i, ArrayList arrayList) {
        gm2 gm2Var = gm2.EVICTION_REASON_OVERFLOW;
        this.a = i;
        this.b = gm2Var;
        this.c = arrayList;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        if (size() <= this.a) {
            return false;
        }
        this.c.add(new defpackage.gm2(this.b, entry.getValue()));
        return true;
    }
}
