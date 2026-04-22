package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sn3 extends c2 {
    public static final sn3 b = new sn3(new Object[0]);
    public final Object[] a;

    public sn3(Object[] objArr) {
        this.a = objArr;
    }

    @Override // defpackage.g0
    public final int a() {
        return this.a.length;
    }

    @Override // defpackage.c2
    public final c2 b(int i, Object obj) {
        Object[] objArr = this.a;
        as4.i(i, objArr.length);
        if (i == objArr.length) {
            return c(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            bm.b0(0, i, 6, objArr, objArr2);
            bm.X(i + 1, i, objArr.length, objArr, objArr2);
            objArr2[i] = obj;
            return new sn3(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        bm.X(i + 1, i, objArr.length - 1, objArr, objArrCopyOf);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new ks2(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // defpackage.c2
    public final c2 c(Object obj) {
        Object[] objArr = this.a;
        if (objArr.length < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
            objArrCopyOf[objArr.length] = obj;
            return new sn3(objArrCopyOf);
        }
        Object[] objArr2 = new Object[32];
        objArr2[0] = obj;
        return new ks2(objArr, objArr2, objArr.length + 1, 0);
    }

    @Override // defpackage.c2
    public final c2 d(Collection collection) {
        Object[] objArr = this.a;
        if (collection.size() + objArr.length > 32) {
            ls2 ls2VarK = k();
            ls2VarK.addAll(collection);
            return ls2VarK.c();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new sn3(objArrCopyOf);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr = this.a;
        as4.h(i, objArr.length);
        return objArr[i];
    }

    @Override // defpackage.s1, java.util.List
    public final int indexOf(Object obj) {
        return bm.i0(obj, this.a);
    }

    @Override // defpackage.c2
    public final ls2 k() {
        return new ls2(this, null, this.a, 0);
    }

    @Override // defpackage.s1, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.a;
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i < 0) {
                        break;
                    }
                    length = i;
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i2 = length2 - 1;
                    if (obj.equals(objArr[length2])) {
                        return length2;
                    }
                    if (i2 < 0) {
                        break;
                    }
                    length2 = i2;
                }
            }
        }
        return -1;
    }

    @Override // defpackage.s1, java.util.List
    public final ListIterator listIterator(int i) {
        Object[] objArr = this.a;
        as4.i(i, objArr.length);
        return new fx(objArr, i, objArr.length);
    }

    @Override // defpackage.c2
    public final c2 o(b2 b2Var) {
        Object[] objArr = this.a;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z = false;
        for (int i = 0; i < length2; i++) {
            Object obj = objArr[i];
            if (((Boolean) b2Var.invoke(obj)).booleanValue()) {
                if (!z) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    z = true;
                    length = i;
                }
            } else if (z) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        return length == objArr.length ? this : length == 0 ? b : new sn3(bm.c0(objArrCopyOf, 0, length));
    }

    @Override // defpackage.c2
    public final c2 p(int i) {
        Object[] objArr = this.a;
        as4.h(i, objArr.length);
        if (objArr.length == 1) {
            return b;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        bm.X(i, i + 1, objArr.length, objArr, objArrCopyOf);
        return new sn3(objArrCopyOf);
    }

    @Override // defpackage.c2
    public final c2 q(int i, Object obj) {
        Object[] objArr = this.a;
        as4.h(i, objArr.length);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = obj;
        return new sn3(objArrCopyOf);
    }
}
