package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g32 extends a2 {
    public final /* synthetic */ int a;
    public final f32 b;

    public /* synthetic */ g32(f32 f32Var, int i) {
        this.a = i;
        this.b = f32Var;
    }

    @Override // defpackage.a2
    public final int a() {
        switch (this.a) {
        }
        return this.b.i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.a) {
            case 0:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int i = this.a;
        collection.getClass();
        switch (i) {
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
        int i = this.a;
        f32 f32Var = this.b;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                f32Var.getClass();
                int iH = f32Var.h(entry.getKey());
                if (iH < 0) {
                    return false;
                }
                Object[] objArr = f32Var.b;
                objArr.getClass();
                return um1.d(objArr[iH], entry.getValue());
            default:
                return f32Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.a) {
            case 0:
                collection.getClass();
                return this.b.f(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.a) {
        }
        return this.b.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.a;
        f32 f32Var = this.b;
        switch (i) {
            case 0:
                f32Var.getClass();
                return new c32(f32Var, 0);
            default:
                f32Var.getClass();
                return new c32(f32Var, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i = this.a;
        f32 f32Var = this.b;
        switch (i) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    f32Var.getClass();
                    f32Var.c();
                    int iH = f32Var.h(entry.getKey());
                    if (iH >= 0) {
                        Object[] objArr = f32Var.b;
                        objArr.getClass();
                        if (um1.d(objArr[iH], entry.getValue())) {
                            f32Var.l(iH);
                        }
                    }
                }
                break;
            default:
                f32Var.c();
                int iH2 = f32Var.h(obj);
                if (iH2 >= 0) {
                    f32Var.l(iH2);
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        int i = this.a;
        f32 f32Var = this.b;
        collection.getClass();
        switch (i) {
            case 0:
                f32Var.c();
                break;
            default:
                f32Var.c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        int i = this.a;
        f32 f32Var = this.b;
        collection.getClass();
        switch (i) {
            case 0:
                f32Var.c();
                break;
            default:
                f32Var.c();
                break;
        }
        return super.retainAll(collection);
    }
}
