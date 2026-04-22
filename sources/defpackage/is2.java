package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class is2 extends g0 {
    public final as2 a;

    public is2(as2 as2Var) {
        this.a = as2Var;
    }

    @Override // defpackage.g0
    public final int a() {
        as2 as2Var = this.a;
        as2Var.getClass();
        return as2Var.b;
    }

    @Override // defpackage.g0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.a.containsValue(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        c34 c34Var = this.a.a;
        d34[] d34VarArr = new d34[8];
        for (int i = 0; i < 8; i++) {
            d34VarArr[i] = new e34(2);
        }
        return new hs2(c34Var, d34VarArr);
    }
}
