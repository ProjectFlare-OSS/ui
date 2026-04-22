package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p35 implements c45, s35 {
    public final String a;
    public final HashMap b = new HashMap();

    public p35(String str) {
        this.a = str;
    }

    @Override // defpackage.c45
    public final Boolean a() {
        return Boolean.TRUE;
    }

    @Override // defpackage.s35
    public final c45 b(String str) {
        HashMap map = this.b;
        return map.containsKey(str) ? (c45) map.get(str) : c45.po;
    }

    @Override // defpackage.s35
    public final void d(String str, c45 c45Var) {
        HashMap map = this.b;
        if (c45Var == null) {
            map.remove(str);
        } else {
            map.put(str, c45Var);
        }
    }

    @Override // defpackage.s35
    public final boolean e(String str) {
        return this.b.containsKey(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p35)) {
            return false;
        }
        p35 p35Var = (p35) obj;
        String str = this.a;
        if (str != null) {
            return str.equals(p35Var.a);
        }
        return false;
    }

    public abstract c45 f(k24 k24Var, List list);

    @Override // defpackage.c45
    public final String h() {
        return this.a;
    }

    public final int hashCode() {
        String str = this.a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // defpackage.c45
    public final Iterator k() {
        return new r35(this.b.keySet().iterator());
    }

    @Override // defpackage.c45
    public final c45 o(String str, k24 k24Var, ArrayList arrayList) {
        return "toString".equals(str) ? new m45(this.a) : s35.c(this, new m45(str), k24Var, arrayList);
    }

    @Override // defpackage.c45
    public final Double p() {
        return Double.valueOf(Double.NaN);
    }

    @Override // defpackage.c45
    public c45 q() {
        return this;
    }
}
