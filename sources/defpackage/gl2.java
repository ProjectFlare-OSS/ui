package defpackage;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gl2 extends s1 implements RandomAccess {
    public final ly[] a;
    public final int[] b;

    public gl2(ly[] lyVarArr, int[] iArr) {
        this.a = lyVarArr;
        this.b = iArr;
    }

    @Override // defpackage.g0
    public final int a() {
        return this.a.length;
    }

    @Override // defpackage.g0, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ly) {
            return super.contains((ly) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.a[i];
    }

    @Override // defpackage.s1, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ly) {
            return super.indexOf((ly) obj);
        }
        return -1;
    }

    @Override // defpackage.s1, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ly) {
            return super.lastIndexOf((ly) obj);
        }
        return -1;
    }
}
