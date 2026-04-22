package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ou1 extends f2 implements qu1 {
    public final ArrayList b;

    static {
        new ou1(10).a = false;
    }

    public ou1(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        a();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.f2, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        a();
        if (collection instanceof qu1) {
            collection = ((qu1) collection).l();
        }
        boolean zAddAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // defpackage.f2
    public final f2 b(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            m23.h();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new ou1(arrayList2);
    }

    @Override // defpackage.f2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        a();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof iy)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, mm1.a);
            if (g74.a.V(bArr, 0, bArr.length) == 0) {
                arrayList.set(i, str);
            }
            return str;
        }
        iy iyVar = (iy) obj;
        String str2 = iyVar.size() == 0 ? "" : new String(iyVar.b, iyVar.e(), iyVar.size(), mm1.a);
        int iE = iyVar.e();
        if (g74.a.V(iyVar.b, iE, iyVar.size() + iE) == 0) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // defpackage.qu1
    public final List l() {
        return Collections.unmodifiableList(this.b);
    }

    @Override // defpackage.qu1
    public final void m(iy iyVar) {
        a();
        this.b.add(iyVar);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.f2, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        a();
        Object objRemove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof iy)) {
            return new String((byte[]) objRemove, mm1.a);
        }
        iy iyVar = (iy) objRemove;
        return iyVar.size() == 0 ? "" : new String(iyVar.b, iyVar.e(), iyVar.size(), mm1.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        a();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof iy)) {
            return new String((byte[]) obj2, mm1.a);
        }
        iy iyVar = (iy) obj2;
        return iyVar.size() == 0 ? "" : new String(iyVar.b, iyVar.e(), iyVar.size(), mm1.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // defpackage.qu1
    public final qu1 x() {
        return this.a ? new j54(this) : this;
    }

    public ou1(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // defpackage.f2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
