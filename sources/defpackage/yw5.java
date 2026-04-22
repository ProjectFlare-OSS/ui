package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yw5 implements gx5 {
    public final kt5 a;
    public final ba5 b;

    public yw5(ba5 ba5Var, kt5 kt5Var) {
        y95 y95Var = av5.a;
        this.b = ba5Var;
        this.a = kt5Var;
    }

    @Override // defpackage.gx5
    public final void a(Object obj) {
        this.b.getClass();
        lx5 lx5Var = ((lv5) obj).zzc;
        if (lx5Var.d) {
            lx5Var.d = false;
        }
        y95 y95Var = av5.a;
        throw s82.n(obj);
    }

    @Override // defpackage.gx5
    public final void b(Object obj, Object obj2) {
        hx5.o(obj, obj2);
    }

    @Override // defpackage.gx5
    public final boolean c(lv5 lv5Var, lv5 lv5Var2) {
        return lv5Var.zzc.equals(lv5Var2.zzc);
    }

    @Override // defpackage.gx5
    public final boolean d(Object obj) {
        throw s82.n(obj);
    }

    @Override // defpackage.gx5
    public final int e(kt5 kt5Var) {
        lx5 lx5Var = ((lv5) kt5Var).zzc;
        int i = lx5Var.c;
        if (i != -1) {
            return i;
        }
        lx5Var.c = 0;
        return 0;
    }

    @Override // defpackage.gx5
    public final void f(Object obj, c65 c65Var) {
        throw s82.n(obj);
    }

    @Override // defpackage.gx5
    public final int g(lv5 lv5Var) {
        lv5Var.zzc.getClass();
        return 506991;
    }

    @Override // defpackage.gx5
    public final lv5 h() {
        kt5 kt5Var = this.a;
        if (kt5Var instanceof lv5) {
            return (lv5) ((lv5) kt5Var).f(4);
        }
        iv5 iv5Var = (iv5) ((lv5) kt5Var).f(5);
        boolean zE = iv5Var.b.e();
        lv5 lv5Var = iv5Var.b;
        if (!zE) {
            return lv5Var;
        }
        lv5Var.getClass();
        ax5.c.a(lv5Var.getClass()).a(lv5Var);
        lv5Var.j();
        return iv5Var.b;
    }
}
