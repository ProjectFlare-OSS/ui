package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mr implements lr {
    public final List a;
    public ds1 c = null;
    public float d = -1.0f;
    public ds1 b = a(0.0f);

    public mr(List list) {
        this.a = list;
    }

    public final ds1 a(float f) {
        List list = this.a;
        ds1 ds1Var = (ds1) list.get(list.size() - 1);
        if (f >= ds1Var.b()) {
            return ds1Var;
        }
        for (int size = list.size() - 2; size >= 1; size--) {
            ds1 ds1Var2 = (ds1) list.get(size);
            if (this.b != ds1Var2 && f >= ds1Var2.b() && f < ds1Var2.a()) {
                return ds1Var2;
            }
        }
        return (ds1) list.get(0);
    }

    @Override // defpackage.lr
    public final boolean d(float f) {
        ds1 ds1Var = this.c;
        ds1 ds1Var2 = this.b;
        if (ds1Var == ds1Var2 && this.d == f) {
            return true;
        }
        this.c = ds1Var2;
        this.d = f;
        return false;
    }

    @Override // defpackage.lr
    public final ds1 f() {
        return this.b;
    }

    @Override // defpackage.lr
    public final boolean g(float f) {
        ds1 ds1Var = this.b;
        if (f >= ds1Var.b() && f < ds1Var.a()) {
            return !this.b.c();
        }
        this.b = a(f);
        return true;
    }

    @Override // defpackage.lr
    public final float i() {
        return ((ds1) this.a.get(r1.size() - 1)).a();
    }

    @Override // defpackage.lr
    public final boolean isEmpty() {
        return false;
    }

    @Override // defpackage.lr
    public final float j() {
        return ((ds1) this.a.get(0)).b();
    }
}
