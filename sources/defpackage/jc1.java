package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jc1 extends as {
    public v74 A;
    public final String q;
    public final boolean r;
    public final p02 s;
    public final p02 t;
    public final RectF u;
    public final int v;
    public final int w;
    public final dc1 x;
    public final dc1 y;
    public final dc1 z;

    /* JADX WARN: Illegal instructions before constructor call */
    public jc1(u12 u12Var, pr prVar, ic1 ic1Var) {
        Paint.Join join;
        Paint.Join join2;
        int iQ = nm4.q(ic1Var.h);
        Paint.Cap cap = iQ != 0 ? iQ != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iQ2 = nm4.q(ic1Var.i);
        Object obj = null;
        if (iQ2 == 0) {
            join = Paint.Join.MITER;
        } else if (iQ2 == 1) {
            join = Paint.Join.ROUND;
        } else {
            if (iQ2 != 2) {
                join2 = null;
                super(u12Var, prVar, cap, join2, ic1Var.j, ic1Var.d, ic1Var.g, ic1Var.k, ic1Var.l);
                this.s = new p02(obj);
                this.t = new p02(obj);
                this.u = new RectF();
                this.q = ic1Var.a;
                this.v = ic1Var.b;
                this.r = ic1Var.m;
                this.w = (int) (u12Var.a.b() / 32.0f);
                or orVarG = ic1Var.c.g();
                this.x = (dc1) orVarG;
                orVarG.a(this);
                prVar.f(orVarG);
                or orVarG2 = ic1Var.e.g();
                this.y = (dc1) orVarG2;
                orVarG2.a(this);
                prVar.f(orVarG2);
                or orVarG3 = ic1Var.f.g();
                this.z = (dc1) orVarG3;
                orVarG3.a(this);
                prVar.f(orVarG3);
            }
            join = Paint.Join.BEVEL;
        }
        join2 = join;
        super(u12Var, prVar, cap, join2, ic1Var.j, ic1Var.d, ic1Var.g, ic1Var.k, ic1Var.l);
        this.s = new p02(obj);
        this.t = new p02(obj);
        this.u = new RectF();
        this.q = ic1Var.a;
        this.v = ic1Var.b;
        this.r = ic1Var.m;
        this.w = (int) (u12Var.a.b() / 32.0f);
        or orVarG4 = ic1Var.c.g();
        this.x = (dc1) orVarG4;
        orVarG4.a(this);
        prVar.f(orVarG4);
        or orVarG22 = ic1Var.e.g();
        this.y = (dc1) orVarG22;
        orVarG22.a(this);
        prVar.f(orVarG22);
        or orVarG32 = ic1Var.f.g();
        this.z = (dc1) orVarG32;
        orVarG32.a(this);
        prVar.f(orVarG32);
    }

    @Override // defpackage.as, defpackage.vr1
    public final void c(xg0 xg0Var, Object obj) {
        super.c(xg0Var, obj);
        if (obj == z12.J) {
            v74 v74Var = this.A;
            pr prVar = this.f;
            if (v74Var != null) {
                prVar.o(v74Var);
            }
            v74 v74Var2 = new v74(xg0Var, null);
            this.A = v74Var2;
            v74Var2.a(this);
            prVar.f(this.A);
        }
    }

    public final int[] f(int[] iArr) {
        v74 v74Var = this.A;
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
        return this.q;
    }

    @Override // defpackage.as, defpackage.jr0
    public final void h(Canvas canvas, Matrix matrix, int i, wr0 wr0Var) {
        Shader shader;
        Shader radialGradient;
        if (this.r) {
            return;
        }
        e(this.u, matrix, false);
        int i2 = this.v;
        dc1 dc1Var = this.x;
        dc1 dc1Var2 = this.z;
        dc1 dc1Var3 = this.y;
        if (i2 == 1) {
            long jI = i();
            p02 p02Var = this.s;
            shader = (LinearGradient) p02Var.c(jI);
            if (shader == null) {
                PointF pointF = (PointF) dc1Var3.e();
                PointF pointF2 = (PointF) dc1Var2.e();
                cc1 cc1Var = (cc1) dc1Var.e();
                radialGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, f(cc1Var.b), cc1Var.a, Shader.TileMode.CLAMP);
                p02Var.h(radialGradient, jI);
                shader = radialGradient;
            }
        } else {
            long jI2 = i();
            p02 p02Var2 = this.t;
            shader = (RadialGradient) p02Var2.c(jI2);
            if (shader == null) {
                PointF pointF3 = (PointF) dc1Var3.e();
                PointF pointF4 = (PointF) dc1Var2.e();
                cc1 cc1Var2 = (cc1) dc1Var.e();
                int[] iArrF = f(cc1Var2.b);
                float[] fArr = cc1Var2.a;
                radialGradient = new RadialGradient(pointF3.x, pointF3.y, (float) Math.hypot(pointF4.x - r10, pointF4.y - r11), iArrF, fArr, Shader.TileMode.CLAMP);
                p02Var2.h(radialGradient, jI2);
                shader = radialGradient;
            }
        }
        this.i.setShader(shader);
        super.h(canvas, matrix, i, wr0Var);
    }

    public final int i() {
        float f = this.y.d;
        float f2 = this.w;
        int iRound = Math.round(f * f2);
        int iRound2 = Math.round(this.z.d * f2);
        int iRound3 = Math.round(this.x.d * f2);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }
}
