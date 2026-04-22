package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i70 extends AbstractSet {
    public final /* synthetic */ int a;
    public final /* synthetic */ l70 b;

    public /* synthetic */ i70(l70 l70Var, int i) {
        this.a = i;
        this.b = l70Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.a;
        l70 l70Var = this.b;
        switch (i) {
            case 0:
                l70Var.clear();
                break;
            default:
                l70Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i = this.a;
        l70 l70Var = this.b;
        switch (i) {
            case 0:
                Map mapB = l70Var.b();
                if (mapB != null) {
                    return mapB.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iD = l70Var.d(entry.getKey());
                    if (iD != -1 && n95.p(l70Var.k()[iD], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return l70Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.a;
        l70 l70Var = this.b;
        switch (i) {
            case 0:
                Map mapB = l70Var.b();
                return mapB != null ? mapB.entrySet().iterator() : new h70(l70Var, 1);
            default:
                Map mapB2 = l70Var.b();
                return mapB2 != null ? mapB2.keySet().iterator() : new h70(l70Var, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i = this.a;
        l70 l70Var = this.b;
        switch (i) {
            case 0:
                Map mapB = l70Var.b();
                if (mapB != null) {
                    break;
                } else if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!l70Var.g()) {
                        int iC = l70Var.c();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = l70Var.a;
                        Objects.requireNonNull(obj2);
                        int iC0 = mk5.c0(key, value, iC, obj2, l70Var.i(), l70Var.j(), l70Var.k());
                        if (iC0 != -1) {
                            l70Var.f(iC0, iC);
                            l70Var.f--;
                            l70Var.e += 32;
                            break;
                        }
                    }
                }
                break;
            default:
                Map mapB2 = l70Var.b();
                if (mapB2 == null) {
                    if (l70Var.h(obj) != l70.j) {
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i = this.a;
        l70 l70Var = this.b;
        switch (i) {
        }
        return l70Var.size();
    }
}
