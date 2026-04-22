package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zz implements ar0 {
    public final yz b;
    public final s15 c;
    public ve d;
    public ve e;

    public zz() {
        vn0 vn0Var = ei4.a;
        yz yzVar = new yz();
        yzVar.a = vn0Var;
        yzVar.b = ut1.a;
        yzVar.c = yv0.a;
        yzVar.d = 0L;
        this.b = yzVar;
        this.c = new s15(this);
    }

    public static ve a(zz zzVar, long j, z34 z34Var, float f, int i) {
        ve veVarC = zzVar.c(z34Var);
        Paint paint = (Paint) veVarC.c;
        if (f != 1.0f) {
            j = s50.b(j, s50.d(j) * f);
        }
        if (!s50.c(wx4.b(paint.getColor()), j)) {
            veVarC.q(j);
        }
        if (((Shader) veVarC.d) != null) {
            veVarC.d = null;
            paint.setShader(null);
        }
        if (!um1.d(null, null)) {
            veVarC.r(null);
        }
        if (veVarC.b != i) {
            veVarC.p(i);
        }
        if (paint.isFilterBitmap()) {
            return veVarC;
        }
        veVarC.s();
        return veVarC;
    }

    @Override // defpackage.ar0
    public final void C(x03 x03Var, float f, long j, int i) {
        this.b.c.j(f, j, b(x03Var, a01.f, 1.0f, i));
    }

    @Override // defpackage.ar0
    public final void D(rw1 rw1Var, long j, long j2, float f) {
        xz xzVar = this.b.c;
        ve veVarA = this.e;
        if (veVarA == null) {
            veVarA = mk5.a();
            veVarA.x(1);
            this.e = veVarA;
        }
        Paint paint = (Paint) veVarA.c;
        rw1Var.a(1.0f, A(), veVarA);
        if (!um1.d(null, null)) {
            veVarA.r(null);
        }
        if (veVarA.b != 3) {
            veVarA.p(3);
        }
        if (paint.getStrokeWidth() != f) {
            veVarA.w(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (veVarA.g() != 0) {
            veVarA.u(0);
        }
        if (veVarA.h() != 0) {
            veVarA.v();
        }
        if (!paint.isFilterBitmap()) {
            veVarA.s();
        }
        xzVar.b(j, j2, veVarA);
    }

    @Override // defpackage.ar0
    public final void L(long j, long j2, long j3, float f, z34 z34Var, int i) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        this.b.c.c(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (4294967295L & j3)) + Float.intBitsToFloat(i3), a(this, j, z34Var, f, i));
    }

    public final ve b(ji3 ji3Var, z34 z34Var, float f, int i) {
        ve veVarC = c(z34Var);
        Paint paint = (Paint) veVarC.c;
        if (ji3Var != null) {
            ji3Var.a(f, A(), veVarC);
        } else {
            if (((Shader) veVarC.d) != null) {
                veVarC.d = null;
                paint.setShader(null);
            }
            long jB = wx4.b(paint.getColor());
            long j = s50.b;
            if (!s50.c(jB, j)) {
                veVarC.q(j);
            }
            if (paint.getAlpha() / 255.0f != f) {
                veVarC.o(f);
            }
        }
        if (!um1.d(null, null)) {
            veVarC.r(null);
        }
        if (veVarC.b != i) {
            veVarC.p(i);
        }
        if (paint.isFilterBitmap()) {
            return veVarC;
        }
        veVarC.s();
        return veVarC;
    }

    public final ve c(z34 z34Var) {
        if (um1.d(z34Var, a01.f)) {
            ve veVar = this.d;
            if (veVar != null) {
                return veVar;
            }
            ve veVarA = mk5.a();
            veVarA.x(0);
            this.d = veVarA;
            return veVarA;
        }
        if (!(z34Var instanceof js3)) {
            ki4.a();
            return null;
        }
        ve veVarA2 = this.e;
        if (veVarA2 == null) {
            veVarA2 = mk5.a();
            veVarA2.x(1);
            this.e = veVarA2;
        }
        Paint paint = (Paint) veVarA2.c;
        if (paint.getStrokeWidth() != 0.0f) {
            veVarA2.w(0.0f);
        }
        if (veVarA2.g() != 0) {
            veVarA2.u(0);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (veVarA2.h() == 0) {
            return veVarA2;
        }
        veVarA2.v();
        return veVarA2;
    }

    @Override // defpackage.un0
    public final float d() {
        return this.b.a.d();
    }

    @Override // defpackage.ar0
    public final void h(long j, float f, long j2, int i) {
        this.b.c.j(f, j2, a(this, j, a01.f, 1.0f, i));
    }

    @Override // defpackage.ar0
    public final void j(ji3 ji3Var, long j, long j2, float f, z34 z34Var, int i) {
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        this.b.c.c(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (4294967295L & j2)) + Float.intBitsToFloat(i3), b(ji3Var, z34Var, f, i));
    }

    @Override // defpackage.ar0
    public final void m(long j, long j2, long j3, float f) {
        xz xzVar = this.b.c;
        ve veVarA = this.e;
        if (veVarA == null) {
            veVarA = mk5.a();
            veVarA.x(1);
            this.e = veVarA;
        }
        Paint paint = (Paint) veVarA.c;
        if (!s50.c(wx4.b(paint.getColor()), j)) {
            veVarA.q(j);
        }
        if (((Shader) veVarA.d) != null) {
            veVarA.d = null;
            paint.setShader(null);
        }
        if (!um1.d(null, null)) {
            veVarA.r(null);
        }
        if (veVarA.b != 3) {
            veVarA.p(3);
        }
        if (paint.getStrokeWidth() != f) {
            veVarA.w(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (veVarA.g() != 1) {
            veVarA.u(1);
        }
        if (veVarA.h() != 0) {
            veVarA.v();
        }
        if (!paint.isFilterBitmap()) {
            veVarA.s();
        }
        xzVar.b(j2, j3, veVarA);
    }

    @Override // defpackage.un0
    public final float u() {
        return this.b.a.u();
    }

    @Override // defpackage.ar0
    public final void w(bf bfVar, ji3 ji3Var, float f, z34 z34Var, int i) {
        this.b.c.a(bfVar, b(ji3Var, z34Var, f, i));
    }

    @Override // defpackage.ar0
    public final s15 z() {
        return this.c;
    }
}
