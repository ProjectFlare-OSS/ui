package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gu1 {
    public final du1 a;
    public boolean b;
    public boolean c;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public int l;
    public boolean m;
    public boolean n;
    public int o;
    public z02 q;
    public au1 d = au1.e;
    public final t52 p = new t52(this);

    public gu1(du1 du1Var) {
        this.a = du1Var;
    }

    public final yf2 a() {
        return (yf2) this.a.F.e;
    }

    public final void b() {
        au1 au1Var = this.a.G.d;
        au1 au1Var2 = au1.c;
        au1 au1Var3 = au1.d;
        if (au1Var == au1Var2 || au1Var == au1Var3) {
            if (this.p.z) {
                g(true);
            } else {
                f(true);
            }
        }
        if (au1Var == au1Var3) {
            z02 z02Var = this.q;
            if (z02Var == null || !z02Var.u) {
                h(true);
            } else {
                i(true);
            }
        }
    }

    public final void c(long j) {
        z02 z02Var = this.q;
        if (z02Var != null) {
            gu1 gu1Var = z02Var.g;
            gu1Var.d = au1.b;
            du1 du1Var = gu1Var.a;
            gu1Var.e = false;
            z02Var.y = j;
            vl2 snapshotObserver = rx.M(du1Var).getSnapshotObserver();
            y02 y02Var = z02Var.z;
            snapshotObserver.a.f(du1Var, snapshotObserver.b, y02Var);
            gu1Var.f = true;
            gu1Var.g = true;
            boolean zQ = um1.q(du1Var);
            t52 t52Var = gu1Var.p;
            if (zQ) {
                t52Var.u = true;
                t52Var.v = true;
            } else {
                t52Var.t = true;
            }
            gu1Var.d = au1.e;
        }
    }

    public final void d(int i) {
        int i2 = this.l;
        this.l = i;
        if ((i2 == 0) != (i == 0)) {
            du1 du1VarQ = this.a.q();
            gu1 gu1Var = du1VarQ != null ? du1VarQ.G : null;
            if (gu1Var != null) {
                int i3 = gu1Var.l;
                if (i == 0) {
                    gu1Var.d(i3 - 1);
                } else {
                    gu1Var.d(i3 + 1);
                }
            }
        }
    }

    public final void e(int i) {
        int i2 = this.o;
        this.o = i;
        if ((i2 == 0) != (i == 0)) {
            du1 du1VarQ = this.a.q();
            gu1 gu1Var = du1VarQ != null ? du1VarQ.G : null;
            if (gu1Var != null) {
                int i3 = gu1Var.o;
                if (i == 0) {
                    gu1Var.e(i3 - 1);
                } else {
                    gu1Var.e(i3 + 1);
                }
            }
        }
    }

    public final void f(boolean z) {
        if (this.k != z) {
            this.k = z;
            if (z && !this.j) {
                d(this.l + 1);
            } else {
                if (z || this.j) {
                    return;
                }
                d(this.l - 1);
            }
        }
    }

    public final void g(boolean z) {
        if (this.j != z) {
            this.j = z;
            if (z && !this.k) {
                d(this.l + 1);
            } else {
                if (z || this.k) {
                    return;
                }
                d(this.l - 1);
            }
        }
    }

    public final void h(boolean z) {
        if (this.n != z) {
            this.n = z;
            if (z && !this.m) {
                e(this.o + 1);
            } else {
                if (z || this.m) {
                    return;
                }
                e(this.o - 1);
            }
        }
    }

    public final void i(boolean z) {
        if (this.m != z) {
            this.m = z;
            if (z && !this.n) {
                e(this.o + 1);
            } else {
                if (z || this.n) {
                    return;
                }
                e(this.o - 1);
            }
        }
    }

    public final void j() {
        t52 t52Var = this.p;
        gu1 gu1Var = t52Var.g;
        Object obj = t52Var.q;
        du1 du1Var = this.a;
        if ((obj != null || gu1Var.a().q() != null) && t52Var.p) {
            t52Var.p = false;
            t52Var.q = gu1Var.a().q();
            du1 du1VarQ = du1Var.q();
            if (du1VarQ != null) {
                du1.N(du1VarQ, false, 7);
            }
        }
        z02 z02Var = this.q;
        if (z02Var != null) {
            gu1 gu1Var2 = z02Var.g;
            if (z02Var.x == null) {
                v02 v02VarX0 = gu1Var2.a().x0();
                v02VarX0.getClass();
                if (v02VarX0.o.q() == null) {
                    return;
                }
            }
            if (z02Var.w) {
                z02Var.w = false;
                v02 v02VarX02 = gu1Var2.a().x0();
                v02VarX02.getClass();
                z02Var.x = v02VarX02.o.q();
                if (um1.q(du1Var)) {
                    du1 du1VarQ2 = du1Var.q();
                    if (du1VarQ2 != null) {
                        du1.N(du1VarQ2, false, 7);
                        return;
                    }
                    return;
                }
                du1 du1VarQ3 = du1Var.q();
                if (du1VarQ3 != null) {
                    du1.L(du1VarQ3, false, 7);
                }
            }
        }
    }
}
