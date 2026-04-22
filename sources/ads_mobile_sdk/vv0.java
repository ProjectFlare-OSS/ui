package ads_mobile_sdk;

import defpackage.pk4;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vv0 {
    public String b;
    public wh2 d;
    public String e;
    public int a = -1;
    public Map c = new LinkedHashMap();

    public final vv0 a(Map map) {
        LinkedHashMap linkedHashMap;
        if (map != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new defpackage.gm2((String) entry.getKey(), defpackage.l50.T((List) entry.getValue(), ", ", null, null, 0, null, 62)));
            }
            linkedHashMap = new LinkedHashMap(defpackage.y32.O(arrayList));
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        this.c = linkedHashMap;
        return this;
    }

    public final wv0 a() {
        int i = this.a;
        if (i >= 0) {
            return new wv0(i, this.b, this.c, this.d, this.e, 0);
        }
        throw new IllegalStateException(pk4.k(i, "Invalid status code: ").toString());
    }
}
