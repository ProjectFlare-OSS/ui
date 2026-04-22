package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ls2 extends z1 implements Collection, ar1 {
    public c2 a;
    public Object[] b;
    public Object[] c;
    public int d;
    public m51 e = new m51(10);
    public Object[] f;
    public Object[] g;
    public int h;

    public ls2(c2 c2Var, Object[] objArr, Object[] objArr2, int i) {
        this.a = c2Var;
        this.b = objArr;
        this.c = objArr2;
        this.d = i;
        this.f = objArr;
        this.g = objArr2;
        this.h = c2Var.a();
    }

    public static void d(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    public final void A(Object[] objArr, int i, int i2) {
        if (i2 == 0) {
            this.f = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.g = objArr;
            this.h = i;
            this.d = i2;
            return;
        }
        t3 t3Var = new t3(null);
        objArr.getClass();
        Object[] objArrZ = z(objArr, i2, i, t3Var);
        objArrZ.getClass();
        Object obj = t3Var.a;
        obj.getClass();
        this.g = (Object[]) obj;
        this.h = i;
        if (objArrZ[1] == null) {
            this.f = (Object[]) objArrZ[0];
            this.d = i2 - 5;
        } else {
            this.f = objArrZ;
            this.d = i2;
        }
    }

    public final Object[] B(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            su2.a("invalid buffersIterator");
        }
        if (!(i2 >= 0)) {
            su2.a("negative shift");
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrT = t(objArr);
        int iU = jw.u(i, i2);
        int i3 = i2 - 5;
        objArrT[iU] = B((Object[]) objArrT[iU], i, i3, it);
        while (true) {
            iU++;
            if (iU >= 32 || !it.hasNext()) {
                break;
            }
            objArrT[iU] = B((Object[]) objArrT[iU], 0, i3, it);
        }
        return objArrT;
    }

    public final Object[] D(Object[] objArr, int i, Object[][] objArr2) {
        p1 p1Var = new p1(objArr2);
        int i2 = i >> 5;
        int i3 = this.d;
        Object[] objArrB = i2 < (1 << i3) ? B(objArr, i, i3, p1Var) : t(objArr);
        while (p1Var.hasNext()) {
            this.d += 5;
            objArrB = w(objArrB);
            int i4 = this.d;
            B(objArrB, 1 << i4, i4, p1Var);
        }
        return objArrB;
    }

    public final void E(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.h;
        int i2 = i >> 5;
        int i3 = this.d;
        if (i2 > (1 << i3)) {
            this.f = F(this.d + 5, w(objArr), objArr2);
            this.g = objArr3;
            this.d += 5;
            this.h++;
            return;
        }
        if (objArr == null) {
            this.f = objArr2;
            this.g = objArr3;
            this.h = i + 1;
        } else {
            this.f = F(i3, objArr, objArr2);
            this.g = objArr3;
            this.h++;
        }
    }

    public final Object[] F(int i, Object[] objArr, Object[] objArr2) {
        int iU = jw.u(a() - 1, i);
        Object[] objArrT = t(objArr);
        if (i == 5) {
            objArrT[iU] = objArr2;
            return objArrT;
        }
        objArrT[iU] = F(i - 5, (Object[]) objArrT[iU], objArr2);
        return objArrT;
    }

    public final int G(q81 q81Var, Object[] objArr, int i, int i2, t3 t3Var, ArrayList arrayList, ArrayList arrayList2) {
        if (r(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = t3Var.a;
        obj.getClass();
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrV = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj2 = objArr[i3];
            if (!((Boolean) q81Var.invoke(obj2)).booleanValue()) {
                if (i2 == 32) {
                    objArrV = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : v();
                    i2 = 0;
                }
                objArrV[i2] = obj2;
                i2++;
            }
        }
        t3Var.a = objArrV;
        if (objArr2 != objArrV) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    public final int H(q81 q81Var, Object[] objArr, int i, t3 t3Var) {
        Object[] objArrT = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) q81Var.invoke(obj)).booleanValue()) {
                if (!z) {
                    objArrT = t(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArrT[i2] = obj;
                i2++;
            }
        }
        t3Var.a = objArrT;
        return i2;
    }

    public final int I(q81 q81Var, int i, t3 t3Var) {
        int iH = H(q81Var, this.g, i, t3Var);
        Object obj = t3Var.a;
        if (iH == i) {
            return i;
        }
        obj.getClass();
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iH, i, (Object) null);
        this.g = objArr;
        this.h -= i - iH;
        return iH;
    }

    public final boolean J(q81 q81Var) {
        int i;
        q81 q81Var2 = q81Var;
        int iP = P();
        Object[] objArrY = null;
        t3 t3Var = new t3(null);
        boolean z = false;
        if (this.f != null) {
            t1 t1VarS = s(0);
            int iH = 32;
            while (iH == 32 && t1VarS.hasNext()) {
                iH = H(q81Var2, (Object[]) t1VarS.next(), 32, t3Var);
            }
            if (iH == 32) {
                int I = I(q81Var2, iP, t3Var);
                if (I == 0) {
                    A(this.f, this.h, this.d);
                }
                if (I != iP) {
                }
            } else {
                int i2 = (t1VarS.a - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iG = iH;
                while (t1VarS.hasNext()) {
                    iG = G(q81Var2, (Object[]) t1VarS.next(), 32, iG, t3Var, arrayList2, arrayList);
                    q81Var2 = q81Var;
                }
                int iG2 = G(q81Var, this.g, iP, iG, t3Var, arrayList2, arrayList);
                Object obj = t3Var.a;
                obj.getClass();
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iG2, 32, (Object) null);
                boolean zIsEmpty = arrayList.isEmpty();
                Object[] objArrB = this.f;
                if (zIsEmpty) {
                    objArrB.getClass();
                } else {
                    objArrB = B(objArrB, i2, this.d, arrayList.iterator());
                }
                int size = i2 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    su2.a("invalid size");
                }
                if (size == 0) {
                    this.d = 0;
                } else {
                    int i3 = size - 1;
                    while (true) {
                        i = this.d;
                        if ((i3 >> i) != 0) {
                            break;
                        }
                        this.d = i - 5;
                        Object[] objArr2 = objArrB[0];
                        objArr2.getClass();
                        objArrB = objArr2;
                    }
                    objArrY = y(objArrB, i3, i);
                }
                this.f = objArrY;
                this.g = objArr;
                this.h = size + iG2;
            }
            z = true;
        } else if (I(q81Var2, iP, t3Var) != iP) {
            z = true;
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    public final Object[] K(Object[] objArr, int i, int i2, t3 t3Var) {
        int iU = jw.u(i2, i);
        if (i == 0) {
            Object obj = objArr[iU];
            Object[] objArrT = t(objArr);
            bm.X(iU, iU + 1, 32, objArr, objArrT);
            objArrT[31] = t3Var.a;
            t3Var.a = obj;
            return objArrT;
        }
        int iU2 = objArr[31] == null ? jw.u(M() - 1, i) : 31;
        Object[] objArrT2 = t(objArr);
        int i3 = i - 5;
        int i4 = iU + 1;
        if (i4 <= iU2) {
            while (true) {
                Object obj2 = objArrT2[iU2];
                obj2.getClass();
                objArrT2[iU2] = K((Object[]) obj2, i3, 0, t3Var);
                if (iU2 == i4) {
                    break;
                }
                iU2--;
            }
        }
        Object obj3 = objArrT2[iU];
        obj3.getClass();
        objArrT2[iU] = K((Object[]) obj3, i3, i2, t3Var);
        return objArrT2;
    }

    public final Object L(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.h - i;
        Object[] objArr2 = this.g;
        if (i4 == 1) {
            Object obj = objArr2[0];
            A(objArr, i, i2);
            return obj;
        }
        Object obj2 = objArr2[i3];
        Object[] objArrT = t(objArr2);
        bm.X(i3, i3 + 1, i4, objArr2, objArrT);
        objArrT[i4 - 1] = null;
        this.f = objArr;
        this.g = objArrT;
        this.h = (i + i4) - 1;
        this.d = i2;
        return obj2;
    }

    public final int M() {
        int i = this.h;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    public final Object[] N(Object[] objArr, int i, int i2, Object obj, t3 t3Var) {
        int iU = jw.u(i2, i);
        Object[] objArrT = t(objArr);
        if (i != 0) {
            Object obj2 = objArrT[iU];
            obj2.getClass();
            objArrT[iU] = N((Object[]) obj2, i - 5, i2, obj, t3Var);
            return objArrT;
        }
        if (objArrT != objArr) {
            ((AbstractList) this).modCount++;
        }
        t3Var.a = objArrT[iU];
        objArrT[iU] = obj;
        return objArrT;
    }

    public final void O(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] objArrV;
        if (i3 < 1) {
            su2.a("requires at least one nullBuffer");
        }
        Object[] objArrT = t(objArr);
        objArr2[0] = objArrT;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            bm.X(size + 1, i4, i2, objArrT, objArr3);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                objArrV = objArrT;
            } else {
                objArrV = v();
                i3--;
                objArr2[i3] = objArrV;
            }
            int i7 = i2 - i6;
            bm.X(0, i7, i2, objArrT, objArr3);
            bm.X(size + 1, i4, i7, objArrT, objArrV);
            objArr3 = objArrV;
        }
        Iterator it = collection.iterator();
        d(objArrT, i4, it);
        for (int i8 = 1; i8 < i3; i8++) {
            Object[] objArrV2 = v();
            d(objArrV2, 0, it);
            objArr2[i8] = objArrV2;
        }
        d(objArr3, 0, it);
    }

    public final int P() {
        int i = this.h;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    @Override // defpackage.z1
    public final int a() {
        return this.h;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        as4.i(i, a());
        if (i == a()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iM = M();
        if (i >= iM) {
            q(i - iM, obj, this.f);
            return;
        }
        t3 t3Var = new t3(null);
        Object[] objArr = this.f;
        objArr.getClass();
        q(0, t3Var.a, p(objArr, this.d, i, obj, t3Var));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Collection collection2;
        Object[] objArrV;
        as4.i(i, this.h);
        if (i == this.h) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.h - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.g;
            Object[] objArrT = t(objArr);
            bm.X(size2 + 1, i3, P(), objArr, objArrT);
            d(objArrT, i3, collection.iterator());
            this.g = objArrT;
            this.h = collection.size() + this.h;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iP = P();
        int size3 = collection.size() + this.h;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= M()) {
            objArrV = v();
            collection2 = collection;
            O(collection2, i, this.g, iP, objArr2, size, objArrV);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            Object[] objArr3 = this.g;
            if (size3 > iP) {
                int i4 = size3 - iP;
                Object[] objArrU = u(i4, objArr3);
                o(collection2, i, i4, objArr2, size, objArrU);
                objArr2 = objArr2;
                objArrV = objArrU;
            } else {
                objArrV = v();
                int i5 = iP - size3;
                bm.X(0, i5, iP, objArr3, objArrV);
                int i6 = 32 - i5;
                Object[] objArrU2 = u(i6, this.g);
                int i7 = size - 1;
                objArr2[i7] = objArrU2;
                o(collection2, i, i6, objArr2, i7, objArrU2);
                collection2 = collection2;
            }
        }
        this.f = D(this.f, i2, objArr2);
        this.g = objArrV;
        this.h = collection2.size() + this.h;
        return true;
    }

    @Override // defpackage.z1
    public final Object b(int i) {
        as4.h(i, a());
        ((AbstractList) this).modCount++;
        int iM = M();
        if (i >= iM) {
            return L(this.f, iM, this.d, i - iM);
        }
        t3 t3Var = new t3(this.g[0]);
        Object[] objArr = this.f;
        objArr.getClass();
        L(K(objArr, this.d, i, t3Var), iM, this.d, 0);
        return t3Var.a;
    }

    public final c2 c() {
        c2 sn3Var;
        Object[] objArr = this.f;
        if (objArr == this.b && this.g == this.c) {
            sn3Var = this.a;
        } else {
            this.e = new m51(10);
            this.b = objArr;
            Object[] objArr2 = this.g;
            this.c = objArr2;
            sn3Var = objArr == null ? objArr2.length == 0 ? sn3.b : new sn3(Arrays.copyOf(objArr2, this.h)) : new ks2(objArr, objArr2, this.h, this.d);
        }
        this.a = sn3Var;
        return sn3Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        as4.h(i, a());
        if (M() <= i) {
            objArr = this.g;
        } else {
            Object[] objArr2 = this.f;
            objArr2.getClass();
            for (int i2 = this.d; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[jw.u(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final int k() {
        return ((AbstractList) this).modCount;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        as4.i(i, this.h);
        return new ns2(this, i);
    }

    public final void o(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.f == null) {
            xw.p("root is null");
            return;
        }
        int i4 = i >> 5;
        t1 t1VarS = s(M() >> 5);
        int i5 = i3;
        Object[] objArrU = objArr2;
        while (t1VarS.a - 1 != i4) {
            Object[] objArr3 = (Object[]) t1VarS.previous();
            bm.X(0, 32 - i2, 32, objArr3, objArrU);
            objArrU = u(i2, objArr3);
            i5--;
            objArr[i5] = objArrU;
        }
        Object[] objArr4 = (Object[]) t1VarS.previous();
        int iM = i3 - (((M() >> 5) - 1) - i4);
        if (iM < i3) {
            objArr2 = objArr[iM];
            objArr2.getClass();
        }
        O(collection, i, objArr4, 32, objArr, iM, objArr2);
    }

    public final Object[] p(Object[] objArr, int i, int i2, Object obj, t3 t3Var) {
        Object obj2;
        int iU = jw.u(i2, i);
        if (i == 0) {
            t3Var.a = objArr[31];
            Object[] objArrT = t(objArr);
            bm.X(iU + 1, iU, 31, objArr, objArrT);
            objArrT[iU] = obj;
            return objArrT;
        }
        Object[] objArrT2 = t(objArr);
        int i3 = i - 5;
        Object obj3 = objArrT2[iU];
        obj3.getClass();
        objArrT2[iU] = p((Object[]) obj3, i3, i2, obj, t3Var);
        while (true) {
            iU++;
            if (iU >= 32 || (obj2 = objArrT2[iU]) == null) {
                break;
            }
            objArrT2[iU] = p((Object[]) obj2, i3, 0, t3Var.a, t3Var);
        }
        return objArrT2;
    }

    public final void q(int i, Object obj, Object[] objArr) {
        int iP = P();
        Object[] objArrT = t(this.g);
        Object[] objArr2 = this.g;
        if (iP >= 32) {
            Object obj2 = objArr2[31];
            bm.X(i + 1, i, 31, objArr2, objArrT);
            objArrT[i] = obj;
            E(objArr, objArrT, w(obj2));
            return;
        }
        bm.X(i + 1, i, iP, objArr2, objArrT);
        objArrT[i] = obj;
        this.f = objArr;
        this.g = objArrT;
        this.h++;
    }

    public final boolean r(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return J(new b2(1, collection));
    }

    public final t1 s(int i) {
        Object[] objArr = this.f;
        if (objArr == null) {
            xw.p("Invalid root");
            return null;
        }
        int iM = M() >> 5;
        as4.i(i, iM);
        int i2 = this.d;
        return i2 == 0 ? new fx(i, objArr) : new b34(objArr, i, iM, i2 / 5);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        as4.h(i, a());
        if (M() > i) {
            t3 t3Var = new t3(null);
            Object[] objArr = this.f;
            objArr.getClass();
            this.f = N(objArr, this.d, i, obj, t3Var);
            return t3Var.a;
        }
        Object[] objArrT = t(this.g);
        if (objArrT != this.g) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = objArrT[i2];
        objArrT[i2] = obj;
        this.g = objArrT;
        return obj2;
    }

    public final Object[] t(Object[] objArr) {
        if (objArr == null) {
            return v();
        }
        if (r(objArr)) {
            return objArr;
        }
        Object[] objArrV = v();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        bm.b0(0, length, 6, objArr, objArrV);
        return objArrV;
    }

    public final Object[] u(int i, Object[] objArr) {
        if (r(objArr)) {
            bm.X(i, 0, 32 - i, objArr, objArr);
            return objArr;
        }
        Object[] objArrV = v();
        bm.X(i, 0, 32 - i, objArr, objArrV);
        return objArrV;
    }

    public final Object[] v() {
        Object[] objArr = new Object[33];
        objArr[32] = this.e;
        return objArr;
    }

    public final Object[] w(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.e;
        return objArr;
    }

    public final Object[] y(Object[] objArr, int i, int i2) {
        if (i2 < 0) {
            su2.a("shift should be positive");
        }
        if (i2 == 0) {
            return objArr;
        }
        int iU = jw.u(i, i2);
        Object obj = objArr[iU];
        obj.getClass();
        Object objY = y((Object[]) obj, i, i2 - 5);
        if (iU < 31) {
            int i3 = iU + 1;
            if (objArr[i3] != null) {
                if (r(objArr)) {
                    Arrays.fill(objArr, i3, 32, (Object) null);
                }
                Object[] objArrV = v();
                bm.X(0, 0, i3, objArr, objArrV);
                objArr = objArrV;
            }
        }
        if (objY == objArr[iU]) {
            return objArr;
        }
        Object[] objArrT = t(objArr);
        objArrT[iU] = objY;
        return objArrT;
    }

    public final Object[] z(Object[] objArr, int i, int i2, t3 t3Var) {
        Object[] objArrZ;
        int iU = jw.u(i2 - 1, i);
        if (i == 5) {
            t3Var.a = objArr[iU];
            objArrZ = null;
        } else {
            Object obj = objArr[iU];
            obj.getClass();
            objArrZ = z((Object[]) obj, i - 5, i2, t3Var);
        }
        if (objArrZ == null && iU == 0) {
            return null;
        }
        Object[] objArrT = t(objArr);
        objArrT[iU] = objArrZ;
        return objArrT;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iP = P();
        if (iP < 32) {
            Object[] objArrT = t(this.g);
            objArrT[iP] = obj;
            this.g = objArrT;
            this.h = a() + 1;
        } else {
            E(this.f, this.g, w(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iP = P();
        Iterator it = collection.iterator();
        if (32 - iP >= collection.size()) {
            Object[] objArrT = t(this.g);
            d(objArrT, iP, it);
            this.g = objArrT;
            this.h = collection.size() + this.h;
            return true;
        }
        int size = ((collection.size() + iP) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrT2 = t(this.g);
        d(objArrT2, iP, it);
        objArr[0] = objArrT2;
        for (int i = 1; i < size; i++) {
            Object[] objArrV = v();
            d(objArrV, 0, it);
            objArr[i] = objArrV;
        }
        this.f = D(this.f, M(), objArr);
        Object[] objArrV2 = v();
        d(objArrV2, 0, it);
        this.g = objArrV2;
        this.h = collection.size() + this.h;
        return true;
    }
}
