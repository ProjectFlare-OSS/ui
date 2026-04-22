package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gc1 implements jr0, kr, wr1 {
    public final String a;
    public final boolean b;
    public final pr c;
    public final p02 d;
    public final p02 e;
    public final Path f;
    public final kt1 g;
    public final RectF h;
    public final ArrayList i;
    public final int j;
    public final dc1 k;
    public final x50 l;
    public final dc1 m;
    public final dc1 n;
    public v74 o;
    public v74 p;
    public final u12 q;
    public final int r;
    public or s;
    public float t;

    public gc1(u12 u12Var, f12 f12Var, pr prVar, fc1 fc1Var) {
        Object obj = null;
        this.d = new p02(obj);
        this.e = new p02(obj);
        Path path = new Path();
        this.f = path;
        this.g = new kt1(1, 0);
        this.h = new RectF();
        this.i = new ArrayList();
        this.t = 0.0f;
        this.c = prVar;
        this.a = fc1Var.g;
        this.b = fc1Var.h;
        this.q = u12Var;
        this.j = fc1Var.a;
        path.setFillType(fc1Var.b);
        this.r = (int) (f12Var.b() / 32.0f);
        or orVarG = fc1Var.c.g();
        this.k = (dc1) orVarG;
        orVarG.a(this);
        prVar.f(orVarG);
        or orVarG2 = fc1Var.d.g();
        this.l = (x50) orVarG2;
        orVarG2.a(this);
        prVar.f(orVarG2);
        or orVarG3 = fc1Var.e.g();
        this.m = (dc1) orVarG3;
        orVarG3.a(this);
        prVar.f(orVarG3);
        or orVarG4 = fc1Var.f.g();
        this.n = (dc1) orVarG4;
        orVarG4.a(this);
        prVar.f(orVarG4);
        if (prVar.l() != null) {
            w21 w21VarG = ((dg) prVar.l().b).g();
            this.s = w21VarG;
            w21VarG.a(this);
            prVar.f(this.s);
        }
    }

    @Override // defpackage.kr
    public final void a() {
        this.q.invalidateSelf();
    }

    @Override // defpackage.md0
    public final void b(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            md0 md0Var = (md0) list2.get(i);
            if (md0Var instanceof yq2) {
                this.i.add((yq2) md0Var);
            }
        }
    }

    @Override // defpackage.vr1
    public final void c(xg0 xg0Var, Object obj) {
        PointF pointF = z12.a;
        if (obj == 4) {
            this.l.j(xg0Var);
            return;
        }
        ColorFilter colorFilter = z12.I;
        pr prVar = this.c;
        if (obj == colorFilter) {
            v74 v74Var = this.o;
            if (v74Var != null) {
                prVar.o(v74Var);
            }
            v74 v74Var2 = new v74(xg0Var, null);
            this.o = v74Var2;
            v74Var2.a(this);
            prVar.f(this.o);
            return;
        }
        if (obj == z12.J) {
            v74 v74Var3 = this.p;
            if (v74Var3 != null) {
                prVar.o(v74Var3);
            }
            this.d.a();
            this.e.a();
            v74 v74Var4 = new v74(xg0Var, null);
            this.p = v74Var4;
            v74Var4.a(this);
            prVar.f(this.p);
            return;
        }
        if (obj == z12.e) {
            or orVar = this.s;
            if (orVar != null) {
                orVar.j(xg0Var);
                return;
            }
            v74 v74Var5 = new v74(xg0Var, null);
            this.s = v74Var5;
            v74Var5.a(this);
            prVar.f(this.s);
        }
    }

    @Override // defpackage.vr1
    public final void d(ur1 ur1Var, int i, ArrayList arrayList, ur1 ur1Var2) {
        r92.g(ur1Var, i, arrayList, ur1Var2, this);
    }

    @Override // defpackage.jr0
    public final void e(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.f;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((yq2) arrayList.get(i)).g(), matrix);
                i++;
            }
        }
    }

    public final int[] f(int[] iArr) {
        v74 v74Var = this.p;
        if (v74Var != null) {
            Integer[] numArr = (Integer[]) v74Var.e();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    @Override // defpackage.md0
    public final String getName() {
        return this.a;
    }

    @Override // defpackage.jr0
    public final void h(Canvas canvas, Matrix matrix, int i, wr0 wr0Var) {
        float[] fArr;
        int[] iArr;
        Shader linearGradient;
        int[] iArr2;
        if (this.b) {
            return;
        }
        Path path = this.f;
        path.reset();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i2 >= arrayList.size()) {
                break;
            }
            path.addPath(((yq2) arrayList.get(i2)).g(), matrix);
            i2++;
        }
        path.computeBounds(this.h, false);
        int i3 = this.j;
        dc1 dc1Var = this.k;
        dc1 dc1Var2 = this.n;
        dc1 dc1Var3 = this.m;
        if (i3 == 1) {
            long jI = i();
            p02 p02Var = this.d;
            linearGradient = (LinearGradient) p02Var.c(jI);
            if (linearGradient == null) {
                PointF pointF = (PointF) dc1Var3.e();
                PointF pointF2 = (PointF) dc1Var2.e();
                cc1 cc1Var = (cc1) dc1Var.e();
                int[] iArrF = f(cc1Var.b);
                float[] fArr2 = cc1Var.a;
                if (iArrF.length < 2) {
                    fArr2 = new float[]{0.0f, 1.0f};
                    iArr2 = new int[]{iArrF[0], iArrF[0]};
                } else {
                    iArr2 = iArrF;
                }
                linearGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, iArr2, fArr2, Shader.TileMode.CLAMP);
                p02Var.h(linearGradient, jI);
            }
        } else {
            long jI2 = i();
            p02 p02Var2 = this.e;
            RadialGradient radialGradient = (RadialGradient) p02Var2.c(jI2);
            if (radialGradient != null) {
                linearGradient = radialGradient;
            } else {
                PointF pointF3 = (PointF) dc1Var3.e();
                PointF pointF4 = (PointF) dc1Var2.e();
                cc1 cc1Var2 = (cc1) dc1Var.e();
                int[] iArrF2 = f(cc1Var2.b);
                float[] fArr3 = cc1Var2.a;
                if (iArrF2.length < 2) {
                    iArr = new int[]{iArrF2[0], iArrF2[0]};
                    fArr = new float[]{0.0f, 1.0f};
                } else {
                    fArr = fArr3;
                    iArr = iArrF2;
                }
                float f = pointF3.x;
                float f2 = pointF3.y;
                float fHypot = (float) Math.hypot(pointF4.x - f, pointF4.y - f2);
                if (fHypot <= 0.0f) {
                    fHypot = 0.001f;
                }
                RadialGradient radialGradient2 = new RadialGradient(f, f2, fHypot, iArr, fArr, Shader.TileMode.CLAMP);
                p02Var2.h(radialGradient2, jI2);
                linearGradient = radialGradient2;
            }
        }
        linearGradient.setLocalMatrix(matrix);
        kt1 kt1Var = this.g;
        kt1Var.setShader(linearGradient);
        v74 v74Var = this.o;
        if (v74Var != null) {
            kt1Var.setColorFilter((ColorFilter) v74Var.e());
        }
        or orVar = this.s;
        if (orVar != null) {
            float fFloatValue = ((Float) orVar.e()).floatValue();
            if (fFloatValue == 0.0f) {
                kt1Var.setMaskFilter(null);
            } else if (fFloatValue != this.t) {
                kt1Var.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.t = fFloatValue;
        }
        float fIntValue = ((Integer) this.l.e()).intValue() / 100.0f;
        kt1Var.setAlpha(r92.c((int) (i * fIntValue)));
        if (wr0Var != null) {
            wr0Var.a((int) (fIntValue * 255.0f), kt1Var);
        }
        canvas.drawPath(path, kt1Var);
    }

    public final int i() {
        float f = this.m.d;
        float f2 = this.r;
        int iRound = Math.round(f * f2);
        int iRound2 = Math.round(this.n.d * f2);
        int iRound3 = Math.round(this.k.d * f2);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }
}
