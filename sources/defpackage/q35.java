package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q35 extends k35 {
    public static final q35 g = new q35(0, new Object[0]);
    public final transient Object[] e;
    public final transient int f;

    public q35(int i, Object[] objArr) {
        super(0);
        this.e = objArr;
        this.f = i;
    }

    @Override // defpackage.t25
    public final Object[] c() {
        return this.e;
    }

    @Override // defpackage.t25
    public final int d() {
        return 0;
    }

    @Override // defpackage.t25
    public final int e() {
        return this.f;
    }

    @Override // java.util.List
    public final Object get(int i) {
        w22.C(i, this.f);
        Object obj = this.e[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.k35, defpackage.t25
    public final int o(Object[] objArr) {
        Object[] objArr2 = this.e;
        int i = this.f;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f;
    }
}
