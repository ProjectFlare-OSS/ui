package ads_mobile_sdk;

import defpackage.cw4;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class we1 extends e {
    public static final e41 b = e41.a(Collections.EMPTY_MAP);

    public we1(LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
    }

    @Override // defpackage.nv4
    public final Object get() {
        int size = this.a.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(size < 3 ? size + 1 : size < 1073741824 ? (int) ((size / 0.75f) + 1.0f) : Integer.MAX_VALUE);
        for (Map.Entry entry : this.a.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((cw4) entry.getValue()).get());
        }
        return Collections.unmodifiableMap(linkedHashMap);
    }
}
