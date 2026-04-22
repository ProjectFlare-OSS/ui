package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zi3 extends pr {
    public final qd0 D;
    public final da0 E;
    public final zr0 F;

    public zi3(u12 u12Var, pt1 pt1Var, da0 da0Var, f12 f12Var) {
        super(u12Var, pt1Var);
        this.E = da0Var;
        qd0 qd0Var = new qd0(u12Var, this, new wi3("__container", pt1Var.a, false), f12Var);
        this.D = qd0Var;
        List list = Collections.EMPTY_LIST;
        qd0Var.b(list, list);
        jg jgVar = this.p.x;
        if (jgVar != null) {
            this.F = new zr0(this, this, jgVar);
        }
    }

    @Override // defpackage.pr, defpackage.vr1
    public final void c(xg0 xg0Var, Object obj) {
        super.c(xg0Var, obj);
        PointF pointF = z12.a;
        zr0 zr0Var = this.F;
        if (obj == 5 && zr0Var != null) {
            zr0Var.c.j(xg0Var);
            return;
        }
        if (obj == z12.E && zr0Var != null) {
            zr0Var.c(xg0Var);
            return;
        }
        if (obj == z12.F && zr0Var != null) {
            zr0Var.e.j(xg0Var);
            return;
        }
        if (obj == z12.G && zr0Var != null) {
            zr0Var.f.j(xg0Var);
        } else {
            if (obj != z12.H || zr0Var == null) {
                return;
            }
            zr0Var.g.j(xg0Var);
        }
    }

    @Override // defpackage.pr, defpackage.jr0
    public final void e(RectF rectF, Matrix matrix, boolean z) {
        super.e(rectF, matrix, z);
        this.D.e(rectF, this.n, z);
    }

    @Override // defpackage.pr
    public final void k(Canvas canvas, Matrix matrix, int i, wr0 wr0Var) {
        zr0 zr0Var = this.F;
        if (zr0Var != null) {
            wr0Var = zr0Var.b(matrix, i);
        }
        this.D.h(canvas, matrix, i, wr0Var);
    }

    @Override // defpackage.pr
    public final b93 l() {
        b93 b93Var = this.p.w;
        return b93Var != null ? b93Var : this.E.p.w;
    }

    @Override // defpackage.pr
    public final void p(ur1 ur1Var, int i, ArrayList arrayList, ur1 ur1Var2) {
        this.D.d(ur1Var, i, arrayList, ur1Var2);
    }
}
