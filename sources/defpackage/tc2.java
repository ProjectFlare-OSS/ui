package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tc2 implements List, ar1 {
    public final wc2 a;

    public tc2(wc2 wc2Var) {
        this.a = wc2Var;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.a.b(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        wc2 wc2Var = this.a;
        return wc2Var.e(wc2Var.c, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.a.g();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.a.h(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.a.h(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        xc2.a(i, this);
        return this.a.a[i];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.a.j(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.a.c == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new vc2(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        wc2 wc2Var = this.a;
        Object[] objArr = wc2Var.a;
        for (int i = wc2Var.c - 1; i >= 0; i--) {
            if (um1.d(obj, objArr[i])) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new vc2(0, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        xc2.a(i, this);
        return this.a.l(i);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        wc2 wc2Var = this.a;
        int i = wc2Var.c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            wc2Var.k(it.next());
        }
        return i != wc2Var.c;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        wc2 wc2Var = this.a;
        int i = wc2Var.c;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!collection.contains(wc2Var.a[i2])) {
                wc2Var.l(i2);
            }
        }
        return i != wc2Var.c;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        xc2.a(i, this);
        Object[] objArr = this.a.a;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.a.c;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        xc2.b(this, i, i2);
        return new uc2(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return qg0.O(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return qg0.P(this, objArr);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        this.a.a(i, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new vc2(i, this);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return this.a.e(i, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.a.k(obj);
    }
}
