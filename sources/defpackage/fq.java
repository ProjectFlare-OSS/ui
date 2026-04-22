package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fq extends w92 implements vt1, zq0, mf3, rt2, z92, st1, ul2, gn0 {
    public v92 p;

    @Override // defpackage.zq0
    public final void E(fu1 fu1Var) {
        v92 v92Var = this.p;
        v92Var.getClass();
        fu1Var.a();
    }

    @Override // defpackage.rt2
    public final boolean H() {
        this.p.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.mf3
    public final void N(wf3 wf3Var) {
        v92 v92Var = this.p;
        v92Var.getClass();
        new kf3().c = false;
        throw null;
    }

    @Override // defpackage.w92
    public final void S() {
        Z(true);
    }

    @Override // defpackage.w92
    public final void T() {
        if (!this.o) {
            mk1.b("unInitializeModifier called on unattached node");
        }
        if ((this.d & 8) != 0) {
            jg0.y(this).z();
        }
    }

    public final void Z(boolean z) {
        if (!this.o) {
            mk1.b("initializeModifier called on unattached node");
        }
        if ((this.d & 4) != 0 && !z) {
            jg0.v(this, 2).G0();
        }
        if ((this.d & 2) != 0) {
            dx3 dx3Var = (dx3) jg0.x(this).F.f;
            dx3Var.getClass();
            if (dx3Var.p) {
                yf2 yf2Var = this.i;
                yf2Var.getClass();
                ((xt1) yf2Var).Y0(this);
                tl2 tl2Var = yf2Var.L;
                if (tl2Var != null) {
                    ((oc1) tl2Var).c();
                }
            }
            if (!z) {
                jg0.v(this, 2).G0();
                jg0.x(this).z();
            }
        }
        if ((this.d & 8) != 0) {
            jg0.y(this).z();
        }
    }

    public final void a0() {
        v92 v92Var = this.p;
        mk1.b("onFocusEvent called on wrong node");
        v92Var.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.st1
    public final void b(tt1 tt1Var) {
    }

    @Override // defpackage.st1
    public final void e(long j) {
    }

    @Override // defpackage.ul2
    public final boolean f() {
        return this.o;
    }

    @Override // defpackage.rt2
    public final void k(ve veVar, lt2 lt2Var, long j) {
        this.p.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.vt1
    public final s02 l(t02 t02Var, p52 p52Var, long j) {
        this.p.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.rt2
    public final void n() {
        this.p.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.zq0
    public final void o() {
        t83.v(this);
    }

    @Override // defpackage.rt2
    public final boolean p() {
        this.p.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.z92
    public final ke1 s() {
        return ke1.h;
    }

    @Override // defpackage.gn0
    public final void t() {
    }

    public final String toString() {
        return this.p.toString();
    }
}
