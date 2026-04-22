package ads_mobile_sdk;

import defpackage.tp4;
import defpackage.yo4;
import java.util.AbstractList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l41 extends AbstractList {
    public final yo4 a;
    public final tp4 b;

    public l41(yo4 yo4Var, tp4 tp4Var) {
        this.a = yo4Var;
        this.b = tp4Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        tp4 tp4Var = this.b;
        g41 g41Var = (g41) this.a;
        g41Var.d(i);
        return tp4Var.a(g41Var.b[i]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return ((g41) this.a).c;
    }
}
