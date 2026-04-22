package ads_mobile_sdk;

import defpackage.zi4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s6 implements zi4 {
    public final Set a;

    public s6(Set set) {
        set.getClass();
        this.a = set;
    }

    @Override // defpackage.zi4
    public final oq0 a() {
        return oq0.AD_TYPE;
    }

    @Override // defpackage.zi4
    public final Object c(defpackage.ee0 ee0Var) {
        Set set = this.a;
        ArrayList arrayList = new ArrayList(defpackage.m50.E(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((rh2) it.next()).a);
        }
        return new op0(new r6(arrayList));
    }
}
