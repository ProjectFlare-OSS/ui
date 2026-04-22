package ads_mobile_sdk;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y63 extends u63 implements Set {
    public final Set b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y63(Set set) {
        super(set);
        set.getClass();
        this.b = set;
    }

    @Override // ads_mobile_sdk.u63, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        return this.a.contains((Map.Entry) obj);
    }

    @Override // ads_mobile_sdk.u63, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new x63(this.b.iterator());
    }
}
