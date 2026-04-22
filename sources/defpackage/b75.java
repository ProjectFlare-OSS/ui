package defpackage;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b75 extends e65 implements Set {
    public transient k65 b;

    @Override // defpackage.e65
    public k65 d() {
        k65 k65Var = this.b;
        if (k65Var != null) {
            return k65Var;
        }
        k65 k65VarO = o();
        this.b = k65VarO;
        return k65VarO;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    public k65 o() {
        Object[] array = toArray(e65.a);
        h65 h65Var = k65.b;
        return k65.p(array.length, array);
    }
}
