package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hr5 implements pr5 {
    public final fn5 a;
    public final ba5 b;

    public hr5(ba5 ba5Var, fn5 fn5Var) {
        ba5 ba5Var2 = so5.a;
        this.b = ba5Var;
        this.a = fn5Var;
    }

    @Override // defpackage.pr5
    public final void a(Object obj, Object obj2) {
        sr5.b(obj, obj2);
    }

    @Override // defpackage.pr5
    public final boolean b(Object obj) {
        throw s82.n(obj);
    }

    @Override // defpackage.pr5
    public final int c(fn5 fn5Var) {
        ks5 ks5Var = ((mp5) fn5Var).zzc;
        int i = ks5Var.d;
        if (i != -1) {
            return i;
        }
        int iX = 0;
        for (int i2 = 0; i2 < ks5Var.a; i2++) {
            int i3 = ks5Var.b[i2] >>> 3;
            bo5 bo5Var = (bo5) ks5Var.c[i2];
            int iS = fo5.s(8);
            int iS2 = fo5.s(i3) + fo5.s(16);
            int iS3 = fo5.s(24);
            int iD = bo5Var.d();
            iX += iS + iS + iS2 + pk4.x(iD, iD, iS3);
        }
        ks5Var.d = iX;
        return iX;
    }

    @Override // defpackage.pr5
    public final int d(mp5 mp5Var) {
        return mp5Var.zzc.hashCode();
    }

    @Override // defpackage.pr5
    public final void e(Object obj) {
        this.b.getClass();
        ks5 ks5Var = ((mp5) obj).zzc;
        if (ks5Var.e) {
            ks5Var.e = false;
        }
        ba5 ba5Var = so5.a;
        throw s82.n(obj);
    }

    @Override // defpackage.pr5
    public final mp5 f() {
        fn5 fn5Var = this.a;
        if (fn5Var instanceof mp5) {
            return (mp5) ((mp5) fn5Var).n(4);
        }
        gp5 gp5Var = (gp5) ((mp5) fn5Var).n(5);
        boolean zE = gp5Var.b.e();
        mp5 mp5Var = gp5Var.b;
        if (!zE) {
            return mp5Var;
        }
        mp5Var.getClass();
        kr5.c.a(mp5Var.getClass()).e(mp5Var);
        mp5Var.f();
        return gp5Var.b;
    }

    @Override // defpackage.pr5
    public final void g(Object obj, byte[] bArr, int i, int i2, pl plVar) {
        mp5 mp5Var = (mp5) obj;
        if (mp5Var.zzc == ks5.f) {
            mp5Var.zzc = ks5.a();
        }
        throw s82.n(obj);
    }

    @Override // defpackage.pr5
    public final void h(Object obj, v15 v15Var) {
        throw s82.n(obj);
    }

    @Override // defpackage.pr5
    public final boolean i(mp5 mp5Var, mp5 mp5Var2) {
        return mp5Var.zzc.equals(mp5Var2.zzc);
    }
}
