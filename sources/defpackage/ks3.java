package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ks3 extends as {
    public final pr q;
    public final String r;
    public final boolean s;
    public final x50 t;
    public v74 u;

    /* JADX WARN: Illegal instructions before constructor call */
    public ks3(u12 u12Var, pr prVar, lj3 lj3Var) {
        int iQ = nm4.q(lj3Var.g);
        Paint.Cap cap = iQ != 0 ? iQ != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iQ2 = nm4.q(lj3Var.h);
        super(u12Var, prVar, cap, iQ2 != 0 ? iQ2 != 1 ? iQ2 != 2 ? null : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER, lj3Var.i, lj3Var.e, lj3Var.f, lj3Var.c, lj3Var.b);
        this.q = prVar;
        this.r = lj3Var.a;
        this.s = lj3Var.j;
        or orVarG = lj3Var.d.g();
        this.t = (x50) orVarG;
        orVarG.a(this);
        prVar.f(orVarG);
    }

    @Override // defpackage.as, defpackage.vr1
    public final void c(xg0 xg0Var, Object obj) {
        super.c(xg0Var, obj);
        PointF pointF = z12.a;
        x50 x50Var = this.t;
        if (obj == 2) {
            x50Var.j(xg0Var);
            return;
        }
        if (obj == z12.I) {
            v74 v74Var = this.u;
            pr prVar = this.q;
            if (v74Var != null) {
                prVar.o(v74Var);
            }
            v74 v74Var2 = new v74(xg0Var, null);
            this.u = v74Var2;
            v74Var2.a(this);
            prVar.f(x50Var);
        }
    }

    @Override // defpackage.md0
    public final String getName() {
        return this.r;
    }

    @Override // defpackage.as, defpackage.jr0
    public final void h(Canvas canvas, Matrix matrix, int i, wr0 wr0Var) {
        if (this.s) {
            return;
        }
        x50 x50Var = this.t;
        int iL = x50Var.l(x50Var.c.f(), x50Var.c());
        kt1 kt1Var = this.i;
        kt1Var.setColor(iL);
        v74 v74Var = this.u;
        if (v74Var != null) {
            kt1Var.setColorFilter((ColorFilter) v74Var.e());
        }
        super.h(canvas, matrix, i, wr0Var);
    }
}
