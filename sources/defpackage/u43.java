package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u43 extends uj1 {
    public static final Object[] i;
    public static final u43 j;
    public final transient Object[] d;
    public final transient int e;
    public final transient Object[] f;
    public final transient int g;
    public final transient int h;

    static {
        Object[] objArr = new Object[0];
        i = objArr;
        j = new u43(0, 0, 0, objArr, objArr);
    }

    public u43(int i2, int i3, int i4, Object[] objArr, Object[] objArr2) {
        this.d = objArr;
        this.e = i2;
        this.f = objArr2;
        this.g = i3;
        this.h = i4;
    }

    @Override // defpackage.lj1
    public final int b(Object[] objArr) {
        Object[] objArr2 = this.d;
        int i2 = this.h;
        System.arraycopy(objArr2, 0, objArr, 0, i2);
        return i2;
    }

    @Override // defpackage.lj1
    public final Object[] c() {
        return this.d;
    }

    @Override // defpackage.lj1, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f;
            if (objArr.length != 0) {
                int iD = a74.D(obj);
                while (true) {
                    int i2 = iD & this.g;
                    Object obj2 = objArr[i2];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iD = i2 + 1;
                }
            }
        }
        return false;
    }

    @Override // defpackage.lj1
    public final int d() {
        return this.h;
    }

    @Override // defpackage.lj1
    public final int e() {
        return 0;
    }

    @Override // defpackage.uj1, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.e;
    }

    @Override // defpackage.lj1
    public final boolean k() {
        return false;
    }

    @Override // defpackage.lj1
    /* JADX INFO: renamed from: o */
    public final g54 iterator() {
        return a().listIterator(0);
    }

    @Override // defpackage.uj1
    public final qj1 r() {
        return qj1.p(this.h, this.d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
