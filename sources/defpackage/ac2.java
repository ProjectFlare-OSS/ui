package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ac2 extends k32 {
    public final es2 d;
    public Object e;

    public ac2(es2 es2Var, Object obj, Object obj2) {
        super(0, obj, obj2);
        this.d = es2Var;
        this.e = obj2;
    }

    @Override // defpackage.k32, java.util.Map.Entry
    public final Object getValue() {
        return this.e;
    }

    @Override // defpackage.k32, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        cs2 cs2Var = this.d.a;
        yr2 yr2Var = cs2Var.d;
        Object obj3 = this.b;
        if (!yr2Var.containsKey(obj3)) {
            return obj2;
        }
        boolean z = cs2Var.c;
        if (!z) {
            yr2Var.put(obj3, obj);
        } else {
            if (!z) {
                tk3.h();
                return null;
            }
            d34 d34Var = cs2Var.a[cs2Var.b];
            Object obj4 = d34Var.a[d34Var.c];
            yr2Var.put(obj3, obj);
            cs2Var.d(obj4 != null ? obj4.hashCode() : 0, yr2Var.b, obj4, 0);
        }
        cs2Var.g = yr2Var.d;
        return obj2;
    }
}
