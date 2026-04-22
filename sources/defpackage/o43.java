package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o43 extends qj1 {
    public static final o43 e = new o43(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public o43(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // defpackage.qj1, defpackage.lj1
    public final int b(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.lj1
    public final Object[] c() {
        return this.c;
    }

    @Override // defpackage.lj1
    public final int d() {
        return this.d;
    }

    @Override // defpackage.lj1
    public final int e() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        mk5.p(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.lj1
    public final boolean k() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
