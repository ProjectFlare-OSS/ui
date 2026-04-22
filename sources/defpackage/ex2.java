package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ex2 extends zl {
    public xo3[] f;
    public xo3[] g;
    public int h;
    public l92 i;

    @Override // defpackage.zl
    public final xo3 d(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.h; i2++) {
            xo3[] xo3VarArr = this.f;
            xo3 xo3Var = xo3VarArr[i2];
            if (!zArr[xo3Var.b]) {
                l92 l92Var = this.i;
                l92Var.b = xo3Var;
                int i3 = 8;
                if (i == -1) {
                    while (i3 >= 0) {
                        float f = ((xo3) l92Var.b).h[i3];
                        if (f <= 0.0f) {
                            if (f < 0.0f) {
                                i = i2;
                                break;
                            }
                            i3--;
                        }
                    }
                } else {
                    xo3 xo3Var2 = xo3VarArr[i];
                    while (true) {
                        if (i3 >= 0) {
                            float f2 = xo3Var2.h[i3];
                            float f3 = ((xo3) l92Var.b).h[i3];
                            if (f3 == f2) {
                                i3--;
                            } else if (f3 < f2) {
                            }
                        }
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f[i];
    }

    @Override // defpackage.zl
    public final boolean e() {
        return this.h == 0;
    }

    @Override // defpackage.zl
    public final void i(zw1 zw1Var, zl zlVar, boolean z) {
        xo3 xo3Var = zlVar.a;
        if (xo3Var == null) {
            return;
        }
        float[] fArr = xo3Var.h;
        rl rlVar = zlVar.d;
        int iD = rlVar.d();
        for (int i = 0; i < iD; i++) {
            xo3 xo3VarE = rlVar.e(i);
            float f = rlVar.f(i);
            l92 l92Var = this.i;
            l92Var.b = xo3VarE;
            if (xo3VarE.a) {
                boolean z2 = true;
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr2 = ((xo3) l92Var.b).h;
                    float f2 = (fArr[i2] * f) + fArr2[i2];
                    fArr2[i2] = f2;
                    if (Math.abs(f2) < 1.0E-4f) {
                        ((xo3) l92Var.b).h[i2] = 0.0f;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((ex2) l92Var.c).k((xo3) l92Var.b);
                }
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f3 = fArr[i3];
                    if (f3 != 0.0f) {
                        float f4 = f3 * f;
                        if (Math.abs(f4) < 1.0E-4f) {
                            f4 = 0.0f;
                        }
                        ((xo3) l92Var.b).h[i3] = f4;
                    } else {
                        ((xo3) l92Var.b).h[i3] = 0.0f;
                    }
                }
                j(xo3VarE);
            }
            this.b = (zlVar.b * f) + this.b;
        }
        k(xo3Var);
    }

    public final void j(xo3 xo3Var) {
        int i;
        xo3[] xo3VarArr;
        int i2 = this.h + 1;
        xo3[] xo3VarArr2 = this.f;
        if (i2 > xo3VarArr2.length) {
            xo3[] xo3VarArr3 = (xo3[]) Arrays.copyOf(xo3VarArr2, xo3VarArr2.length * 2);
            this.f = xo3VarArr3;
            this.g = (xo3[]) Arrays.copyOf(xo3VarArr3, xo3VarArr3.length * 2);
        }
        xo3[] xo3VarArr4 = this.f;
        int i3 = this.h;
        xo3VarArr4[i3] = xo3Var;
        int i4 = i3 + 1;
        this.h = i4;
        if (i4 > 1 && xo3VarArr4[i3].b > xo3Var.b) {
            int i5 = 0;
            while (true) {
                i = this.h;
                xo3VarArr = this.g;
                if (i5 >= i) {
                    break;
                }
                xo3VarArr[i5] = this.f[i5];
                i5++;
            }
            Arrays.sort(xo3VarArr, 0, i, new w41(16));
            for (int i6 = 0; i6 < this.h; i6++) {
                this.f[i6] = this.g[i6];
            }
        }
        xo3Var.a = true;
        xo3Var.a(this);
    }

    public final void k(xo3 xo3Var) {
        int i = 0;
        while (i < this.h) {
            if (this.f[i] == xo3Var) {
                while (true) {
                    int i2 = this.h;
                    if (i >= i2 - 1) {
                        this.h = i2 - 1;
                        xo3Var.a = false;
                        return;
                    } else {
                        xo3[] xo3VarArr = this.f;
                        int i3 = i + 1;
                        xo3VarArr[i] = xo3VarArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.zl
    public final String toString() {
        l92 l92Var = this.i;
        String str = " goal -> (" + this.b + ") : ";
        for (int i = 0; i < this.h; i++) {
            l92Var.b = this.f[i];
            str = str + l92Var + " ";
        }
        return str;
    }
}
