package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yt3 implements List, ar1 {
    public final oo3 a;
    public final int b;
    public int c;
    public int d;

    public yt3(oo3 oo3Var, int i, int i2) {
        this.a = oo3Var;
        this.b = i;
        this.c = sg0.E(oo3Var);
        this.d = i2 - i;
    }

    public final void a() {
        if (sg0.E(this.a) == this.c) {
            return;
        }
        y2.c();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        a();
        int i = this.b + this.d;
        oo3 oo3Var = this.a;
        oo3Var.add(i, obj);
        this.d++;
        this.c = sg0.E(oo3Var);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        a();
        int i2 = i + this.b;
        oo3 oo3Var = this.a;
        boolean zAddAll = oo3Var.addAll(i2, collection);
        if (zAddAll) {
            this.d = collection.size() + this.d;
            this.c = sg0.E(oo3Var);
        }
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.d > 0) {
            a();
            int i = this.d;
            int i2 = this.b;
            oo3 oo3Var = this.a;
            oo3Var.F(i2, i + i2);
            this.d = 0;
            this.c = sg0.E(oo3Var);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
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

    @Override // java.util.List
    public final Object get(int i) {
        a();
        sg0.e(i, this.d);
        return this.a.get(this.b + i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int iNextInt;
        a();
        int i = this.d;
        int i2 = this.b;
        Iterator it = ll0.Q(i2, i + i2).iterator();
        do {
            xl1 xl1Var = (xl1) it;
            if (!xl1Var.c) {
                return -1;
            }
            iNextInt = xl1Var.nextInt();
        } while (!um1.d(obj, this.a.get(iNextInt)));
        return iNextInt - i2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.d == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        a();
        int i = this.d;
        int i2 = this.b;
        for (int i3 = (i + i2) - 1; i3 >= i2; i3--) {
            if (um1.d(obj, this.a.get(i3))) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        a();
        t33 t33Var = new t33();
        t33Var.a = i - 1;
        return new v73(t33Var, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        a();
        int i2 = this.b + i;
        oo3 oo3Var = this.a;
        Object objRemove = oo3Var.remove(i2);
        this.d--;
        this.c = sg0.E(oo3Var);
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i;
        c2 c2Var;
        zn3 zn3VarJ;
        boolean zH;
        a();
        oo3 oo3Var = this.a;
        int i2 = this.b;
        int i3 = this.d + i2;
        int size = oo3Var.size();
        do {
            synchronized (sg0.f) {
                fr3 fr3Var = oo3Var.a;
                fr3Var.getClass();
                fr3 fr3Var2 = (fr3) fo3.h(fr3Var);
                i = fr3Var2.d;
                c2Var = fr3Var2.c;
            }
            c2Var.getClass();
            ls2 ls2VarK = c2Var.k();
            ls2VarK.subList(i2, i3).retainAll(collection);
            c2 c2VarC = ls2VarK.c();
            if (um1.d(c2VarC, c2Var)) {
                break;
            }
            fr3 fr3Var3 = oo3Var.a;
            fr3Var3.getClass();
            synchronized (fo3.c) {
                zn3VarJ = fo3.j();
                zH = sg0.h((fr3) fo3.w(fr3Var3, oo3Var, zn3VarJ), i, c2VarC, true);
            }
            fo3.n(zn3VarJ, oo3Var);
        } while (!zH);
        int size2 = size - oo3Var.size();
        if (size2 > 0) {
            this.c = sg0.E(this.a);
            this.d -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        sg0.e(i, this.d);
        a();
        int i2 = i + this.b;
        oo3 oo3Var = this.a;
        Object obj2 = oo3Var.set(i2, obj);
        this.c = sg0.E(oo3Var);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.d;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (i < 0 || i > i2 || i2 > this.d) {
            su2.a("fromIndex or toIndex are out of bounds");
        }
        a();
        int i3 = this.b;
        return new yt3(this.a, i + i3, i2 + i3);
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
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        a();
        int i2 = this.b + i;
        oo3 oo3Var = this.a;
        oo3Var.add(i2, obj);
        this.d++;
        this.c = sg0.E(oo3Var);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.d, collection);
    }
}
