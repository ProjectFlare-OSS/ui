package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c75 extends k65 {
    public static final c75 e = new c75(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public c75(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // defpackage.k65, defpackage.e65
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.e65
    public final int b() {
        return this.d;
    }

    @Override // defpackage.e65
    public final int c() {
        return 0;
    }

    @Override // defpackage.e65
    public final boolean e() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        w22.A(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.e65
    public final Object[] k() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
