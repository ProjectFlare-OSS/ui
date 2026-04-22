package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qa5 extends ma5 {
    public static final qa5 g = new qa5(0, new Object[0]);
    public final transient Object[] e;
    public final transient int f;

    public qa5(int i, Object[] objArr) {
        super(1);
        this.e = objArr;
        this.f = i;
    }

    @Override // defpackage.ma5, defpackage.t25
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.e;
        int i = this.f;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.t25
    public final int b() {
        return this.f;
    }

    @Override // defpackage.t25
    public final int d() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        nl1.Q(i, this.f);
        Object obj = this.e[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.t25
    public final Object[] k() {
        return this.e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f;
    }
}
