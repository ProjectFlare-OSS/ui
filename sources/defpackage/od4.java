package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class od4 implements zn0 {
    public int a;
    public ad0 b;
    public ib3 c;
    public int d;
    public final dp0 e = new dp0(this);
    public int f = 0;
    public boolean g = false;
    public final do0 h = new do0(this);
    public final do0 i = new do0(this);
    public int j = 1;

    public od4(ad0 ad0Var) {
        this.b = ad0Var;
    }

    public static void b(do0 do0Var, do0 do0Var2, int i) {
        do0Var.l.add(do0Var2);
        do0Var.f = i;
        do0Var2.k.add(do0Var);
    }

    public static do0 h(ic0 ic0Var) {
        ic0 ic0Var2 = ic0Var.f;
        if (ic0Var2 == null) {
            return null;
        }
        ad0 ad0Var = ic0Var2.d;
        int iQ = nm4.q(ic0Var2.e);
        if (iQ == 1) {
            return ad0Var.d.h;
        }
        if (iQ == 2) {
            return ad0Var.e.h;
        }
        if (iQ == 3) {
            return ad0Var.d.i;
        }
        if (iQ == 4) {
            return ad0Var.e.i;
        }
        if (iQ != 5) {
            return null;
        }
        return ad0Var.e.k;
    }

    public static do0 i(ic0 ic0Var, int i) {
        ic0 ic0Var2 = ic0Var.f;
        if (ic0Var2 == null) {
            return null;
        }
        ad0 ad0Var = ic0Var2.d;
        od4 od4Var = i == 0 ? ad0Var.d : ad0Var.e;
        int iQ = nm4.q(ic0Var2.e);
        if (iQ == 1 || iQ == 2) {
            return od4Var.h;
        }
        if (iQ == 3 || iQ == 4) {
            return od4Var.i;
        }
        return null;
    }

    public final void c(do0 do0Var, do0 do0Var2, int i, dp0 dp0Var) {
        do0Var.l.add(do0Var2);
        do0Var.l.add(this.e);
        do0Var.h = i;
        do0Var.i = dp0Var;
        do0Var2.k.add(do0Var);
        dp0Var.k.add(do0Var);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i, int i2) {
        ad0 ad0Var = this.b;
        if (i2 == 0) {
            int i3 = ad0Var.v;
            int iMax = Math.max(ad0Var.u, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax != i) {
                return iMax;
            }
        } else {
            int i4 = ad0Var.y;
            int iMax2 = Math.max(ad0Var.x, i);
            if (i4 > 0) {
                iMax2 = Math.min(i4, i);
            }
            if (iMax2 != i) {
                return iMax2;
            }
        }
        return i;
    }

    public long j() {
        if (this.e.j) {
            return r2.g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(defpackage.ic0 r12, defpackage.ic0 r13, int r14) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od4.l(ic0, ic0, int):void");
    }
}
