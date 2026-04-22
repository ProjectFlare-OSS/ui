package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v14 {
    public final Matrix b;
    public final Matrix c;
    public final Matrix d;
    public final float[] e;
    public or l;
    public or m;
    public or n;
    public or o;
    public or p;
    public w21 q;
    public w21 r;
    public w21 s;
    public w21 t;
    public w21 u;
    public or v;
    public or w;
    public final boolean x;
    public final Matrix a = new Matrix();
    public float f = Float.NaN;
    public float g = Float.NaN;
    public float h = Float.NaN;
    public float i = 1.0f;
    public float j = 1.0f;
    public boolean k = true;

    public v14(kg kgVar) {
        eg egVar = kgVar.a;
        this.l = egVar == null ? null : egVar.g();
        mg mgVar = kgVar.b;
        this.m = mgVar == null ? null : mgVar.g();
        cg cgVar = kgVar.c;
        this.n = cgVar == null ? null : cgVar.g();
        dg dgVar = kgVar.d;
        this.o = dgVar == null ? null : dgVar.g();
        dg dgVar2 = kgVar.f;
        this.q = dgVar2 == null ? null : dgVar2.g();
        this.x = kgVar.m;
        dg dgVar3 = kgVar.h;
        this.s = dgVar3 == null ? null : dgVar3.g();
        dg dgVar4 = kgVar.i;
        this.t = dgVar4 == null ? null : dgVar4.g();
        dg dgVar5 = kgVar.j;
        this.u = dgVar5 == null ? null : dgVar5.g();
        if (this.q != null) {
            this.b = new Matrix();
            this.c = new Matrix();
            this.d = new Matrix();
            this.e = new float[9];
        } else {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
        }
        dg dgVar6 = kgVar.g;
        this.r = dgVar6 == null ? null : dgVar6.g();
        cg cgVar2 = kgVar.e;
        if (cgVar2 != null) {
            this.p = cgVar2.g();
        }
        dg dgVar7 = kgVar.k;
        if (dgVar7 != null) {
            this.v = dgVar7.g();
        } else {
            this.v = null;
        }
        dg dgVar8 = kgVar.l;
        if (dgVar8 != null) {
            this.w = dgVar8.g();
        } else {
            this.w = null;
        }
    }

    public final void a(pr prVar) {
        prVar.f(this.p);
        prVar.f(this.v);
        prVar.f(this.w);
        prVar.f(this.l);
        prVar.f(this.m);
        prVar.f(this.n);
        prVar.f(this.o);
        prVar.f(this.q);
        prVar.f(this.r);
        prVar.f(this.s);
        prVar.f(this.t);
        prVar.f(this.u);
    }

    public final void b(kr krVar) {
        or orVar = this.p;
        if (orVar != null) {
            orVar.a(krVar);
        }
        or orVar2 = this.v;
        if (orVar2 != null) {
            orVar2.a(krVar);
        }
        or orVar3 = this.w;
        if (orVar3 != null) {
            orVar3.a(krVar);
        }
        or orVar4 = this.l;
        if (orVar4 != null) {
            orVar4.a(krVar);
        }
        or orVar5 = this.m;
        if (orVar5 != null) {
            orVar5.a(krVar);
        }
        or orVar6 = this.n;
        if (orVar6 != null) {
            orVar6.a(krVar);
        }
        or orVar7 = this.o;
        if (orVar7 != null) {
            orVar7.a(krVar);
        }
        w21 w21Var = this.q;
        if (w21Var != null) {
            w21Var.a(krVar);
        }
        w21 w21Var2 = this.r;
        if (w21Var2 != null) {
            w21Var2.a(krVar);
        }
        w21 w21Var3 = this.s;
        if (w21Var3 != null) {
            w21Var3.a(krVar);
            this.s.a(new u14(0, this));
        }
        w21 w21Var4 = this.t;
        if (w21Var4 != null) {
            w21Var4.a(krVar);
            this.t.a(new u14(1, this));
        }
        w21 w21Var5 = this.u;
        if (w21Var5 != null) {
            w21Var5.a(krVar);
            this.u.a(new u14(2, this));
        }
    }

    public final boolean c(xg0 xg0Var, Object obj) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        if (obj == z12.a) {
            or orVar = this.l;
            if (orVar == null) {
                this.l = new v74(xg0Var, new PointF());
                return true;
            }
            orVar.j(xg0Var);
            return true;
        }
        if (obj == z12.b) {
            or orVar2 = this.m;
            if (orVar2 == null) {
                this.m = new v74(xg0Var, new PointF());
                return true;
            }
            orVar2.j(xg0Var);
            return true;
        }
        if (obj == z12.c) {
            or orVar3 = this.m;
            if (orVar3 instanceof np3) {
                ((np3) orVar3).m = xg0Var;
                return true;
            }
        }
        if (obj == z12.d) {
            or orVar4 = this.m;
            if (orVar4 instanceof np3) {
                ((np3) orVar4).n = xg0Var;
                return true;
            }
        }
        if (obj == z12.j) {
            or orVar5 = this.n;
            if (orVar5 == null) {
                this.n = new v74(xg0Var, new ed3());
                return true;
            }
            orVar5.j(xg0Var);
            return true;
        }
        if (obj == z12.k) {
            or orVar6 = this.o;
            if (orVar6 == null) {
                this.o = new v74(xg0Var, fValueOf2);
                return true;
            }
            orVar6.j(xg0Var);
            return true;
        }
        if (obj == 3) {
            or orVar7 = this.p;
            if (orVar7 == null) {
                this.p = new v74(xg0Var, 100);
                return true;
            }
            orVar7.j(xg0Var);
            return true;
        }
        if (obj == z12.A) {
            or orVar8 = this.v;
            if (orVar8 == null) {
                this.v = new v74(xg0Var, fValueOf);
                return true;
            }
            orVar8.j(xg0Var);
            return true;
        }
        if (obj == z12.B) {
            or orVar9 = this.w;
            if (orVar9 == null) {
                this.w = new v74(xg0Var, fValueOf);
                return true;
            }
            orVar9.j(xg0Var);
            return true;
        }
        if (obj == z12.o) {
            if (this.q == null) {
                this.q = new w21(Collections.singletonList(new ds1(fValueOf2)));
            }
            this.q.j(xg0Var);
            return true;
        }
        if (obj == z12.p) {
            if (this.r == null) {
                this.r = new w21(Collections.singletonList(new ds1(fValueOf2)));
            }
            this.r.j(xg0Var);
            return true;
        }
        if (obj == z12.l) {
            if (this.s == null) {
                this.s = new w21(Collections.singletonList(new ds1(fValueOf2)));
            }
            this.s.j(xg0Var);
            return true;
        }
        if (obj == z12.m) {
            if (this.t == null) {
                this.t = new w21(Collections.singletonList(new ds1(fValueOf2)));
            }
            this.t.j(xg0Var);
            return true;
        }
        if (obj != z12.n) {
            return false;
        }
        if (this.u == null) {
            this.u = new w21(Collections.singletonList(new ds1(fValueOf2)));
        }
        this.u.j(xg0Var);
        return true;
    }

    public final void d() {
        for (int i = 0; i < 9; i++) {
            this.e[i] = 0.0f;
        }
    }

    public final Matrix e() {
        w21 w21Var;
        w21 w21Var2;
        PointF pointF;
        ed3 ed3Var;
        PointF pointF2;
        Matrix matrix = this.a;
        matrix.reset();
        w21 w21Var3 = this.s;
        if ((w21Var3 == null || w21Var3.l() == 0.0f) && (((w21Var = this.t) == null || w21Var.l() == 0.0f) && ((w21Var2 = this.u) == null || w21Var2.l() == 0.0f))) {
            or orVar = this.m;
            if (orVar != null && (pointF2 = (PointF) orVar.e()) != null) {
                float f = pointF2.x;
                if (f != 0.0f || pointF2.y != 0.0f) {
                    matrix.preTranslate(f, pointF2.y);
                }
            }
            if (!this.x) {
                or orVar2 = this.o;
                if (orVar2 != null) {
                    float fFloatValue = orVar2 instanceof v74 ? ((Float) orVar2.e()).floatValue() : ((w21) orVar2).l();
                    if (fFloatValue != 0.0f) {
                        matrix.preRotate(fFloatValue);
                    }
                }
            } else if (orVar != null) {
                float f2 = orVar.d;
                PointF pointF3 = (PointF) orVar.e();
                float f3 = pointF3.x;
                float f4 = pointF3.y;
                orVar.i(1.0E-4f + f2);
                PointF pointF4 = (PointF) orVar.e();
                orVar.i(f2);
                matrix.preRotate((float) Math.toDegrees(Math.atan2(pointF4.y - f4, pointF4.x - f3)));
            }
            if (this.q != null) {
                float fCos = this.r == null ? 0.0f : (float) Math.cos(Math.toRadians((-r5.l()) + 90.0f));
                float fSin = this.r == null ? 1.0f : (float) Math.sin(Math.toRadians((-r7.l()) + 90.0f));
                float fTan = (float) Math.tan(Math.toRadians(r1.l()));
                d();
                float[] fArr = this.e;
                fArr[0] = fCos;
                fArr[1] = fSin;
                float f5 = -fSin;
                fArr[3] = f5;
                fArr[4] = fCos;
                fArr[8] = 1.0f;
                Matrix matrix2 = this.b;
                matrix2.setValues(fArr);
                d();
                fArr[0] = 1.0f;
                fArr[3] = fTan;
                fArr[4] = 1.0f;
                fArr[8] = 1.0f;
                Matrix matrix3 = this.c;
                matrix3.setValues(fArr);
                d();
                fArr[0] = fCos;
                fArr[1] = f5;
                fArr[3] = fSin;
                fArr[4] = fCos;
                fArr[8] = 1.0f;
                Matrix matrix4 = this.d;
                matrix4.setValues(fArr);
                matrix3.preConcat(matrix2);
                matrix4.preConcat(matrix3);
                matrix.preConcat(matrix4);
            }
            or orVar3 = this.n;
            if (orVar3 != null && (ed3Var = (ed3) orVar3.e()) != null) {
                float f6 = ed3Var.a;
                if (f6 != 1.0f || ed3Var.b != 1.0f) {
                    matrix.preScale(f6, ed3Var.b);
                }
            }
            or orVar4 = this.l;
            if (orVar4 != null && (pointF = (PointF) orVar4.e()) != null) {
                float f7 = pointF.x;
                if (f7 != 0.0f || pointF.y != 0.0f) {
                    matrix.preTranslate(-f7, -pointF.y);
                }
            }
        } else {
            w21 w21Var4 = this.s;
            float fL = w21Var4 != null ? w21Var4.l() : 0.0f;
            w21 w21Var5 = this.t;
            float fL2 = w21Var5 != null ? w21Var5.l() : 0.0f;
            w21 w21Var6 = this.u;
            float fL3 = w21Var6 != null ? w21Var6.l() : 0.0f;
            if (this.k || fL != this.f || fL2 != this.g || fL3 != this.h) {
                this.f = fL;
                this.g = fL2;
                this.h = fL3;
                if (fL != 0.0f) {
                    this.i = (float) Math.cos(Math.toRadians(fL));
                } else {
                    this.i = 1.0f;
                }
                if (fL2 != 0.0f) {
                    this.j = (float) Math.cos(Math.toRadians(fL2));
                } else {
                    this.j = 1.0f;
                }
                this.k = false;
            }
            or orVar5 = this.l;
            PointF pointF5 = orVar5 == null ? null : (PointF) orVar5.e();
            or orVar6 = this.m;
            PointF pointF6 = orVar6 == null ? null : (PointF) orVar6.e();
            or orVar7 = this.n;
            ed3 ed3Var2 = orVar7 != null ? (ed3) orVar7.e() : null;
            float f8 = ed3Var2 != null ? ed3Var2.a : 1.0f;
            float f9 = ed3Var2 != null ? ed3Var2.b : 1.0f;
            float f10 = this.i;
            float f11 = this.j;
            matrix.reset();
            if (pointF6 != null) {
                float f12 = pointF6.x;
                if (f12 != 0.0f || pointF6.y != 0.0f) {
                    matrix.preTranslate(f12, pointF6.y);
                }
            }
            if (fL3 != 0.0f) {
                matrix.preRotate(fL3);
            }
            if (fL2 != 0.0f) {
                matrix.preScale(f11, 1.0f);
            }
            if (fL != 0.0f) {
                matrix.preScale(1.0f, f10);
            }
            if (f8 != 1.0f || f9 != 1.0f) {
                matrix.preScale(f8, f9);
            }
            if (pointF5 != null) {
                float f13 = pointF5.x;
                if (f13 != 0.0f || pointF5.y != 0.0f) {
                    matrix.preTranslate(-f13, -pointF5.y);
                    return matrix;
                }
            }
        }
        return matrix;
    }

    public final Matrix f(float f) {
        or orVar = this.m;
        PointF pointF = orVar == null ? null : (PointF) orVar.e();
        or orVar2 = this.n;
        ed3 ed3Var = orVar2 == null ? null : (ed3) orVar2.e();
        or orVar3 = this.l;
        PointF pointF2 = orVar3 != null ? (PointF) orVar3.e() : null;
        Matrix matrix = this.a;
        matrix.reset();
        if (pointF != null) {
            matrix.preTranslate(pointF.x * f, pointF.y * f);
        }
        w21 w21Var = this.s;
        float fL = w21Var != null ? w21Var.l() * f : 0.0f;
        w21 w21Var2 = this.t;
        float fL2 = w21Var2 != null ? w21Var2.l() * f : 0.0f;
        w21 w21Var3 = this.u;
        float fL3 = w21Var3 != null ? w21Var3.l() * f : 0.0f;
        if (fL == 0.0f && fL2 == 0.0f && fL3 == 0.0f) {
            or orVar4 = this.o;
            if (orVar4 != null) {
                matrix.preRotate(((Float) orVar4.e()).floatValue() * f, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
            }
        } else {
            float fCos = fL != 0.0f ? (float) Math.cos(Math.toRadians(fL)) : 1.0f;
            float fCos2 = fL2 != 0.0f ? (float) Math.cos(Math.toRadians(fL2)) : 1.0f;
            if (fL3 != 0.0f) {
                matrix.preRotate(fL3, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
            }
            if (fL2 != 0.0f) {
                matrix.preScale(fCos2, 1.0f);
            }
            if (fL != 0.0f) {
                matrix.preScale(1.0f, fCos);
            }
        }
        if (ed3Var != null) {
            double d = f;
            matrix.preScale((float) Math.pow(ed3Var.a, d), (float) Math.pow(ed3Var.b, d));
        }
        return matrix;
    }
}
