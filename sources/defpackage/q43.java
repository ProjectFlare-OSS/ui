package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q43 extends uj1 {
    public final transient sj1 d;
    public final transient Object[] e;
    public final transient int f;

    public q43(sj1 sj1Var, Object[] objArr, int i) {
        this.d = sj1Var;
        this.e = objArr;
        this.f = i;
    }

    @Override // defpackage.lj1
    public final int b(Object[] objArr) {
        return a().b(objArr);
    }

    @Override // defpackage.lj1, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.lj1
    public final boolean k() {
        return true;
    }

    @Override // defpackage.lj1
    /* JADX INFO: renamed from: o */
    public final g54 iterator() {
        return a().listIterator(0);
    }

    @Override // defpackage.uj1
    public final qj1 r() {
        return new p43(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f;
    }
}
