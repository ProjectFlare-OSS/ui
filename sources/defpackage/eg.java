package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eg implements mg {
    public final ArrayList a;

    public eg() {
        this.a = new ArrayList(3);
    }

    public void a(Object obj) {
        if (obj == null) {
            return;
        }
        boolean z = obj instanceof Object[];
        ArrayList arrayList = this.a;
        if (z) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    @Override // defpackage.mg
    public or g() {
        ArrayList arrayList = this.a;
        return ((ds1) arrayList.get(0)).c() ? new dc1(1, arrayList) : new ar2(arrayList);
    }

    @Override // defpackage.mg
    public List h() {
        return this.a;
    }

    @Override // defpackage.mg
    public boolean i() {
        ArrayList arrayList = this.a;
        return arrayList.size() == 1 && ((ds1) arrayList.get(0)).c();
    }

    public eg(ArrayList arrayList) {
        this.a = arrayList;
    }
}
