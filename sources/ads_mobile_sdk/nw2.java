package ads_mobile_sdk;

import defpackage.ki4;
import defpackage.qp4;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nw2 extends AbstractMap {
    public Object[] a;
    public int b;
    public Map c;
    public boolean d;
    public volatile mw2 e;
    public Map f;

    public nw2() {
        Map map = Collections.EMPTY_MAP;
        this.c = map;
        this.f = map;
    }

    public static qp4 d() {
        return new qp4();
    }

    public final Object a(Comparable comparable, Object obj) {
        a();
        int iA = a(comparable);
        if (iA >= 0) {
            kw2 kw2Var = (kw2) this.a[iA];
            kw2Var.c.a();
            Object obj2 = kw2Var.b;
            kw2Var.b = obj;
            return obj2;
        }
        a();
        if (this.a == null) {
            this.a = new Object[16];
        }
        int i = -(iA + 1);
        if (i >= 16) {
            return c().put(comparable, obj);
        }
        int i2 = this.b;
        if (i2 == 16) {
            kw2 kw2Var2 = (kw2) this.a[15];
            this.b = i2 - 1;
            c().put(kw2Var2.a, kw2Var2.b);
        }
        Object[] objArr = this.a;
        System.arraycopy(objArr, i, objArr, i + 1, (objArr.length - i) - 1);
        this.a[i] = new kw2(this, comparable, obj);
        this.b++;
        return null;
    }

    public final Object b(int i) {
        a();
        Object[] objArr = this.a;
        Object obj = ((kw2) objArr[i]).b;
        System.arraycopy(objArr, i + 1, objArr, i, (this.b - i) - 1);
        this.b--;
        if (!this.c.isEmpty()) {
            Iterator it = c().entrySet().iterator();
            Object[] objArr2 = this.a;
            int i2 = this.b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i2] = new kw2(this, (Comparable) entry.getKey(), entry.getValue());
            this.b++;
            it.remove();
        }
        return obj;
    }

    public final SortedMap c() {
        a();
        if (this.c.isEmpty() && !(this.c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.c = treeMap;
            this.f = treeMap.descendingMap();
        }
        return (SortedMap) this.c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        a();
        if (this.b != 0) {
            this.a = null;
            this.b = 0;
        }
        if (this.c.isEmpty()) {
            return;
        }
        this.c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.e == null) {
            this.e = new mw2(this);
        }
        return this.e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nw2)) {
            return super.equals(obj);
        }
        nw2 nw2Var = (nw2) obj;
        int size = this.c.size() + this.b;
        if (size != nw2Var.c.size() + nw2Var.b) {
            return false;
        }
        int i = this.b;
        if (i != nw2Var.b) {
            return entrySet().equals(nw2Var.entrySet());
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (!a(i2).equals(nw2Var.a(i2))) {
                return false;
            }
        }
        if (i != size) {
            return this.c.equals(nw2Var.c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((kw2) this.a[iA]).b : this.c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i = this.b;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += this.a[i2].hashCode();
        }
        return this.c.size() > 0 ? this.c.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        a();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return b(iA);
        }
        if (this.c.isEmpty()) {
            return null;
        }
        return this.c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.c.size() + this.b;
    }

    public final Set b() {
        if (this.c.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        return this.c.entrySet();
    }

    public final void a() {
        if (this.d) {
            ki4.r();
        }
    }

    public final kw2 a(int i) {
        if (i < this.b) {
            return (kw2) this.a[i];
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(java.lang.Comparable r5) {
        /*
            r4 = this;
            int r0 = r4.b
            int r1 = r0 + (-1)
            if (r1 < 0) goto L1b
            java.lang.Object[] r2 = r4.a
            r2 = r2[r1]
            ads_mobile_sdk.kw2 r2 = (ads_mobile_sdk.kw2) r2
            java.lang.Comparable r2 = r2.a
            int r2 = r5.compareTo(r2)
            if (r2 <= 0) goto L18
            int r0 = r0 + 1
        L16:
            int r4 = -r0
            return r4
        L18:
            if (r2 != 0) goto L1b
            return r1
        L1b:
            r0 = 0
        L1c:
            if (r0 > r1) goto L39
            int r2 = r0 + r1
            int r2 = r2 / 2
            java.lang.Object[] r3 = r4.a
            r3 = r3[r2]
            ads_mobile_sdk.kw2 r3 = (ads_mobile_sdk.kw2) r3
            java.lang.Comparable r3 = r3.a
            int r3 = r5.compareTo(r3)
            if (r3 >= 0) goto L33
            int r1 = r2 + (-1)
            goto L1c
        L33:
            if (r3 <= 0) goto L38
            int r0 = r2 + 1
            goto L1c
        L38:
            return r2
        L39:
            int r0 = r0 + 1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.nw2.a(java.lang.Comparable):int");
    }
}
