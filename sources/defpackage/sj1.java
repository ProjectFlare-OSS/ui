package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sj1 implements Map, Serializable {
    public transient q43 a;
    public transient r43 b;
    public transient s43 c;

    @Override // java.util.Map
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final uj1 entrySet() {
        q43 q43Var = this.a;
        if (q43Var != null) {
            return q43Var;
        }
        t43 t43Var = (t43) this;
        q43 q43Var2 = new q43(t43Var, t43Var.e, t43Var.f);
        this.a = q43Var2;
        return q43Var2;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        s43 s43Var = this.c;
        if (s43Var == null) {
            t43 t43Var = (t43) this;
            s43 s43Var2 = new s43(t43Var.e, 1, t43Var.f);
            this.c = s43Var2;
            s43Var = s43Var2;
        }
        return s43Var.contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        Iterator it = entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((t43) this).size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        r43 r43Var = this.b;
        if (r43Var != null) {
            return r43Var;
        }
        t43 t43Var = (t43) this;
        r43 r43Var2 = new r43(t43Var, new s43(t43Var.e, 0, t43Var.f));
        this.b = r43Var2;
        return r43Var2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int i = ((t43) this).f;
        z34.i(i, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) i) * 8, 1073741824L));
        sb.append('{');
        g54 it = ((q43) entrySet()).iterator();
        boolean z = true;
        while (true) {
            o1 o1Var = (o1) it;
            if (!o1Var.hasNext()) {
                sb.append('}');
                return sb.toString();
            }
            Map.Entry entry = (Map.Entry) o1Var.next();
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        s43 s43Var = this.c;
        if (s43Var != null) {
            return s43Var;
        }
        t43 t43Var = (t43) this;
        s43 s43Var2 = new s43(t43Var.e, 1, t43Var.f);
        this.c = s43Var2;
        return s43Var2;
    }
}
