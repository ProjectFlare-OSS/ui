package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dj1 extends pr {
    public final kt1 D;
    public final Rect E;
    public final Rect F;
    public final RectF G;
    public final x12 H;
    public v74 I;
    public v74 J;
    public final zr0 K;
    public gh2 L;
    public y75 M;

    public dj1(u12 u12Var, pt1 pt1Var) {
        super(u12Var, pt1Var);
        this.D = new kt1(3, 0);
        this.E = new Rect();
        this.F = new Rect();
        this.G = new RectF();
        String str = pt1Var.g;
        f12 f12Var = u12Var.a;
        this.H = f12Var == null ? null : (x12) ((HashMap) f12Var.c()).get(str);
        jg jgVar = this.p.x;
        if (jgVar != null) {
            this.K = new zr0(this, this, jgVar);
        }
    }

    @Override // defpackage.pr, defpackage.vr1
    public final void c(xg0 xg0Var, Object obj) {
        super.c(xg0Var, obj);
        if (obj == z12.I) {
            this.I = new v74(xg0Var, null);
            return;
        }
        if (obj == z12.L) {
            this.J = new v74(xg0Var, null);
            return;
        }
        zr0 zr0Var = this.K;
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
        Bitmap bitmapS;
        super.e(rectF, matrix, z);
        x12 x12Var = this.H;
        if (x12Var != null) {
            int i = x12Var.b;
            int i2 = x12Var.a;
            float fC = r74.c();
            if (this.o.m || (bitmapS = s()) == null) {
                rectF.set(0.0f, 0.0f, i2 * fC, i * fC);
            } else {
                rectF.set(0.0f, 0.0f, bitmapS.getWidth() * fC, bitmapS.getHeight() * fC);
            }
            this.n.mapRect(rectF);
        }
    }

    @Override // defpackage.pr
    public final void k(Canvas canvas, Matrix matrix, int i, wr0 wr0Var) {
        x12 x12Var;
        Bitmap bitmapS = s();
        if (bitmapS == null || bitmapS.isRecycled() || (x12Var = this.H) == null) {
            return;
        }
        float fC = r74.c();
        kt1 kt1Var = this.D;
        kt1Var.setAlpha(i);
        v74 v74Var = this.I;
        if (v74Var != null) {
            kt1Var.setColorFilter((ColorFilter) v74Var.e());
        }
        zr0 zr0Var = this.K;
        if (zr0Var != null) {
            wr0Var = zr0Var.b(matrix, i);
        }
        int width = bitmapS.getWidth();
        int height = bitmapS.getHeight();
        Rect rect = this.E;
        rect.set(0, 0, width, height);
        boolean z = this.o.m;
        Rect rect2 = this.F;
        if (z) {
            rect2.set(0, 0, (int) (x12Var.a * fC), (int) (x12Var.b * fC));
        } else {
            rect2.set(0, 0, (int) (bitmapS.getWidth() * fC), (int) (bitmapS.getHeight() * fC));
        }
        boolean z2 = wr0Var != null;
        if (z2) {
            if (this.L == null) {
                this.L = new gh2();
            }
            if (this.M == null) {
                this.M = new y75();
            }
            y75 y75Var = this.M;
            y75Var.b = 255;
            y75Var.c = null;
            wr0Var.getClass();
            wr0 wr0Var2 = new wr0(wr0Var);
            y75Var.c = wr0Var2;
            wr0Var2.b(i);
            float f = rect2.left;
            float f2 = rect2.top;
            float f3 = rect2.right;
            float f4 = rect2.bottom;
            RectF rectF = this.G;
            rectF.set(f, f2, f3, f4);
            matrix.mapRect(rectF);
            canvas = this.L.e(canvas, rectF, this.M);
        }
        canvas.save();
        canvas.concat(matrix);
        canvas.drawBitmap(bitmapS, rect, rect2, kt1Var);
        if (z2) {
            this.L.c();
            if (this.L.c == 4) {
                return;
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap s() {
        /*
            Method dump skipped, instruction units count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj1.s():android.graphics.Bitmap");
    }
}
