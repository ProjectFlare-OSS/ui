package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fu1 implements ar0 {
    public final zz b = new zz();
    public zq0 c;

    @Override // defpackage.ar0
    public final long A() {
        return this.b.A();
    }

    @Override // defpackage.ar0
    public final void C(x03 x03Var, float f, long j, int i) {
        this.b.C(x03Var, f, j, i);
    }

    @Override // defpackage.ar0
    public final void D(rw1 rw1Var, long j, long j2, float f) {
        this.b.D(rw1Var, j, j2, f);
    }

    @Override // defpackage.un0
    public final int F(float f) {
        return this.b.F(f);
    }

    @Override // defpackage.ar0
    public final long G() {
        return this.b.G();
    }

    @Override // defpackage.un0
    public final long J(long j) {
        return this.b.J(j);
    }

    @Override // defpackage.ar0
    public final void L(long j, long j2, long j3, float f, z34 z34Var, int i) {
        this.b.L(j, j2, j3, f, z34Var, i);
    }

    @Override // defpackage.un0
    public final float M(long j) {
        return this.b.M(j);
    }

    public final void a() {
        zz zzVar = this.b;
        xz xzVarP = zzVar.c.p();
        gn0 gn0Var = this.c;
        if (gn0Var == null) {
            throw nm4.g("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        w92 w92Var = (w92) gn0Var;
        w92 w92VarG = w92Var.b.g;
        if (w92VarG == null || (w92VarG.e & 4) == 0) {
            w92VarG = null;
        } else {
            while (w92VarG != null) {
                int i = w92VarG.d;
                if ((i & 2) != 0) {
                    break;
                } else if ((i & 4) != 0) {
                    break;
                } else {
                    w92VarG = w92VarG.g;
                }
            }
            w92VarG = null;
        }
        if (w92VarG == null) {
            yf2 yf2VarV = jg0.v(gn0Var, 4);
            if (yf2VarV.z0() == w92Var.b) {
                yf2VarV = yf2VarV.p;
                yf2VarV.getClass();
            }
            yf2VarV.P0(xzVarP, (mc1) zzVar.c.c);
            return;
        }
        wc2 wc2Var = null;
        while (w92VarG != null) {
            if (w92VarG instanceof zq0) {
                zq0 zq0Var = (zq0) w92VarG;
                mc1 mc1Var = (mc1) zzVar.c.c;
                yf2 yf2VarV2 = jg0.v(zq0Var, 4);
                long jO = wx4.O(yf2VarV2.d);
                du1 du1Var = yf2VarV2.o;
                du1Var.getClass();
                rx.M(du1Var).getSharedDrawScope().b(xzVarP, jO, yf2VarV2, zq0Var, mc1Var);
            } else if ((w92VarG.d & 4) != 0 && (w92VarG instanceof hn0)) {
                int i2 = 0;
                for (w92 w92Var2 = null; w92Var2 != null; w92Var2 = w92Var2.g) {
                    if ((w92Var2.d & 4) != 0) {
                        i2++;
                        if (i2 == 1) {
                            w92VarG = w92Var2;
                        } else {
                            if (wc2Var == null) {
                                wc2Var = new wc2(new w92[16]);
                            }
                            if (w92VarG != null) {
                                wc2Var.b(w92VarG);
                                w92VarG = null;
                            }
                            wc2Var.b(w92Var2);
                        }
                    }
                }
                if (i2 == 1) {
                }
            }
            w92VarG = jg0.g(wc2Var);
        }
    }

    public final void b(xz xzVar, long j, yf2 yf2Var, zq0 zq0Var, mc1 mc1Var) {
        zq0 zq0Var2 = this.c;
        this.c = zq0Var;
        ut1 ut1Var = yf2Var.o.z;
        zz zzVar = this.b;
        s15 s15Var = zzVar.c;
        yz yzVar = ((zz) s15Var.d).b;
        un0 un0Var = yzVar.a;
        ut1 ut1Var2 = yzVar.b;
        xz xzVarP = s15Var.p();
        s15 s15Var2 = zzVar.c;
        long jR = s15Var2.r();
        mc1 mc1Var2 = (mc1) s15Var2.c;
        s15Var2.A(yf2Var);
        s15Var2.C(ut1Var);
        s15Var2.z(xzVar);
        s15Var2.D(j);
        s15Var2.c = mc1Var;
        xzVar.d();
        try {
            zq0Var.E(this);
            xzVar.i();
            s15Var2.A(un0Var);
            s15Var2.C(ut1Var2);
            s15Var2.z(xzVarP);
            s15Var2.D(jR);
            s15Var2.c = mc1Var2;
            this.c = zq0Var2;
        } catch (Throwable th) {
            xzVar.i();
            s15Var2.A(un0Var);
            s15Var2.C(ut1Var2);
            s15Var2.z(xzVarP);
            s15Var2.D(jR);
            s15Var2.c = mc1Var2;
            throw th;
        }
    }

    @Override // defpackage.un0
    public final float d() {
        return this.b.d();
    }

    @Override // defpackage.ar0
    public final void h(long j, float f, long j2, int i) {
        this.b.h(j, f, j2, i);
    }

    @Override // defpackage.un0
    public final float i(long j) {
        return this.b.i(j);
    }

    @Override // defpackage.ar0
    public final void j(ji3 ji3Var, long j, long j2, float f, z34 z34Var, int i) {
        this.b.j(ji3Var, j, j2, f, z34Var, i);
    }

    @Override // defpackage.ar0
    public final void m(long j, long j2, long j3, float f) {
        this.b.m(j, j2, j3, f);
    }

    @Override // defpackage.un0
    public final float u() {
        return this.b.u();
    }

    @Override // defpackage.un0
    public final float v(float f) {
        return this.b.d() * f;
    }

    @Override // defpackage.ar0
    public final void w(bf bfVar, ji3 ji3Var, float f, z34 z34Var, int i) {
        this.b.w(bfVar, ji3Var, f, z34Var, i);
    }

    @Override // defpackage.ar0
    public final s15 z() {
        return this.b.c;
    }
}
