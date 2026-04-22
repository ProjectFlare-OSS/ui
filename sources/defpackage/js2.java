package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class js2 extends p2 implements Set, Collection, zq1 {
    public static final js2 d;
    public final Object a;
    public final Object b;
    public final as2 c;

    static {
        tx txVar = tx.s;
        d = new js2(txVar, txVar, as2.c);
    }

    public js2(Object obj, Object obj2, as2 as2Var) {
        this.a = obj;
        this.b = obj2;
        this.c = as2Var;
    }

    @Override // defpackage.g0
    public final int a() {
        return this.c.b;
    }

    @Override // defpackage.g0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.c.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new na1(this.a, this.c);
    }
}
