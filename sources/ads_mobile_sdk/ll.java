package ads_mobile_sdk;

import defpackage.q81;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ll extends defpackage.nt1 implements q81 {
    public static final ll a = new ll();

    public ll() {
        super(1);
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        defpackage.xp1 xp1Var = (defpackage.xp1) obj;
        xp1Var.getClass();
        Iterable iterable = (Iterable) vl.g.invoke(xp1Var);
        ArrayList arrayList = new ArrayList(defpackage.m50.E(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        return arrayList;
    }
}
