package defpackage;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yr2 extends AbstractMap implements Map, br1 {
    public m51 a = new m51(10);
    public c34 b;
    public Object c;
    public int d;
    public int e;
    public zr2 f;

    public yr2(zr2 zr2Var) {
        this.b = zr2Var.a;
        this.e = zr2Var.b;
        this.f = zr2Var;
    }

    public final zr2 a() {
        c34 c34Var = this.b;
        zr2 zr2Var = this.f;
        if (c34Var != zr2Var.a) {
            this.a = new m51(10);
            zr2Var = new zr2(this.b, this.e);
        }
        this.f = zr2Var;
        return zr2Var;
    }

    public final boolean b(Object obj) {
        return this.b.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public final Object c(Object obj) {
        return this.b.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.b = c34.e;
        f(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof xy2) {
            return b((xy2) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof y74) {
            return super.containsValue((y74) obj);
        }
        return false;
    }

    public final Object d(Object obj) {
        this.c = null;
        c34 c34VarN = this.b.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (c34VarN == null) {
            c34VarN = c34.e;
        }
        this.b = c34VarN;
        return this.c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new ds2(0, this);
    }

    public final void f(int i) {
        this.e = i;
        this.d++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof xy2) {
            return (y74) c((xy2) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof xy2) ? obj2 : (y74) super.getOrDefault((xy2) obj, (y74) obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new ds2(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.c = null;
        this.b = this.b.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        as2 as2VarA = null;
        as2 as2Var = map instanceof as2 ? (as2) map : null;
        if (as2Var == null) {
            yr2 yr2Var = map instanceof yr2 ? (yr2) map : null;
            if (yr2Var != null) {
                as2VarA = yr2Var.a();
            }
        } else {
            as2VarA = as2Var;
        }
        if (as2VarA == null) {
            super.putAll(map);
            return;
        }
        tn0 tn0Var = new tn0();
        tn0Var.a = 0;
        int i = this.e;
        c34 c34Var = this.b;
        c34 c34Var2 = as2VarA.a;
        c34Var2.getClass();
        this.b = c34Var.m(c34Var2, 0, tn0Var, this);
        int i2 = (as2VarA.b + i) - tn0Var.a;
        if (i != i2) {
            f(i2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i = this.e;
        c34 c34VarO = this.b.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (c34VarO == null) {
            c34VarO = c34.e;
        }
        this.b = c34VarO;
        return i != this.e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new h32(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof xy2) {
            return (y74) d((xy2) obj);
        }
        return null;
    }
}
