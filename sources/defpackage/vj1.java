package defpackage;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vj1 extends uj1 {
    public final /* synthetic */ int d = 1;
    public final transient Object e;

    public vj1(Object obj) {
        obj.getClass();
        this.e = obj;
    }

    @Override // defpackage.uj1, defpackage.lj1
    public qj1 a() {
        switch (this.d) {
            case 1:
                nj1 nj1Var = qj1.b;
                Object[] objArr = {this.e};
                k85.d(1, objArr);
                return qj1.p(1, objArr);
            default:
                return super.a();
        }
    }

    @Override // defpackage.lj1
    public int b(Object[] objArr) {
        switch (this.d) {
            case 1:
                objArr[0] = this.e;
                return 1;
            default:
                return super.b(objArr);
        }
    }

    @Override // defpackage.lj1, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        int i = this.d;
        Object obj2 = this.e;
        switch (i) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    Collection collection = (Collection) ((t43) ((wj1) obj2).a()).get(key);
                    if (collection != null && collection.contains(value)) {
                        return true;
                    }
                }
                return false;
            default:
                return obj2.equals(obj);
        }
    }

    @Override // defpackage.uj1, java.util.Collection, java.util.Set
    public int hashCode() {
        switch (this.d) {
            case 1:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // defpackage.lj1
    public final boolean k() {
        switch (this.d) {
        }
        return false;
    }

    @Override // defpackage.lj1
    /* JADX INFO: renamed from: o */
    public final g54 iterator() {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 0:
                wj1 wj1Var = (wj1) obj;
                wj1Var.getClass();
                return new tj1(wj1Var);
            default:
                return new tn1(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.d) {
            case 0:
                return ((wj1) this.e).b;
            default:
                return 1;
        }
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        switch (this.d) {
            case 1:
                return "[" + this.e.toString() + ']';
            default:
                return super.toString();
        }
    }

    public vj1(wj1 wj1Var) {
        this.e = wj1Var;
    }
}
