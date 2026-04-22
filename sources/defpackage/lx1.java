package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lx1 extends z1 implements RandomAccess, Serializable {
    public Object[] a;
    public final int b;
    public int c;
    public final lx1 d;
    public final mx1 e;

    public lx1(Object[] objArr, int i, int i2, lx1 lx1Var, mx1 mx1Var) {
        objArr.getClass();
        mx1Var.getClass();
        this.a = objArr;
        this.b = i;
        this.c = i2;
        this.d = lx1Var;
        this.e = mx1Var;
        ((AbstractList) this).modCount = ((AbstractList) mx1Var).modCount;
    }

    @Override // defpackage.z1
    public final int a() {
        o();
        return this.c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        p();
        o();
        int i2 = this.c;
        if (i < 0 || i > i2) {
            ki4.o(pk4.j(i, i2, "index: ", ", size: "));
        } else {
            k(this.b + i, obj);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        p();
        o();
        int i2 = this.c;
        if (i < 0 || i > i2) {
            ki4.o(pk4.j(i, i2, "index: ", ", size: "));
            return false;
        }
        int size = collection.size();
        d(this.b + i, collection, size);
        return size > 0;
    }

    @Override // defpackage.z1
    public final Object b(int i) {
        p();
        o();
        int i2 = this.c;
        if (i >= 0 && i < i2) {
            return q(this.b + i);
        }
        ki4.o(pk4.j(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        p();
        o();
        r(this.b, this.c);
    }

    public final void d(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        mx1 mx1Var = this.e;
        lx1 lx1Var = this.d;
        if (lx1Var != null) {
            lx1Var.d(i, collection, i2);
        } else {
            mx1 mx1Var2 = mx1.d;
            mx1Var.d(i, collection, i2);
        }
        this.a = mx1Var.a;
        this.c += i2;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        o();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.a;
            int i = this.c;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (um1.d(objArr[this.b + i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        o();
        int i2 = this.c;
        if (i >= 0 && i < i2) {
            return this.a[this.b + i];
        }
        ki4.o(pk4.j(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        o();
        Object[] objArr = this.a;
        int i = this.c;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[this.b + i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        o();
        for (int i = 0; i < this.c; i++) {
            if (um1.d(this.a[this.b + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        o();
        return this.c == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void k(int i, Object obj) {
        ((AbstractList) this).modCount++;
        mx1 mx1Var = this.e;
        lx1 lx1Var = this.d;
        if (lx1Var != null) {
            lx1Var.k(i, obj);
        } else {
            mx1 mx1Var2 = mx1.d;
            mx1Var.k(i, obj);
        }
        this.a = mx1Var.a;
        this.c++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        o();
        for (int i = this.c - 1; i >= 0; i--) {
            if (um1.d(this.a[this.b + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        o();
        int i2 = this.c;
        if (i >= 0 && i <= i2) {
            return new ff1(this, i);
        }
        ki4.o(pk4.j(i, i2, "index: ", ", size: "));
        return null;
    }

    public final void o() {
        if (((AbstractList) this.e).modCount == ((AbstractList) this).modCount) {
            return;
        }
        y2.c();
    }

    public final void p() {
        if (this.e.c) {
            ki4.r();
        }
    }

    public final Object q(int i) {
        Object objQ;
        ((AbstractList) this).modCount++;
        lx1 lx1Var = this.d;
        if (lx1Var != null) {
            objQ = lx1Var.q(i);
        } else {
            mx1 mx1Var = mx1.d;
            objQ = this.e.q(i);
        }
        this.c--;
        return objQ;
    }

    public final void r(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        lx1 lx1Var = this.d;
        if (lx1Var != null) {
            lx1Var.r(i, i2);
        } else {
            mx1 mx1Var = mx1.d;
            this.e.r(i, i2);
        }
        this.c -= i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        p();
        o();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            b(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        p();
        o();
        return s(this.b, this.c, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        p();
        o();
        return s(this.b, this.c, collection, true) > 0;
    }

    public final int s(int i, int i2, Collection collection, boolean z) {
        int iS;
        lx1 lx1Var = this.d;
        if (lx1Var != null) {
            iS = lx1Var.s(i, i2, collection, z);
        } else {
            mx1 mx1Var = mx1.d;
            iS = this.e.s(i, i2, collection, z);
        }
        if (iS > 0) {
            ((AbstractList) this).modCount++;
        }
        this.c -= iS;
        return iS;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        p();
        o();
        int i2 = this.c;
        if (i < 0 || i >= i2) {
            ki4.o(pk4.j(i, i2, "index: ", ", size: "));
            return null;
        }
        Object[] objArr = this.a;
        int i3 = this.b;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        qg0.m(i, i2, this.c);
        return new lx1(this.a, this.b + i, i2 - i, this, this.e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        o();
        int length = objArr.length;
        int i = this.c;
        Object[] objArr2 = this.a;
        int i2 = this.b;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, i2, i + i2, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        bm.X(0, i2, i + i2, objArr2, objArr);
        int i3 = this.c;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        o();
        return ei4.d(this.a, this.b, this.c, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        p();
        o();
        k(this.b + this.c, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        o();
        Object[] objArr = this.a;
        int i = this.c;
        int i2 = this.b;
        return bm.c0(objArr, i2, i + i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        p();
        o();
        int size = collection.size();
        d(this.b + this.c, collection, size);
        return size > 0;
    }
}
