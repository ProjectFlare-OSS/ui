package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oo3 implements Parcelable, hr3, List, RandomAccess, ar1 {
    public static final Parcelable.Creator<oo3> CREATOR = new no3(0);
    public fr3 a;

    public oo3(c2 c2Var) {
        zn3 zn3VarJ = fo3.j();
        fr3 fr3Var = new fr3(zn3VarJ.g(), c2Var);
        if (!(zn3VarJ instanceof eb1)) {
            fr3Var.b = new fr3(1L, c2Var);
        }
        this.a = fr3Var;
    }

    @Override // defpackage.hr3
    public final void B(jr3 jr3Var) {
        jr3Var.b = this.a;
        this.a = (fr3) jr3Var;
    }

    public final void F(int i, int i2) {
        int i3;
        c2 c2Var;
        zn3 zn3VarJ;
        boolean zH;
        do {
            synchronized (sg0.f) {
                fr3 fr3Var = this.a;
                fr3Var.getClass();
                fr3 fr3Var2 = (fr3) fo3.h(fr3Var);
                i3 = fr3Var2.d;
                c2Var = fr3Var2.c;
            }
            c2Var.getClass();
            ls2 ls2VarK = c2Var.k();
            ls2VarK.subList(i, i2).clear();
            c2 c2VarC = ls2VarK.c();
            if (um1.d(c2VarC, c2Var)) {
                return;
            }
            fr3 fr3Var3 = this.a;
            fr3Var3.getClass();
            synchronized (fo3.c) {
                zn3VarJ = fo3.j();
                zH = sg0.h((fr3) fo3.w(fr3Var3, this, zn3VarJ), i3, c2VarC, true);
            }
            fo3.n(zn3VarJ, this);
        } while (!zH);
    }

    @Override // defpackage.hr3
    public final jr3 a() {
        return this.a;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        c2 c2Var;
        zn3 zn3VarJ;
        boolean zH;
        do {
            synchronized (sg0.f) {
                fr3 fr3Var = this.a;
                fr3Var.getClass();
                fr3 fr3Var2 = (fr3) fo3.h(fr3Var);
                i = fr3Var2.d;
                c2Var = fr3Var2.c;
            }
            c2Var.getClass();
            c2 c2VarC = c2Var.c(obj);
            if (c2VarC.equals(c2Var)) {
                return false;
            }
            fr3 fr3Var3 = this.a;
            fr3Var3.getClass();
            synchronized (fo3.c) {
                zn3VarJ = fo3.j();
                zH = sg0.h((fr3) fo3.w(fr3Var3, this, zn3VarJ), i, c2VarC, true);
            }
            fo3.n(zn3VarJ, this);
        } while (!zH);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        c2 c2Var;
        zn3 zn3VarJ;
        boolean zH;
        do {
            synchronized (sg0.f) {
                fr3 fr3Var = this.a;
                fr3Var.getClass();
                fr3 fr3Var2 = (fr3) fo3.h(fr3Var);
                i = fr3Var2.d;
                c2Var = fr3Var2.c;
            }
            c2Var.getClass();
            c2 c2VarD = c2Var.d(collection);
            if (um1.d(c2VarD, c2Var)) {
                return false;
            }
            fr3 fr3Var3 = this.a;
            fr3Var3.getClass();
            synchronized (fo3.c) {
                zn3VarJ = fo3.j();
                zH = sg0.h((fr3) fo3.w(fr3Var3, this, zn3VarJ), i, c2VarD, true);
            }
            fo3.n(zn3VarJ, this);
        } while (!zH);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        zn3 zn3VarJ;
        fr3 fr3Var = this.a;
        fr3Var.getClass();
        synchronized (fo3.c) {
            zn3VarJ = fo3.j();
            fr3 fr3Var2 = (fr3) fo3.w(fr3Var, this, zn3VarJ);
            synchronized (sg0.f) {
                fr3Var2.c = sn3.b;
                fr3Var2.d++;
                fr3Var2.e++;
            }
        }
        fo3.n(zn3VarJ, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return sg0.D(this).c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return sg0.D(this).c.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return sg0.D(this).c.get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return sg0.D(this).c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return sg0.D(this).c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return sg0.D(this).c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new ff1(this, 0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        c2 c2Var;
        zn3 zn3VarJ;
        boolean zH;
        do {
            synchronized (sg0.f) {
                fr3 fr3Var = this.a;
                fr3Var.getClass();
                fr3 fr3Var2 = (fr3) fo3.h(fr3Var);
                i = fr3Var2.d;
                c2Var = fr3Var2.c;
            }
            c2Var.getClass();
            int iIndexOf = c2Var.indexOf(obj);
            c2 c2VarP = iIndexOf != -1 ? c2Var.p(iIndexOf) : c2Var;
            if (c2VarP.equals(c2Var)) {
                return false;
            }
            fr3 fr3Var3 = this.a;
            fr3Var3.getClass();
            synchronized (fo3.c) {
                zn3VarJ = fo3.j();
                zH = sg0.h((fr3) fo3.w(fr3Var3, this, zn3VarJ), i, c2VarP, true);
            }
            fo3.n(zn3VarJ, this);
        } while (!zH);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        c2 c2Var;
        zn3 zn3VarJ;
        boolean zH;
        do {
            synchronized (sg0.f) {
                fr3 fr3Var = this.a;
                fr3Var.getClass();
                fr3 fr3Var2 = (fr3) fo3.h(fr3Var);
                i = fr3Var2.d;
                c2Var = fr3Var2.c;
            }
            c2Var.getClass();
            c2 c2VarO = c2Var.o(new b2(0, collection));
            if (um1.d(c2VarO, c2Var)) {
                return false;
            }
            fr3 fr3Var3 = this.a;
            fr3Var3.getClass();
            synchronized (fo3.c) {
                zn3VarJ = fo3.j();
                zH = sg0.h((fr3) fo3.w(fr3Var3, this, zn3VarJ), i, c2VarO, true);
            }
            fo3.n(zn3VarJ, this);
        } while (!zH);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return sg0.M(this, new b2(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        c2 c2Var;
        zn3 zn3VarJ;
        boolean zH;
        Object obj2 = get(i);
        do {
            synchronized (sg0.f) {
                fr3 fr3Var = this.a;
                fr3Var.getClass();
                fr3 fr3Var2 = (fr3) fo3.h(fr3Var);
                i2 = fr3Var2.d;
                c2Var = fr3Var2.c;
            }
            c2Var.getClass();
            c2 c2VarQ = c2Var.q(i, obj);
            if (c2VarQ.equals(c2Var)) {
                break;
            }
            fr3 fr3Var3 = this.a;
            fr3Var3.getClass();
            synchronized (fo3.c) {
                zn3VarJ = fo3.j();
                zH = sg0.h((fr3) fo3.w(fr3Var3, this, zn3VarJ), i2, c2VarQ, false);
            }
            fo3.n(zn3VarJ, this);
        } while (!zH);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return sg0.D(this).c.a();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= size())) {
            su2.a("fromIndex or toIndex are out of bounds");
        }
        return new yt3(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return qg0.O(this);
    }

    public final String toString() {
        fr3 fr3Var = this.a;
        fr3Var.getClass();
        return "SnapshotStateList(value=" + ((fr3) fo3.h(fr3Var)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        c2 c2Var = sg0.D(this).c;
        int iA = c2Var.a();
        parcel.writeInt(iA);
        for (int i2 = 0; i2 < iA; i2++) {
            parcel.writeValue(c2Var.get(i2));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return qg0.P(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new ff1(this, i);
    }

    public oo3() {
        this(sn3.b);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        c2 c2Var;
        zn3 zn3VarJ;
        boolean zH;
        do {
            synchronized (sg0.f) {
                fr3 fr3Var = this.a;
                fr3Var.getClass();
                fr3 fr3Var2 = (fr3) fo3.h(fr3Var);
                i2 = fr3Var2.d;
                c2Var = fr3Var2.c;
            }
            c2Var.getClass();
            c2 c2VarB = c2Var.b(i, obj);
            if (c2VarB.equals(c2Var)) {
                return;
            }
            fr3 fr3Var3 = this.a;
            fr3Var3.getClass();
            synchronized (fo3.c) {
                zn3VarJ = fo3.j();
                zH = sg0.h((fr3) fo3.w(fr3Var3, this, zn3VarJ), i2, c2VarB, true);
            }
            fo3.n(zn3VarJ, this);
        } while (!zH);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return sg0.M(this, new cj0(i, 1, collection));
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        c2 c2Var;
        zn3 zn3VarJ;
        boolean zH;
        Object obj = get(i);
        do {
            synchronized (sg0.f) {
                fr3 fr3Var = this.a;
                fr3Var.getClass();
                fr3 fr3Var2 = (fr3) fo3.h(fr3Var);
                i2 = fr3Var2.d;
                c2Var = fr3Var2.c;
            }
            c2Var.getClass();
            c2 c2VarP = c2Var.p(i);
            if (c2VarP.equals(c2Var)) {
                break;
            }
            fr3 fr3Var3 = this.a;
            fr3Var3.getClass();
            synchronized (fo3.c) {
                zn3VarJ = fo3.j();
                zH = sg0.h((fr3) fo3.w(fr3Var3, this, zn3VarJ), i2, c2VarP, true);
            }
            fo3.n(zn3VarJ, this);
        } while (!zH);
        return obj;
    }
}
