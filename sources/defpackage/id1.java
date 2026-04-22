package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class id1 extends od4 {
    @Override // defpackage.zn0
    public final void a(zn0 zn0Var) {
        do0 do0Var = this.h;
        if (do0Var.c && !do0Var.j) {
            do0Var.d((int) ((((do0) do0Var.l.get(0)).g * ((hd1) this.b).p0) + 0.5f));
        }
    }

    @Override // defpackage.od4
    public final void d() {
        ad0 ad0Var = this.b;
        hd1 hd1Var = (hd1) ad0Var;
        int i = hd1Var.q0;
        int i2 = hd1Var.r0;
        int i3 = hd1Var.t0;
        do0 do0Var = this.h;
        if (i3 == 1) {
            if (i != -1) {
                do0Var.l.add(ad0Var.S.d.h);
                this.b.S.d.h.k.add(do0Var);
                do0Var.f = i;
            } else if (i2 != -1) {
                do0Var.l.add(ad0Var.S.d.i);
                this.b.S.d.i.k.add(do0Var);
                do0Var.f = -i2;
            } else {
                do0Var.b = true;
                do0Var.l.add(ad0Var.S.d.i);
                this.b.S.d.i.k.add(do0Var);
            }
            m(this.b.d.h);
            m(this.b.d.i);
            return;
        }
        if (i != -1) {
            do0Var.l.add(ad0Var.S.e.h);
            this.b.S.e.h.k.add(do0Var);
            do0Var.f = i;
        } else if (i2 != -1) {
            do0Var.l.add(ad0Var.S.e.i);
            this.b.S.e.i.k.add(do0Var);
            do0Var.f = -i2;
        } else {
            do0Var.b = true;
            do0Var.l.add(ad0Var.S.e.i);
            this.b.S.e.i.k.add(do0Var);
        }
        m(this.b.e.h);
        m(this.b.e.i);
    }

    @Override // defpackage.od4
    public final void e() {
        ad0 ad0Var = this.b;
        int i = ((hd1) ad0Var).t0;
        do0 do0Var = this.h;
        if (i == 1) {
            ad0Var.X = do0Var.g;
        } else {
            ad0Var.Y = do0Var.g;
        }
    }

    @Override // defpackage.od4
    public final void f() {
        this.h.c();
    }

    @Override // defpackage.od4
    public final boolean k() {
        return false;
    }

    public final void m(do0 do0Var) {
        do0 do0Var2 = this.h;
        do0Var2.k.add(do0Var);
        do0Var.l.add(do0Var2);
    }
}
