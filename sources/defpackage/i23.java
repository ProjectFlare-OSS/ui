package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i23 implements kr, wr1, yq2 {
    public final String c;
    public final boolean d;
    public final u12 e;
    public final or f;
    public final or g;
    public final w21 h;
    public boolean k;
    public final Path a = new Path();
    public final RectF b = new RectF();
    public final b93 i = new b93(16);
    public or j = null;

    public i23(u12 u12Var, pr prVar, j23 j23Var) {
        this.c = j23Var.b;
        this.d = j23Var.d;
        this.e = u12Var;
        or orVarG = j23Var.e.g();
        this.f = orVarG;
        or orVarG2 = ((mg) j23Var.f).g();
        this.g = orVarG2;
        w21 w21VarG = j23Var.c.g();
        this.h = w21VarG;
        prVar.f(orVarG);
        prVar.f(orVarG2);
        prVar.f(w21VarG);
        orVarG.a(this);
        orVarG2.a(this);
        w21VarG.a(this);
    }

    @Override // defpackage.kr
    public final void a() {
        this.k = false;
        this.e.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    @Override // defpackage.md0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.util.List r5, java.util.List r6) {
        /*
            r4 = this;
            r6 = 0
        L1:
            r0 = r5
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            if (r6 >= r1) goto L36
            java.lang.Object r0 = r0.get(r6)
            md0 r0 = (defpackage.md0) r0
            boolean r1 = r0 instanceof defpackage.o34
            if (r1 == 0) goto L29
            r1 = r0
            o34 r1 = (defpackage.o34) r1
            int r2 = r1.c
            r3 = 1
            if (r2 != r3) goto L29
            b93 r0 = r4.i
            java.lang.Object r0 = r0.b
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r1)
            r1.c(r4)
            goto L33
        L29:
            boolean r1 = r0 instanceof defpackage.l93
            if (r1 == 0) goto L33
            l93 r0 = (defpackage.l93) r0
            or r0 = r0.b
            r4.j = r0
        L33:
            int r6 = r6 + 1
            goto L1
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i23.b(java.util.List, java.util.List):void");
    }

    @Override // defpackage.vr1
    public final void c(xg0 xg0Var, Object obj) {
        if (obj == z12.g) {
            this.g.j(xg0Var);
        } else if (obj == z12.i) {
            this.f.j(xg0Var);
        } else if (obj == z12.h) {
            this.h.j(xg0Var);
        }
    }

    @Override // defpackage.vr1
    public final void d(ur1 ur1Var, int i, ArrayList arrayList, ur1 ur1Var2) {
        r92.g(ur1Var, i, arrayList, ur1Var2, this);
    }

    @Override // defpackage.yq2
    public final Path g() {
        float f;
        or orVar;
        boolean z = this.k;
        Path path = this.a;
        if (z) {
            return path;
        }
        path.reset();
        if (this.d) {
            this.k = true;
            return path;
        }
        PointF pointF = (PointF) this.g.e();
        float f2 = pointF.x / 2.0f;
        float f3 = pointF.y / 2.0f;
        w21 w21Var = this.h;
        float fL = w21Var == null ? 0.0f : w21Var.l();
        if (fL == 0.0f && (orVar = this.j) != null) {
            fL = Math.min(((Float) orVar.e()).floatValue(), Math.min(f2, f3));
        }
        float fMin = Math.min(f2, f3);
        if (fL > fMin) {
            fL = fMin;
        }
        PointF pointF2 = (PointF) this.f.e();
        path.moveTo(pointF2.x + f2, (pointF2.y - f3) + fL);
        path.lineTo(pointF2.x + f2, (pointF2.y + f3) - fL);
        RectF rectF = this.b;
        if (fL > 0.0f) {
            float f4 = pointF2.x + f2;
            float f5 = fL * 2.0f;
            f = 2.0f;
            float f6 = pointF2.y + f3;
            rectF.set(f4 - f5, f6 - f5, f4, f6);
            path.arcTo(rectF, 0.0f, 90.0f, false);
        } else {
            f = 2.0f;
        }
        path.lineTo((pointF2.x - f2) + fL, pointF2.y + f3);
        if (fL > 0.0f) {
            float f7 = pointF2.x - f2;
            float f8 = pointF2.y + f3;
            float f9 = fL * f;
            rectF.set(f7, f8 - f9, f9 + f7, f8);
            path.arcTo(rectF, 90.0f, 90.0f, false);
        }
        path.lineTo(pointF2.x - f2, (pointF2.y - f3) + fL);
        if (fL > 0.0f) {
            float f10 = pointF2.x - f2;
            float f11 = pointF2.y - f3;
            float f12 = fL * f;
            rectF.set(f10, f11, f10 + f12, f12 + f11);
            path.arcTo(rectF, 180.0f, 90.0f, false);
        }
        path.lineTo((pointF2.x + f2) - fL, pointF2.y - f3);
        if (fL > 0.0f) {
            float f13 = pointF2.x + f2;
            float f14 = fL * f;
            float f15 = pointF2.y - f3;
            rectF.set(f13 - f14, f15, f13, f14 + f15);
            path.arcTo(rectF, 270.0f, 90.0f, false);
        }
        path.close();
        this.i.j(path);
        this.k = true;
        return path;
    }

    @Override // defpackage.md0
    public final String getName() {
        return this.c;
    }
}
