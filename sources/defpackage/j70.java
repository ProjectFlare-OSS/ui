package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j70 extends v1 {
    public final Object a;
    public int b;
    public final /* synthetic */ l70 c;

    public j70(l70 l70Var, int i) {
        this.c = l70Var;
        Object obj = l70.j;
        this.a = l70Var.j()[i];
        this.b = i;
    }

    public final void a() {
        int i = this.b;
        Object obj = this.a;
        l70 l70Var = this.c;
        if (i != -1 && i < l70Var.size()) {
            if (n95.p(obj, l70Var.j()[this.b])) {
                return;
            }
        }
        Object obj2 = l70.j;
        this.b = l70Var.d(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        l70 l70Var = this.c;
        Map mapB = l70Var.b();
        if (mapB != null) {
            return mapB.get(this.a);
        }
        a();
        int i = this.b;
        if (i == -1) {
            return null;
        }
        return l70Var.k()[i];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        l70 l70Var = this.c;
        Map mapB = l70Var.b();
        Object obj2 = this.a;
        if (mapB != null) {
            return mapB.put(obj2, obj);
        }
        a();
        int i = this.b;
        if (i == -1) {
            l70Var.put(obj2, obj);
            return null;
        }
        Object obj3 = l70Var.k()[i];
        l70Var.k()[this.b] = obj;
        return obj3;
    }
}
