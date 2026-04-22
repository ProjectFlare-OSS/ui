package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a35 implements Iterable, c45, s35 {
    public final TreeMap a;
    public final TreeMap b;

    public a35(List list) {
        this();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                v(i, (c45) list.get(i));
            }
        }
    }

    @Override // defpackage.c45
    public final Boolean a() {
        return Boolean.TRUE;
    }

    @Override // defpackage.s35
    public final c45 b(String str) {
        c45 c45Var;
        return "length".equals(str) ? new m35(Double.valueOf(t())) : (!e(str) || (c45Var = (c45) this.b.get(str)) == null) ? c45.po : c45Var;
    }

    @Override // defpackage.s35
    public final void d(String str, c45 c45Var) {
        TreeMap treeMap = this.b;
        if (c45Var == null) {
            treeMap.remove(str);
        } else {
            treeMap.put(str, c45Var);
        }
    }

    @Override // defpackage.s35
    public final boolean e(String str) {
        return "length".equals(str) || this.b.containsKey(str);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a35)) {
            return false;
        }
        a35 a35Var = (a35) obj;
        if (t() != a35Var.t()) {
            return false;
        }
        TreeMap treeMap = this.a;
        if (treeMap.isEmpty()) {
            return a35Var.a.isEmpty();
        }
        for (int iIntValue = ((Integer) treeMap.firstKey()).intValue(); iIntValue <= ((Integer) treeMap.lastKey()).intValue(); iIntValue++) {
            if (!u(iIntValue).equals(a35Var.u(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.c45
    public final String h() {
        return z(",");
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new i45(2, this);
    }

    @Override // defpackage.c45
    public final Iterator k() {
        return new dw2(this, this.a.keySet().iterator(), this.b.keySet().iterator());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02dc, code lost:
    
        if (defpackage.sg0.j0(r7, r2, (defpackage.a45) r0, java.lang.Boolean.FALSE, java.lang.Boolean.TRUE).t() == r7.t()) goto L168;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x071f  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x07fa  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0812  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01fe  */
    @Override // defpackage.c45
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.c45 o(java.lang.String r37, defpackage.k24 r38, java.util.ArrayList r39) {
        /*
            Method dump skipped, instruction units count: 2156
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a35.o(java.lang.String, k24, java.util.ArrayList):c45");
    }

    @Override // defpackage.c45
    public final Double p() {
        TreeMap treeMap = this.a;
        return treeMap.size() == 1 ? u(0).p() : treeMap.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    @Override // defpackage.c45
    public final c45 q() {
        a35 a35Var = new a35();
        for (Map.Entry entry : this.a.entrySet()) {
            boolean z = entry.getValue() instanceof s35;
            TreeMap treeMap = a35Var.a;
            if (z) {
                treeMap.put((Integer) entry.getKey(), (c45) entry.getValue());
            } else {
                treeMap.put((Integer) entry.getKey(), ((c45) entry.getValue()).q());
            }
        }
        return a35Var;
    }

    public final List r() {
        ArrayList arrayList = new ArrayList(t());
        for (int i = 0; i < t(); i++) {
            arrayList.add(u(i));
        }
        return arrayList;
    }

    public final Iterator s() {
        return this.a.keySet().iterator();
    }

    public final int t() {
        TreeMap treeMap = this.a;
        if (treeMap.isEmpty()) {
            return 0;
        }
        return ((Integer) treeMap.lastKey()).intValue() + 1;
    }

    public final String toString() {
        return z(",");
    }

    public final c45 u(int i) {
        c45 c45Var;
        if (i < t()) {
            return (!w(i) || (c45Var = (c45) this.a.get(Integer.valueOf(i))) == null) ? c45.po : c45Var;
        }
        ki4.o("Attempting to get element outside of current array");
        return null;
    }

    public final void v(int i, c45 c45Var) {
        if (i > 32468) {
            xw.p("Array too large");
            return;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
            sb.append("Out of bounds index: ");
            sb.append(i);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        TreeMap treeMap = this.a;
        if (c45Var == null) {
            treeMap.remove(Integer.valueOf(i));
        } else {
            treeMap.put(Integer.valueOf(i), c45Var);
        }
    }

    public final boolean w(int i) {
        if (i >= 0) {
            TreeMap treeMap = this.a;
            if (i <= ((Integer) treeMap.lastKey()).intValue()) {
                return treeMap.containsKey(Integer.valueOf(i));
            }
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
        sb.append("Out of bounds index: ");
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final void y(int i) {
        TreeMap treeMap = this.a;
        int iIntValue = ((Integer) treeMap.lastKey()).intValue();
        if (i > iIntValue || i < 0) {
            return;
        }
        treeMap.remove(Integer.valueOf(i));
        if (i == iIntValue) {
            int i2 = i - 1;
            Integer numValueOf = Integer.valueOf(i2);
            if (treeMap.containsKey(numValueOf) || i2 < 0) {
                return;
            }
            treeMap.put(numValueOf, c45.po);
            return;
        }
        while (true) {
            i++;
            if (i > ((Integer) treeMap.lastKey()).intValue()) {
                return;
            }
            Integer numValueOf2 = Integer.valueOf(i);
            c45 c45Var = (c45) treeMap.get(numValueOf2);
            if (c45Var != null) {
                treeMap.put(Integer.valueOf(i - 1), c45Var);
                treeMap.remove(numValueOf2);
            }
        }
    }

    public final String z(String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        if (!this.a.isEmpty()) {
            int i = 0;
            while (true) {
                str2 = str == null ? "" : str;
                if (i >= t()) {
                    break;
                }
                c45 c45VarU = u(i);
                sb.append(str2);
                if (!(c45VarU instanceof o45) && !(c45VarU instanceof w35)) {
                    sb.append(c45VarU.h());
                }
                i++;
            }
            sb.delete(0, str2.length());
        }
        return sb.toString();
    }

    public a35() {
        this.a = new TreeMap();
        this.b = new TreeMap();
    }
}
