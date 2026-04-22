package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ds2 extends a2 {
    public final /* synthetic */ int a;
    public final yr2 b;

    public /* synthetic */ ds2(int i, yr2 yr2Var) {
        this.a = i;
        this.b = yr2Var;
    }

    @Override // defpackage.a2
    public final int a() {
        switch (this.a) {
        }
        return this.b.e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.a) {
            case 0:
                this.b.clear();
                break;
            default:
                this.b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                yr2 yr2Var = this.b;
                Object obj2 = yr2Var.get(key);
                return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && yr2Var.containsKey(entry.getKey());
            default:
                return this.b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new es2(this.b);
            default:
                d34[] d34VarArr = new d34[8];
                for (int i = 0; i < 8; i++) {
                    d34VarArr[i] = new e34(1);
                }
                return new fs2(this.b, d34VarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.b.remove(entry.getKey(), entry.getValue());
            default:
                yr2 yr2Var = this.b;
                if (!yr2Var.containsKey(obj)) {
                    return false;
                }
                yr2Var.remove(obj);
                return true;
        }
    }
}
