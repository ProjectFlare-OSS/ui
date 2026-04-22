package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class zb3 implements Iterable {
    public wb3 a;
    public wb3 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public wb3 a(Object obj) {
        wb3 wb3Var = this.a;
        while (wb3Var != null && !wb3Var.a.equals(obj)) {
            wb3Var = wb3Var.c;
        }
        return wb3Var;
    }

    public Object b(Object obj) {
        wb3 wb3VarA = a(obj);
        if (wb3VarA == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((yb3) it.next()).a(wb3VarA);
            }
        }
        wb3 wb3Var = wb3VarA.d;
        wb3 wb3Var2 = wb3VarA.c;
        if (wb3Var != null) {
            wb3Var.c = wb3Var2;
        } else {
            this.a = wb3Var2;
        }
        wb3 wb3Var3 = wb3VarA.c;
        if (wb3Var3 != null) {
            wb3Var3.d = wb3Var;
        } else {
            this.b = wb3Var;
        }
        wb3VarA.c = null;
        wb3VarA.d = null;
        return wb3VarA.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
    
        if (((defpackage.vb3) r6).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 1
            if (r6 != r5) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof defpackage.zb3
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            zb3 r6 = (defpackage.zb3) r6
            int r1 = r5.d
            int r3 = r6.d
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r5 = r5.iterator()
            java.util.Iterator r6 = r6.iterator()
        L1b:
            r1 = r5
            vb3 r1 = (defpackage.vb3) r1
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L44
            r3 = r6
            vb3 r3 = (defpackage.vb3) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            java.lang.Object r1 = r1.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r3 = r3.next()
            if (r1 != 0) goto L3b
            if (r3 != 0) goto L43
        L3b:
            if (r1 == 0) goto L1b
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L1b
        L43:
            return r2
        L44:
            boolean r5 = r1.hasNext()
            if (r5 != 0) goto L53
            vb3 r6 = (defpackage.vb3) r6
            boolean r5 = r6.hasNext()
            if (r5 != 0) goto L53
            return r0
        L53:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb3.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            vb3 vb3Var = (vb3) it;
            if (!vb3Var.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) vb3Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        vb3 vb3Var = new vb3(this.a, this.b, 0);
        this.c.put(vb3Var, Boolean.FALSE);
        return vb3Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            vb3 vb3Var = (vb3) it;
            if (!vb3Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) vb3Var.next()).toString());
            if (vb3Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
