package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class v35 implements c45, s35 {
    public final HashMap a = new HashMap();

    @Override // defpackage.c45
    public final Boolean a() {
        return Boolean.TRUE;
    }

    @Override // defpackage.s35
    public final c45 b(String str) {
        HashMap map = this.a;
        return map.containsKey(str) ? (c45) map.get(str) : c45.po;
    }

    @Override // defpackage.s35
    public final void d(String str, c45 c45Var) {
        HashMap map = this.a;
        if (c45Var == null) {
            map.remove(str);
        } else {
            map.put(str, c45Var);
        }
    }

    @Override // defpackage.s35
    public final boolean e(String str) {
        return this.a.containsKey(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v35) {
            return this.a.equals(((v35) obj).a);
        }
        return false;
    }

    @Override // defpackage.c45
    public final String h() {
        return "[object Object]";
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.c45
    public final Iterator k() {
        return new r35(this.a.keySet().iterator());
    }

    @Override // defpackage.c45
    public c45 o(String str, k24 k24Var, ArrayList arrayList) {
        return "toString".equals(str) ? new m45(toString()) : s35.c(this, new m45(str), k24Var, arrayList);
    }

    @Override // defpackage.c45
    public final Double p() {
        return Double.valueOf(Double.NaN);
    }

    @Override // defpackage.c45
    public final c45 q() {
        v35 v35Var = new v35();
        for (Map.Entry entry : this.a.entrySet()) {
            boolean z = entry.getValue() instanceof s35;
            HashMap map = v35Var.a;
            if (z) {
                map.put((String) entry.getKey(), (c45) entry.getValue());
            } else {
                map.put((String) entry.getKey(), ((c45) entry.getValue()).q());
            }
        }
        return v35Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        HashMap map = this.a;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                sb.append(String.format("%s: %s,", str, map.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }
}
