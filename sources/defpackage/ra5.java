package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ra5 extends na5 {
    public static final Object[] j;
    public static final ra5 k;
    public final transient Object[] e;
    public final transient int f;
    public final transient Object[] g;
    public final transient int h;
    public final transient int i;

    static {
        Object[] objArr = new Object[0];
        j = objArr;
        k = new ra5(0, 0, 0, objArr, objArr);
    }

    public ra5(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super(1);
        this.e = objArr;
        this.f = i;
        this.g = objArr2;
        this.h = i2;
        this.i = i3;
    }

    @Override // defpackage.t25
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.e;
        int i = this.i;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.t25
    public final int b() {
        return this.i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        Object[] objArr = this.g;
        if (objArr.length == 0) {
            return false;
        }
        int iRotateLeft = (int) (((long) Integer.rotateLeft((int) (((long) obj.hashCode()) * (-862048943)), 15)) * 461845907);
        while (true) {
            int i = iRotateLeft & this.h;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iRotateLeft = i + 1;
        }
    }

    @Override // defpackage.t25
    public final int d() {
        return 0;
    }

    @Override // defpackage.na5, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        ma5 qa5Var = this.d;
        if (qa5Var == null) {
            ha5 ha5Var = ma5.d;
            int i = this.i;
            qa5Var = i == 0 ? qa5.g : new qa5(i, this.e);
            this.d = qa5Var;
        }
        return qa5Var.listIterator(0);
    }

    @Override // defpackage.t25
    public final Object[] k() {
        return this.e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.i;
    }
}
