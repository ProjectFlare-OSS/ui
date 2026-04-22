package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xl extends ul3 implements Map {
    public sl d;
    public ul e;
    public wl f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xl(ul3 ul3Var) {
        super(0);
        int i = ul3Var.c;
        b(this.c + i);
        if (this.c != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(ul3Var.g(i2), ul3Var.j(i2));
            }
        } else if (i > 0) {
            bm.W(0, 0, i, ul3Var.a, this.a);
            bm.X(0, 0, i << 1, ul3Var.b, this.b);
            this.c = i;
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        sl slVar = this.d;
        if (slVar != null) {
            return slVar;
        }
        sl slVar2 = new sl(0, this);
        this.d = slVar2;
        return slVar2;
    }

    public final boolean k(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    public final Set keySet() {
        ul ulVar = this.e;
        if (ulVar != null) {
            return ulVar;
        }
        ul ulVar2 = new ul(this);
        this.e = ulVar2;
        return ulVar2;
    }

    public final boolean l(Collection collection) {
        int i = this.c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.c;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.c);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        wl wlVar = this.f;
        if (wlVar != null) {
            return wlVar;
        }
        wl wlVar2 = new wl(this);
        this.f = wlVar2;
        return wlVar2;
    }

    public xl() {
        super(0);
    }
}
