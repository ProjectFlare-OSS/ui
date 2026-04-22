package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class og5 implements eh5 {
    public final cb5 a;
    public final ba5 b;

    public og5(ba5 ba5Var, cb5 cb5Var) {
        aa5 aa5Var = uc5.a;
        this.b = ba5Var;
        this.a = cb5Var;
    }

    @Override // defpackage.eh5
    public final gd5 a() {
        cb5 cb5Var = this.a;
        if (cb5Var instanceof gd5) {
            return (gd5) ((gd5) cb5Var).j(4);
        }
        dd5 dd5Var = (dd5) ((gd5) cb5Var).j(5);
        boolean zH = dd5Var.b.h();
        gd5 gd5Var = dd5Var.b;
        if (!zH) {
            return gd5Var;
        }
        gd5Var.getClass();
        vg5.c.a(gd5Var.getClass()).c(gd5Var);
        gd5Var.e();
        return dd5Var.b;
    }

    @Override // defpackage.eh5
    public final boolean b(Object obj) {
        throw s82.n(obj);
    }

    @Override // defpackage.eh5
    public final void c(Object obj) {
        this.b.getClass();
        ii5 ii5Var = ((gd5) obj).zzc;
        if (ii5Var.e) {
            ii5Var.e = false;
        }
        aa5 aa5Var = uc5.a;
        throw s82.n(obj);
    }

    @Override // defpackage.eh5
    public final int d(gd5 gd5Var) {
        return gd5Var.zzc.hashCode();
    }

    @Override // defpackage.eh5
    public final void e(Object obj, c65 c65Var) {
        throw s82.n(obj);
    }

    @Override // defpackage.eh5
    public final int f(cb5 cb5Var) {
        ii5 ii5Var = ((gd5) cb5Var).zzc;
        int i = ii5Var.d;
        if (i != -1) {
            return i;
        }
        int iV = 0;
        for (int i2 = 0; i2 < ii5Var.a; i2++) {
            int i3 = ii5Var.b[i2] >>> 3;
            rb5 rb5Var = (rb5) ii5Var.c[i2];
            int iO = yb5.o(8);
            int iO2 = yb5.o(i3) + yb5.o(16);
            int iO3 = yb5.o(24);
            int iE = rb5Var.e();
            iV += iO + iO + iO2 + pk4.v(iE, iE, iO3);
        }
        ii5Var.d = iV;
        return iV;
    }

    @Override // defpackage.eh5
    public final void g(Object obj, byte[] bArr, int i, int i2, pl plVar) {
        gd5 gd5Var = (gd5) obj;
        if (gd5Var.zzc == ii5.f) {
            gd5Var.zzc = ii5.b();
        }
        throw s82.n(obj);
    }

    @Override // defpackage.eh5
    public final void h(Object obj, Object obj2) {
        gh5.p(obj, obj2);
    }

    @Override // defpackage.eh5
    public final boolean i(gd5 gd5Var, gd5 gd5Var2) {
        return gd5Var.zzc.equals(gd5Var2.zzc);
    }
}
