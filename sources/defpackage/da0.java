package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class da0 extends pr {
    public or D;
    public final ArrayList E;
    public final RectF F;
    public final RectF G;
    public final RectF H;
    public final gh2 I;
    public final y75 J;
    public float K;
    public boolean L;
    public final zr0 M;

    public da0(u12 u12Var, pt1 pt1Var, List list, f12 f12Var) {
        pr prVar;
        pr da0Var;
        String str;
        super(u12Var, pt1Var);
        this.E = new ArrayList();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new RectF();
        this.I = new gh2();
        this.J = new y75();
        this.L = true;
        dg dgVar = pt1Var.s;
        if (dgVar != null) {
            w21 w21VarG = dgVar.g();
            this.D = w21VarG;
            f(w21VarG);
            this.D.a(this);
        } else {
            this.D = null;
        }
        p02 p02Var = new p02(f12Var.j.size());
        int size = list.size() - 1;
        pr prVar2 = null;
        while (true) {
            if (size < 0) {
                for (int i = 0; i < p02Var.j(); i++) {
                    pr prVar3 = (pr) p02Var.c(p02Var.g(i));
                    if (prVar3 != null && (prVar = (pr) p02Var.c(prVar3.p.f)) != null) {
                        prVar3.t = prVar;
                    }
                }
                jg jgVar = this.p.x;
                if (jgVar != null) {
                    this.M = new zr0(this, this, jgVar);
                    return;
                }
                return;
            }
            pt1 pt1Var2 = (pt1) list.get(size);
            int iQ = nm4.q(pt1Var2.e);
            if (iQ == 0) {
                da0Var = new da0(u12Var, pt1Var2, (List) f12Var.c.get(pt1Var2.g), f12Var);
            } else if (iQ == 1) {
                da0Var = new wo3(u12Var, pt1Var2);
            } else if (iQ == 2) {
                da0Var = new dj1(u12Var, pt1Var2);
            } else if (iQ == 3) {
                da0Var = new og2(u12Var, pt1Var2);
            } else if (iQ == 4) {
                da0Var = new zi3(u12Var, pt1Var2, this, f12Var);
            } else if (iQ != 5) {
                switch (pt1Var2.e) {
                    case 1:
                        str = "PRE_COMP";
                        break;
                    case 2:
                        str = "SOLID";
                        break;
                    case 3:
                        str = "IMAGE";
                        break;
                    case 4:
                        str = "NULL";
                        break;
                    case 5:
                        str = "SHAPE";
                        break;
                    case 6:
                        str = "TEXT";
                        break;
                    case 7:
                        str = "UNKNOWN";
                        break;
                    default:
                        str = "null";
                        break;
                }
                h02.b("Unknown layer type ".concat(str));
                da0Var = null;
            } else {
                da0Var = new my3(u12Var, pt1Var2);
            }
            if (da0Var != null) {
                p02Var.h(da0Var, da0Var.p.d);
                if (prVar2 != null) {
                    prVar2.s = da0Var;
                    prVar2 = null;
                } else {
                    this.E.add(0, da0Var);
                    int iQ2 = nm4.q(pt1Var2.u);
                    if (iQ2 == 1 || iQ2 == 2) {
                        prVar2 = da0Var;
                    }
                }
            }
            size--;
        }
    }

    @Override // defpackage.pr, defpackage.vr1
    public final void c(xg0 xg0Var, Object obj) {
        super.c(xg0Var, obj);
        if (obj == z12.C) {
            v74 v74Var = new v74(xg0Var, null);
            this.D = v74Var;
            v74Var.a(this);
            f(this.D);
            return;
        }
        zr0 zr0Var = this.M;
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
        ArrayList arrayList = this.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.F;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((pr) arrayList.get(size)).e(rectF2, this.n, true);
            rectF.union(rectF2);
        }
    }

    @Override // defpackage.pr
    public final void k(Canvas canvas, Matrix matrix, int i, wr0 wr0Var) {
        Canvas canvasE;
        zr0 zr0Var = this.M;
        int i2 = 0;
        boolean z = (wr0Var == null && zr0Var == null) ? false : true;
        u12 u12Var = this.o;
        boolean z2 = u12Var.s;
        ArrayList arrayList = this.E;
        boolean z3 = (z2 && arrayList.size() > 1 && i != 255) || (z && u12Var.t);
        int i3 = z3 ? 255 : i;
        if (zr0Var != null) {
            wr0Var = zr0Var.b(matrix, i3);
        }
        boolean z4 = this.L;
        pt1 pt1Var = this.p;
        RectF rectF = this.G;
        if (z4 || !"__container".equals(pt1Var.c)) {
            rectF.set(0.0f, 0.0f, pt1Var.o, pt1Var.p);
            matrix.mapRect(rectF);
        } else {
            rectF.setEmpty();
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                RectF rectF2 = this.H;
                ((pr) obj).e(rectF2, matrix, true);
                rectF.union(rectF2);
            }
        }
        gh2 gh2Var = this.I;
        if (z3) {
            y75 y75Var = this.J;
            y75Var.c = null;
            y75Var.b = i;
            if (wr0Var != null) {
                if (Color.alpha(wr0Var.d) > 0) {
                    y75Var.c = wr0Var;
                } else {
                    y75Var.c = null;
                }
                wr0Var = null;
            }
            canvasE = gh2Var.e(canvas, rectF, y75Var);
        } else {
            canvasE = canvas;
        }
        canvas.save();
        if (canvas.clipRect(rectF)) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((pr) arrayList.get(size2)).h(canvasE, matrix, i3, wr0Var);
            }
        }
        if (z3) {
            gh2Var.c();
        }
        canvas.restore();
    }

    @Override // defpackage.pr
    public final void p(ur1 ur1Var, int i, ArrayList arrayList, ur1 ur1Var2) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.E;
            if (i2 >= arrayList2.size()) {
                return;
            }
            ((pr) arrayList2.get(i2)).d(ur1Var, i, arrayList, ur1Var2);
            i2++;
        }
    }

    @Override // defpackage.pr
    public final void q(boolean z) {
        super.q(z);
        ArrayList arrayList = this.E;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pr) obj).q(z);
        }
    }

    @Override // defpackage.pr
    public final void r(float f) {
        this.K = f;
        super.r(f);
        or orVar = this.D;
        pt1 pt1Var = this.p;
        if (orVar != null) {
            f12 f12Var = this.o.a;
            f = ((((Float) orVar.e()).floatValue() * pt1Var.b.n) - pt1Var.b.l) / ((f12Var.m - f12Var.l) + 0.01f);
        }
        if (this.D == null) {
            float f2 = pt1Var.n;
            f12 f12Var2 = pt1Var.b;
            f -= f2 / (f12Var2.m - f12Var2.l);
        }
        if (pt1Var.m != 0.0f && !"__container".equals(pt1Var.c)) {
            f /= pt1Var.m;
        }
        ArrayList arrayList = this.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((pr) arrayList.get(size)).r(f);
        }
    }
}
