package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c2 extends s1 {
    public abstract c2 b(int i, Object obj);

    public abstract c2 c(Object obj);

    @Override // defpackage.g0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.g0, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public c2 d(Collection collection) {
        ls2 ls2VarK = k();
        ls2VarK.addAll(collection);
        return ls2VarK.c();
    }

    @Override // defpackage.s1, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public abstract ls2 k();

    @Override // defpackage.s1, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public abstract c2 o(b2 b2Var);

    public abstract c2 p(int i);

    public abstract c2 q(int i, Object obj);

    @Override // defpackage.s1, java.util.List
    public final List subList(int i, int i2) {
        return new pj1(this, i, i2);
    }
}
