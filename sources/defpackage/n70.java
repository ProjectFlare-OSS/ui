package defpackage;

import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n70 extends AbstractSet implements Serializable {
    public transient Object a;
    public transient int[] b;
    public transient Object[] c;
    public transient int d;
    public transient int e;

    public static n70 a() {
        n70 n70Var = new n70();
        n70Var.d = d55.l(3, 1);
        return n70Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int iMin;
        char c = 31;
        if (c()) {
            mk5.t("Arrays already allocated", c());
            int i = this.d;
            int iN0 = mk5.n0(i);
            this.a = mk5.x(iN0);
            this.d = mk5.U(this.d, 32 - Integer.numberOfLeadingZeros(iN0 - 1), 31);
            this.b = new int[i];
            this.c = new Object[i];
        }
        Set setB = b();
        if (setB != null) {
            return setB.add(obj);
        }
        int[] iArrE = e();
        Object[] objArrD = d();
        int i2 = this.e;
        int i3 = i2 + 1;
        int iD = a74.D(obj);
        int iK = (1 << (this.d & 31)) - 1;
        int i4 = iD & iK;
        Object obj2 = this.a;
        Objects.requireNonNull(obj2);
        int iL0 = mk5.l0(i4, obj2);
        if (iL0 != 0) {
            int i5 = ~iK;
            int i6 = iD & i5;
            int i7 = 0;
            while (true) {
                int i8 = iL0 - 1;
                int i9 = iArrE[i8];
                char c2 = c;
                if ((i9 & i5) == i6 && n95.p(obj, objArrD[i8])) {
                    return false;
                }
                int i10 = i9 & iK;
                i7++;
                if (i10 != 0) {
                    iL0 = i10;
                    c = c2;
                } else {
                    if (i7 >= 9) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet(1 << (this.d & 31), 1.0f);
                        int i11 = isEmpty() ? -1 : 0;
                        while (i11 >= 0) {
                            linkedHashSet.add(d()[i11]);
                            i11++;
                            if (i11 >= this.e) {
                                i11 = -1;
                            }
                        }
                        this.a = linkedHashSet;
                        this.b = null;
                        this.c = null;
                        this.d += 32;
                        return linkedHashSet.add(obj);
                    }
                    if (i3 > iK) {
                        iK = k(iK, mk5.X(iK), iD, i2);
                    } else {
                        iArrE[i8] = mk5.U(i9, i3, iK);
                    }
                }
            }
        } else if (i3 > iK) {
            iK = k(iK, mk5.X(iK), iD, i2);
        } else {
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            mk5.m0(i4, i3, obj3);
        }
        int length = e().length;
        if (i3 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            this.b = Arrays.copyOf(e(), iMin);
            this.c = Arrays.copyOf(d(), iMin);
        }
        e()[i2] = mk5.U(iD, 0, iK);
        d()[i2] = obj;
        this.e = i3;
        this.d += 32;
        return true;
    }

    public final Set b() {
        Object obj = this.a;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    public final boolean c() {
        return this.a == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        if (c()) {
            return;
        }
        this.d += 32;
        Set setB = b();
        if (setB != null) {
            this.d = d55.l(size(), 3);
            setB.clear();
            this.a = null;
            this.e = 0;
            return;
        }
        Arrays.fill(d(), 0, this.e, (Object) null);
        Object obj = this.a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(e(), 0, this.e, 0);
        this.e = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (c()) {
            return false;
        }
        Set setB = b();
        if (setB != null) {
            return setB.contains(obj);
        }
        int iD = a74.D(obj);
        int i = (1 << (this.d & 31)) - 1;
        Object obj2 = this.a;
        Objects.requireNonNull(obj2);
        int iL0 = mk5.l0(iD & i, obj2);
        if (iL0 == 0) {
            return false;
        }
        int i2 = ~i;
        int i3 = iD & i2;
        do {
            int i4 = iL0 - 1;
            int i5 = e()[i4];
            if ((i5 & i2) == i3 && n95.p(obj, d()[i4])) {
                return true;
            }
            iL0 = i5 & i;
        } while (iL0 != 0);
        return false;
    }

    public final Object[] d() {
        Object[] objArr = this.c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int[] e() {
        int[] iArr = this.b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        Set setB = b();
        return setB != null ? setB.iterator() : new m70(this);
    }

    public final int k(int i, int i2, int i3, int i4) {
        Object objX = mk5.x(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            mk5.m0(i3 & i5, i4 + 1, objX);
        }
        Object obj = this.a;
        Objects.requireNonNull(obj);
        int[] iArrE = e();
        for (int i6 = 0; i6 <= i; i6++) {
            int iL0 = mk5.l0(i6, obj);
            while (iL0 != 0) {
                int i7 = iL0 - 1;
                int i8 = iArrE[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int iL02 = mk5.l0(i10, objX);
                mk5.m0(i10, iL0, objX);
                iArrE[i7] = mk5.U(i9, iL02, i5);
                iL0 = i8 & i;
            }
        }
        this.a = objX;
        this.d = mk5.U(this.d, 32 - Integer.numberOfLeadingZeros(i5), 31);
        return i5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i;
        int i2;
        if (!c()) {
            Set setB = b();
            if (setB != null) {
                return setB.remove(obj);
            }
            int i3 = (1 << (this.d & 31)) - 1;
            Object obj2 = this.a;
            Objects.requireNonNull(obj2);
            int iC0 = mk5.c0(obj, null, i3, obj2, e(), d(), null);
            if (iC0 != -1) {
                Object obj3 = this.a;
                Objects.requireNonNull(obj3);
                int[] iArrE = e();
                Object[] objArrD = d();
                int size = size();
                int i4 = size - 1;
                if (iC0 < i4) {
                    Object obj4 = objArrD[i4];
                    objArrD[iC0] = obj4;
                    objArrD[i4] = null;
                    iArrE[iC0] = iArrE[i4];
                    iArrE[i4] = 0;
                    int iD = a74.D(obj4) & i3;
                    int iL0 = mk5.l0(iD, obj3);
                    if (iL0 == size) {
                        mk5.m0(iD, iC0 + 1, obj3);
                    } else {
                        while (true) {
                            i = iL0 - 1;
                            i2 = iArrE[i];
                            int i5 = i2 & i3;
                            if (i5 == size) {
                                break;
                            }
                            iL0 = i5;
                        }
                        iArrE[i] = mk5.U(i2, iC0 + 1, i3);
                    }
                } else {
                    objArrD[iC0] = null;
                    iArrE[iC0] = 0;
                }
                this.e--;
                this.d += 32;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Set setB = b();
        return setB != null ? setB.size() : this.e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        if (c()) {
            if (objArr.length > 0) {
                objArr[0] = null;
            }
            return objArr;
        }
        Set setB = b();
        if (setB != null) {
            return setB.toArray(objArr);
        }
        Object[] objArrD = d();
        int i = this.e;
        mk5.s(0, i, objArrD.length);
        if (objArr.length < i) {
            if (objArr.length != 0) {
                objArr = Arrays.copyOf(objArr, 0);
            }
            objArr = Arrays.copyOf(objArr, i);
        } else if (objArr.length > i) {
            objArr[i] = null;
        }
        System.arraycopy(objArrD, 0, objArr, 0, i);
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        if (c()) {
            return new Object[0];
        }
        Set setB = b();
        return setB != null ? setB.toArray() : Arrays.copyOf(d(), this.e);
    }
}
