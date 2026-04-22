package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u02 extends qs2 {
    public final /* synthetic */ int b;
    public final Object c;

    public /* synthetic */ u02(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // defpackage.qs2
    public float b(xf1 xf1Var) {
        float fIntBitsToFloat;
        int iI0;
        switch (this.b) {
            case 0:
                e91 e91Var = xf1Var.a;
                if (e91Var != null) {
                    return ((Number) e91Var.invoke(this, Float.valueOf(Float.NaN))).floatValue();
                }
                t02 t02Var = (t02) this.c;
                if (t02Var.k) {
                    return Float.NaN;
                }
                t02 t02Var2 = t02Var;
                while (true) {
                    v6 v6Var = t02Var2.m;
                    float f = (v6Var == null || (iI0 = bm.i0(xf1Var, (xf1[]) v6Var.b)) < 0) ? Float.NaN : ((float[]) v6Var.c)[iI0];
                    if (!Float.isNaN(f)) {
                        t02Var2.U(t02Var.d0(), xf1Var);
                        tt1 tt1VarA0 = t02Var2.a0();
                        tt1 tt1VarA02 = t02Var.a0();
                        switch (xf1Var.b) {
                            case 0:
                                fIntBitsToFloat = Float.intBitsToFloat((int) (tt1VarA02.B(tt1VarA0, (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (((long) Float.floatToRawIntBits(((int) (tt1VarA0.k() >> 32)) / 2.0f)) << 32)) & 4294967295L));
                                break;
                            default:
                                fIntBitsToFloat = Float.intBitsToFloat((int) (tt1VarA02.B(tt1VarA0, (((long) Float.floatToRawIntBits(f)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(((int) (tt1VarA0.k() & 4294967295L)) / 2.0f)))) >> 32));
                                break;
                        }
                        return fIntBitsToFloat;
                    }
                    t02 t02VarF0 = t02Var2.f0();
                    if (t02VarF0 == null) {
                        t02Var2.U(t02Var.d0(), xf1Var);
                        return Float.NaN;
                    }
                    t02Var2 = t02VarF0;
                }
                break;
            default:
                return super.b(xf1Var);
        }
    }

    @Override // defpackage.qs2
    public final ut1 c() {
        int i = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                return ((t02) obj).c0();
            default:
                return ((ed) obj).getLayoutDirection();
        }
    }

    @Override // defpackage.un0
    public final float d() {
        int i = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                return ((t02) obj).d();
            default:
                return ((ed) obj).getDensity().d();
        }
    }

    @Override // defpackage.qs2
    public final int e() {
        int i = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                return ((t02) obj).P();
            default:
                return ((ed) obj).getRoot().G.p.b;
        }
    }

    @Override // defpackage.un0
    public final float u() {
        int i = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                return ((t02) obj).u();
            default:
                return ((ed) obj).getDensity().u();
        }
    }
}
