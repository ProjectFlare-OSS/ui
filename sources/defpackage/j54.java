package defpackage;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j54 extends AbstractList implements qu1, RandomAccess {
    public final ou1 a;

    public j54(ou1 ou1Var) {
        this.a = ou1Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        i54 i54Var = new i54();
        i54Var.b = this.a.iterator();
        return i54Var;
    }

    @Override // defpackage.qu1
    public final List l() {
        return Collections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        h54 h54Var = new h54();
        h54Var.a = this.a.listIterator(i);
        return h54Var;
    }

    @Override // defpackage.qu1
    public final void m(iy iyVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // defpackage.qu1
    public final qu1 x() {
        return this;
    }
}
