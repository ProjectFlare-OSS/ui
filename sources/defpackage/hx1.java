package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hx1 extends AbstractSet {
    public final /* synthetic */ int a;
    public final /* synthetic */ jx1 b;

    public /* synthetic */ hx1(jx1 jx1Var, int i) {
        this.a = i;
        this.b = jx1Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.a;
        jx1 jx1Var = this.b;
        switch (i) {
            case 0:
                jx1Var.clear();
                break;
            default:
                jx1Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        ix1 ix1VarA;
        int i = this.a;
        jx1 jx1Var = this.b;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                ix1 ix1Var = null;
                if (key != null) {
                    try {
                        ix1VarA = jx1Var.a(key, false);
                    } catch (ClassCastException unused) {
                        ix1VarA = null;
                    }
                    break;
                } else {
                    ix1VarA = null;
                }
                if (ix1VarA != null && Objects.equals(ix1VarA.h, entry.getValue())) {
                    ix1Var = ix1VarA;
                }
                return ix1Var != null;
            default:
                return jx1Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.a;
        jx1 jx1Var = this.b;
        switch (i) {
            case 0:
                return new gx1(jx1Var, 0);
            default:
                return new gx1(jx1Var, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        ix1 ix1VarA;
        int i = this.a;
        ix1 ix1VarA2 = null;
        jx1 jx1Var = this.b;
        switch (i) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    if (key != null) {
                        try {
                            ix1VarA = jx1Var.a(key, false);
                        } catch (ClassCastException unused) {
                            ix1VarA = null;
                        }
                    } else {
                        ix1VarA = null;
                    }
                    if (ix1VarA != null && Objects.equals(ix1VarA.h, entry.getValue())) {
                        ix1VarA2 = ix1VarA;
                    }
                    if (ix1VarA2 != null) {
                        jx1Var.c(ix1VarA2, true);
                        break;
                    }
                    break;
                }
                break;
            default:
                if (obj != null) {
                    try {
                        ix1VarA2 = jx1Var.a(obj, false);
                        break;
                    } catch (ClassCastException unused2) {
                    }
                }
                if (ix1VarA2 != null) {
                    jx1Var.c(ix1VarA2, true);
                }
                if (ix1VarA2 != null) {
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i = this.a;
        jx1 jx1Var = this.b;
        switch (i) {
        }
        return jx1Var.d;
    }
}
