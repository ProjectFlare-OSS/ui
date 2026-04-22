package defpackage;

import java.util.Arrays;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ks2 extends c2 {
    public final Object[] a;
    public final Object[] b;
    public final int c;
    public final int d;

    public ks2(Object[] objArr, Object[] objArr2, int i, int i2) {
        this.a = objArr;
        this.b = objArr2;
        this.c = i;
        this.d = i2;
        if (!(a() > 32)) {
            su2.a("Trie-based persistent vector should have at least 33 elements, got " + a());
        }
        int length = objArr2.length;
    }

    public static Object[] A(Object[] objArr, int i, int i2, Object obj) {
        int iU = jw.u(i2, i);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        if (i == 0) {
            objArrCopyOf[iU] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iU];
        obj2.getClass();
        objArrCopyOf[iU] = A((Object[]) obj2, i - 5, i2, obj);
        return objArrCopyOf;
    }

    public static Object[] r(Object[] objArr, int i, int i2, Object obj, t3 t3Var) {
        int iU = jw.u(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iU == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            bm.X(iU + 1, iU, 31, objArr, objArrCopyOf);
            t3Var.a = objArr[31];
            objArrCopyOf[iU] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        Object obj2 = objArr[iU];
        obj2.getClass();
        objArrCopyOf2[iU] = r((Object[]) obj2, i3, i2, obj, t3Var);
        while (true) {
            iU++;
            if (iU >= 32 || objArrCopyOf2[iU] == null) {
                break;
            }
            Object obj3 = objArr[iU];
            obj3.getClass();
            objArrCopyOf2[iU] = r((Object[]) obj3, i3, 0, t3Var.a, t3Var);
        }
        return objArrCopyOf2;
    }

    public static Object[] t(Object[] objArr, int i, int i2, t3 t3Var) {
        Object[] objArrT;
        int iU = jw.u(i2, i);
        if (i == 5) {
            t3Var.a = objArr[iU];
            objArrT = null;
        } else {
            Object obj = objArr[iU];
            obj.getClass();
            objArrT = t((Object[]) obj, i - 5, i2, t3Var);
        }
        if (objArrT == null && iU == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        objArrCopyOf[iU] = objArrT;
        return objArrCopyOf;
    }

    @Override // defpackage.g0
    public final int a() {
        return this.c;
    }

    @Override // defpackage.c2
    public final c2 b(int i, Object obj) {
        int i2 = this.c;
        as4.i(i, i2);
        if (i == i2) {
            return c(obj);
        }
        int iZ = z();
        Object[] objArr = this.a;
        if (i >= iZ) {
            return s(i - iZ, obj, objArr);
        }
        t3 t3Var = new t3(null);
        return s(0, t3Var.a, r(objArr, this.d, i, obj, t3Var));
    }

    @Override // defpackage.c2
    public final c2 c(Object obj) {
        int iZ = z();
        int i = this.c;
        int i2 = i - iZ;
        Object[] objArr = this.a;
        Object[] objArr2 = this.b;
        if (i2 < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            objArrCopyOf[i2] = obj;
            return new ks2(objArr, objArrCopyOf, i + 1, this.d);
        }
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj;
        return u(objArr, objArr2, objArr3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr;
        as4.h(i, a());
        if (z() <= i) {
            objArr = this.b;
        } else {
            Object[] objArr2 = this.a;
            for (int i2 = this.d; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[jw.u(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    @Override // defpackage.c2
    public final ls2 k() {
        return new ls2(this, this.a, this.b, this.d);
    }

    @Override // defpackage.s1, java.util.List
    public final ListIterator listIterator(int i) {
        as4.i(i, this.c);
        return new ms2(i, this.c, (this.d / 5) + 1, this.a, this.b);
    }

    @Override // defpackage.c2
    public final c2 o(b2 b2Var) {
        ls2 ls2Var = new ls2(this, this.a, this.b, this.d);
        ls2Var.J(b2Var);
        return ls2Var.c();
    }

    @Override // defpackage.c2
    public final c2 p(int i) {
        as4.h(i, a());
        int iZ = z();
        int i2 = this.d;
        Object[] objArr = this.a;
        return i >= iZ ? y(objArr, iZ, i2, i - iZ) : y(w(objArr, i2, i, new t3(this.b[0])), iZ, i2, 0);
    }

    @Override // defpackage.c2
    public final c2 q(int i, Object obj) {
        int i2 = this.c;
        as4.h(i, i2);
        int iZ = z();
        Object[] objArr = this.a;
        Object[] objArr2 = this.b;
        int i3 = this.d;
        if (iZ > i) {
            return new ks2(A(objArr, i3, i, obj), objArr2, i2, i3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        objArrCopyOf[i & 31] = obj;
        return new ks2(objArr, objArrCopyOf, i2, i3);
    }

    public final ks2 s(int i, Object obj, Object[] objArr) {
        int iZ = z();
        int i2 = this.c;
        int i3 = i2 - iZ;
        Object[] objArr2 = this.b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        if (i3 < 32) {
            bm.X(i + 1, i, i3, objArr2, objArrCopyOf);
            objArrCopyOf[i] = obj;
            return new ks2(objArr, objArrCopyOf, i2 + 1, this.d);
        }
        Object obj2 = objArr2[31];
        bm.X(i + 1, i, i3 - 1, objArr2, objArrCopyOf);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return u(objArr, objArrCopyOf, objArr3);
    }

    public final ks2 u(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.c;
        int i2 = i >> 5;
        int i3 = this.d;
        if (i2 <= (1 << i3)) {
            return new ks2(v(i3, objArr, objArr2), objArr3, i + 1, i3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i4 = i3 + 5;
        return new ks2(v(i4, objArr4, objArr2), objArr3, i + 1, i4);
    }

    public final Object[] v(int i, Object[] objArr, Object[] objArr2) {
        int iU = jw.u(a() - 1, i);
        Object[] objArrCopyOf = objArr != null ? Arrays.copyOf(objArr, 32) : new Object[32];
        if (i == 5) {
            objArrCopyOf[iU] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iU] = v(i - 5, (Object[]) objArrCopyOf[iU], objArr2);
        return objArrCopyOf;
    }

    public final Object[] w(Object[] objArr, int i, int i2, t3 t3Var) {
        int iU = jw.u(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iU == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            bm.X(iU, iU + 1, 32, objArr, objArrCopyOf);
            objArrCopyOf[31] = t3Var.a;
            t3Var.a = objArr[iU];
            return objArrCopyOf;
        }
        int iU2 = objArr[31] == null ? jw.u(z() - 1, i) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        int i4 = iU + 1;
        if (i4 <= iU2) {
            while (true) {
                Object obj = objArrCopyOf2[iU2];
                obj.getClass();
                objArrCopyOf2[iU2] = w((Object[]) obj, i3, 0, t3Var);
                if (iU2 == i4) {
                    break;
                }
                iU2--;
            }
        }
        Object obj2 = objArrCopyOf2[iU];
        obj2.getClass();
        objArrCopyOf2[iU] = w((Object[]) obj2, i3, i2, t3Var);
        return objArrCopyOf2;
    }

    public final c2 y(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.c - i;
        if (i4 != 1) {
            Object[] objArr2 = this.b;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            int i5 = i4 - 1;
            if (i3 < i5) {
                bm.X(i3, i3 + 1, i4, objArr2, objArrCopyOf);
            }
            objArrCopyOf[i5] = null;
            return new ks2(objArr, objArrCopyOf, (i + i4) - 1, i2);
        }
        if (i2 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
            }
            return new sn3(objArr);
        }
        t3 t3Var = new t3(null);
        Object[] objArrT = t(objArr, i2, i - 1, t3Var);
        objArrT.getClass();
        Object obj = t3Var.a;
        obj.getClass();
        Object[] objArr3 = (Object[]) obj;
        if (objArrT[1] != null) {
            return new ks2(objArrT, objArr3, i, i2);
        }
        Object obj2 = objArrT[0];
        obj2.getClass();
        return new ks2((Object[]) obj2, objArr3, i, i2 - 5);
    }

    public final int z() {
        return (this.c - 1) & (-32);
    }
}
