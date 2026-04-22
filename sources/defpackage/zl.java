package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class zl {
    public final rl d;
    public xo3 a = null;
    public float b = 0.0f;
    public final ArrayList c = new ArrayList();
    public boolean e = false;

    public zl(s15 s15Var) {
        this.d = new rl(this, s15Var);
    }

    public final void a(zw1 zw1Var, int i) {
        xo3 xo3VarJ = zw1Var.j(i);
        rl rlVar = this.d;
        rlVar.g(xo3VarJ, 1.0f);
        rlVar.g(zw1Var.j(i), -1.0f);
    }

    public final void b(xo3 xo3Var, xo3 xo3Var2, xo3 xo3Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        rl rlVar = this.d;
        if (z) {
            rlVar.g(xo3Var, 1.0f);
            rlVar.g(xo3Var2, -1.0f);
            rlVar.g(xo3Var3, -1.0f);
        } else {
            rlVar.g(xo3Var, -1.0f);
            rlVar.g(xo3Var2, 1.0f);
            rlVar.g(xo3Var3, 1.0f);
        }
    }

    public final void c(xo3 xo3Var, xo3 xo3Var2, xo3 xo3Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        rl rlVar = this.d;
        if (z) {
            rlVar.g(xo3Var, 1.0f);
            rlVar.g(xo3Var2, -1.0f);
            rlVar.g(xo3Var3, 1.0f);
        } else {
            rlVar.g(xo3Var, -1.0f);
            rlVar.g(xo3Var2, 1.0f);
            rlVar.g(xo3Var3, -1.0f);
        }
    }

    public xo3 d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        return this.a == null && this.b == 0.0f && this.d.d() == 0;
    }

    public final xo3 f(boolean[] zArr, xo3 xo3Var) {
        int i;
        rl rlVar = this.d;
        int iD = rlVar.d();
        xo3 xo3Var2 = null;
        float f = 0.0f;
        for (int i2 = 0; i2 < iD; i2++) {
            float f2 = rlVar.f(i2);
            if (f2 < 0.0f) {
                xo3 xo3VarE = rlVar.e(i2);
                if ((zArr == null || !zArr[xo3VarE.b]) && xo3VarE != xo3Var && (((i = xo3VarE.l) == 3 || i == 4) && f2 < f)) {
                    f = f2;
                    xo3Var2 = xo3VarE;
                }
            }
        }
        return xo3Var2;
    }

    public final void g(xo3 xo3Var) {
        xo3 xo3Var2 = this.a;
        rl rlVar = this.d;
        if (xo3Var2 != null) {
            rlVar.g(xo3Var2, -1.0f);
            this.a.c = -1;
            this.a = null;
        }
        float fH = rlVar.h(xo3Var, true) * (-1.0f);
        this.a = xo3Var;
        if (fH == 1.0f) {
            return;
        }
        this.b /= fH;
        int i = rlVar.h;
        for (int i2 = 0; i != -1 && i2 < rlVar.a; i2++) {
            float[] fArr = rlVar.g;
            fArr[i] = fArr[i] / fH;
            i = rlVar.f[i];
        }
    }

    public final void h(zw1 zw1Var, xo3 xo3Var, boolean z) {
        if (xo3Var.f) {
            rl rlVar = this.d;
            float fC = rlVar.c(xo3Var);
            this.b = (xo3Var.e * fC) + this.b;
            rlVar.h(xo3Var, z);
            if (z) {
                xo3Var.b(this);
            }
            if (rlVar.d() == 0) {
                this.e = true;
                zw1Var.b = true;
            }
        }
    }

    public void i(zw1 zw1Var, zl zlVar, boolean z) {
        rl rlVar = this.d;
        rlVar.getClass();
        float fC = rlVar.c(zlVar.a);
        rlVar.h(zlVar.a, z);
        rl rlVar2 = zlVar.d;
        int iD = rlVar2.d();
        for (int i = 0; i < iD; i++) {
            xo3 xo3VarE = rlVar2.e(i);
            rlVar.a(xo3VarE, rlVar2.c(xo3VarE) * fC, z);
        }
        this.b = (zlVar.b * fC) + this.b;
        if (z) {
            zlVar.a.b(this);
        }
        if (this.a == null || rlVar.d() != 0) {
            return;
        }
        this.e = true;
        zw1Var.b = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r10 = this;
            xo3 r0 = r10.a
            if (r0 != 0) goto L7
            java.lang.String r0 = "0"
            goto L17
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            xo3 r1 = r10.a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L17:
            java.lang.String r1 = " = "
            java.lang.String r0 = r0.concat(r1)
            float r1 = r10.b
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L39
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            float r0 = r10.b
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = r4
            goto L3a
        L39:
            r1 = r3
        L3a:
            rl r10 = r10.d
            int r5 = r10.d()
        L40:
            if (r3 >= r5) goto L9c
            xo3 r6 = r10.e(r3)
            if (r6 != 0) goto L49
            goto L99
        L49:
            float r7 = r10.f(r3)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L52
            goto L99
        L52:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L66
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 >= 0) goto L76
            java.lang.String r1 = "- "
            java.lang.String r0 = r0.concat(r1)
        L64:
            float r7 = r7 * r9
            goto L76
        L66:
            if (r8 <= 0) goto L6f
            java.lang.String r1 = " + "
            java.lang.String r0 = r0.concat(r1)
            goto L76
        L6f:
            java.lang.String r1 = " - "
            java.lang.String r0 = r0.concat(r1)
            goto L64
        L76:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L81
            java.lang.String r0 = r0.concat(r6)
            goto L98
        L81:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        L98:
            r1 = r4
        L99:
            int r3 = r3 + 1
            goto L40
        L9c:
            if (r1 != 0) goto La5
            java.lang.String r10 = "0.0"
            java.lang.String r10 = r0.concat(r10)
            return r10
        La5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zl.toString():java.lang.String");
    }
}
