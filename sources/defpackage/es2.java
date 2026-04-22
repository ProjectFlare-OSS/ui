package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class es2 implements Iterator, zq1 {
    public final cs2 a;

    public es2(yr2 yr2Var) {
        d34[] d34VarArr = new d34[8];
        for (int i = 0; i < 8; i++) {
            d34VarArr[i] = new f34(this);
        }
        this.a = new cs2(yr2Var, d34VarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (Map.Entry) this.a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.a.remove();
    }
}
