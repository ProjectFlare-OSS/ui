package defpackage;

import android.os.Build;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oc1 implements tl2 {
    public mc1 a;
    public final lc1 b;
    public final ed c;
    public e91 d;
    public o81 e;
    public boolean g;
    public float[] i;
    public boolean j;
    public int n;
    public jg0 p;
    public boolean q;
    public boolean r;
    public boolean t;
    public long f = 9223372034707292159L;
    public final float[] h = sg0.p();
    public un0 k = new vn0(1.0f, 1.0f);
    public ut1 l = ut1.a;
    public final zz m = new zz();
    public long o = w14.a;
    public boolean s = true;
    public final eb u = new eb(12, this);

    public oc1(mc1 mc1Var, lc1 lc1Var, ed edVar, e91 e91Var, o81 o81Var) {
        this.a = mc1Var;
        this.b = lc1Var;
        this.c = edVar;
        this.d = e91Var;
        this.e = o81Var;
    }

    public final float[] a() {
        float[] fArrP = this.i;
        if (fArrP == null) {
            fArrP = sg0.p();
            this.i = fArrP;
        }
        if (this.r) {
            this.r = false;
            float[] fArrB = b();
            if (this.s) {
                return fArrB;
            }
            if (!k85.s(fArrB, fArrP)) {
                fArrP[0] = Float.NaN;
                return null;
            }
        } else if (Float.isNaN(fArrP[0])) {
            return null;
        }
        return fArrP;
    }

    public final float[] b() {
        boolean z = this.q;
        float[] fArr = this.h;
        if (z) {
            mc1 mc1Var = this.a;
            long jM = mc1Var.v;
            nc1 nc1Var = mc1Var.a;
            if ((9223372034707292159L & jM) == 9205357640488583168L) {
                jM = y25.m(wx4.O(this.f));
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jM >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM & 4294967295L));
            float fA = nc1Var.A();
            float fS = nc1Var.s();
            float fD = nc1Var.D();
            float fL = nc1Var.l();
            float fN = nc1Var.n();
            float fB = nc1Var.b();
            float fL2 = nc1Var.L();
            double d = ((double) fD) * 0.017453292519943295d;
            float fSin = (float) Math.sin(d);
            float fCos = (float) Math.cos(d);
            float f = -fSin;
            float f2 = (fS * fCos) - (0.0f * fSin);
            float f3 = (0.0f * fCos) + (fS * fSin);
            double d2 = ((double) fL) * 0.017453292519943295d;
            float fSin2 = (float) Math.sin(d2);
            float fCos2 = (float) Math.cos(d2);
            float f4 = -fSin2;
            float f5 = fSin * fSin2;
            float f6 = fSin * fCos2;
            float f7 = fCos * fSin2;
            float f8 = fCos * fCos2;
            float f9 = (f3 * fSin2) + (fA * fCos2);
            float f10 = (f3 * fCos2) + ((-fA) * fSin2);
            double d3 = ((double) fN) * 0.017453292519943295d;
            float fSin3 = (float) Math.sin(d3);
            float fCos3 = (float) Math.cos(d3);
            float f11 = -fSin3;
            float f12 = (fCos3 * f5) + (f11 * fCos2);
            float f13 = (f5 * fSin3) + (fCos2 * fCos3);
            float f14 = fSin3 * fCos;
            float f15 = f13 * fB;
            float f16 = f14 * fB;
            float f17 = ((fSin3 * f6) + (fCos3 * f4)) * fB;
            float f18 = f12 * fL2;
            float f19 = fCos * fCos3 * fL2;
            float f20 = ((fCos3 * f6) + (f11 * f4)) * fL2;
            float f21 = f7 * 1.0f;
            float f22 = f * 1.0f;
            float f23 = f8 * 1.0f;
            if (fArr.length >= 16) {
                fArr[0] = f15;
                fArr[1] = f16;
                fArr[2] = f17;
                fArr[3] = 0.0f;
                fArr[4] = f18;
                fArr[5] = f19;
                fArr[6] = f20;
                fArr[7] = 0.0f;
                fArr[8] = f21;
                fArr[9] = f22;
                fArr[10] = f23;
                fArr[11] = 0.0f;
                float f24 = -fIntBitsToFloat;
                fArr[12] = ((f15 * f24) - (fIntBitsToFloat2 * f18)) + f9 + fIntBitsToFloat;
                fArr[13] = ((f16 * f24) - (fIntBitsToFloat2 * f19)) + f2 + fIntBitsToFloat2;
                fArr[14] = ((f24 * f17) - (fIntBitsToFloat2 * f20)) + f10;
                fArr[15] = 1.0f;
            }
            this.q = false;
            this.s = w22.q(fArr);
        }
        return fArr;
    }

    public final void c() {
        if (this.j || this.g) {
            return;
        }
        this.c.invalidate();
        f(true);
    }

    public final void d(long j) {
        ed edVar = this.c;
        if (edVar.j) {
            edVar.J(-4.0f);
        }
        mc1 mc1Var = this.a;
        if (!z34.r(mc1Var.t, j)) {
            mc1Var.t = j;
            mc1Var.a.g((int) (j >> 32), mc1Var.u, (int) (j & 4294967295L));
        }
        if (Build.VERSION.SDK_INT < 26) {
            edVar.invalidate();
            return;
        }
        ViewParent parent = edVar.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(edVar, edVar);
        }
    }

    public final void e(long j) {
        if (as4.q(j, this.f)) {
            return;
        }
        ed edVar = this.c;
        if (edVar.j) {
            edVar.J(-4.0f);
        }
        this.f = j;
        c();
    }

    public final void f(boolean z) {
        if (z != this.j) {
            this.j = z;
            ed edVar = this.c;
            ec2 ec2Var = edVar.B;
            boolean z2 = edVar.D;
            if (!z) {
                if (z2) {
                    return;
                }
                ec2Var.j(this);
                ec2 ec2Var2 = edVar.C;
                if (ec2Var2 != null) {
                    ec2Var2.j(this);
                    return;
                }
                return;
            }
            if (!z2) {
                ec2Var.a(this);
                return;
            }
            ec2 ec2Var3 = edVar.C;
            if (ec2Var3 == null) {
                ec2Var3 = new ec2();
                edVar.C = ec2Var3;
            }
            ec2Var3.a(this);
        }
    }

    public final void g() {
        if (this.j) {
            if (this.o != w14.a && !as4.q(this.a.u, this.f)) {
                mc1 mc1Var = this.a;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (this.o >> 32)) * ((int) (this.f >> 32));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.o & 4294967295L)) * ((int) (this.f & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
                if (!hh2.a(mc1Var.v, jFloatToRawIntBits)) {
                    mc1Var.v = jFloatToRawIntBits;
                    mc1Var.a.o(jFloatToRawIntBits);
                }
            }
            mc1 mc1Var2 = this.a;
            un0 un0Var = this.k;
            ut1 ut1Var = this.l;
            long j = this.f;
            long j2 = mc1Var2.u;
            nc1 nc1Var = mc1Var2.a;
            if (!as4.q(j2, j)) {
                mc1Var2.u = j;
                long j3 = mc1Var2.t;
                nc1Var.g((int) (j3 >> 32), j, (int) (4294967295L & j3));
                if (mc1Var2.i == 9205357640488583168L) {
                    mc1Var2.g = true;
                    mc1Var2.a();
                }
            }
            mc1Var2.b = un0Var;
            mc1Var2.c = ut1Var;
            mc1Var2.d = this.u;
            nc1Var.E(un0Var, ut1Var, mc1Var2, mc1Var2.e);
            f(false);
        }
    }
}
