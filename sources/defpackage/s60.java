package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.animation.PathInterpolator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s60 {
    public final int a;
    public final hy2 b;
    public fl1 c;
    public fl1 d;
    public iy2 e;
    public final ColorDrawable f;
    public final boolean g;
    public int h;

    static {
        new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);
        new PathInterpolator(0.6f, 0.0f, 1.0f, 1.0f);
        new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
        new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);
    }

    public s60(int i, int i2) {
        hy2 hy2Var = new hy2();
        hy2Var.a = -1;
        hy2Var.b = -1;
        fl1 fl1Var = fl1.e;
        hy2Var.c = fl1Var;
        hy2Var.d = false;
        hy2Var.e = null;
        hy2Var.f = 0.0f;
        hy2Var.g = 0.0f;
        hy2Var.h = 1.0f;
        this.b = hy2Var;
        this.c = fl1Var;
        this.d = fl1Var;
        this.e = null;
        if (i != 1 && i != 2 && i != 4 && i != 8) {
            xw.l(pk4.k(i, "Unexpected side: "));
            throw null;
        }
        this.a = i;
        ColorDrawable colorDrawable = new ColorDrawable();
        this.f = colorDrawable;
        this.h = 0;
        this.g = true;
        if (i2 != 0) {
            this.h = i2;
            colorDrawable.setColor(i2);
            hy2Var.e = colorDrawable;
            l92 l92Var = hy2Var.i;
            if (l92Var != null) {
                ((View) l92Var.c).setBackground(colorDrawable);
            }
        }
    }

    public final void a(float f) {
        float f2 = f * 1.0f;
        hy2 hy2Var = this.b;
        if (hy2Var.h != f2) {
            hy2Var.h = f2;
            l92 l92Var = hy2Var.i;
            if (l92Var != null) {
                ((View) l92Var.c).setAlpha(f2);
            }
        }
    }

    public final void b(float f) {
        float f2 = f * 1.0f;
        hy2 hy2Var = this.b;
        int i = this.a;
        if (i == 1) {
            float f3 = (-(1.0f - f2)) * hy2Var.a;
            if (hy2Var.f != f3) {
                hy2Var.f = f3;
                l92 l92Var = hy2Var.i;
                if (l92Var != null) {
                    ((View) l92Var.c).setTranslationX(f3);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            float f4 = (-(1.0f - f2)) * hy2Var.b;
            if (hy2Var.g != f4) {
                hy2Var.g = f4;
                l92 l92Var2 = hy2Var.i;
                if (l92Var2 != null) {
                    ((View) l92Var2.c).setTranslationY(f4);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 4) {
            float f5 = (1.0f - f2) * hy2Var.a;
            if (hy2Var.f != f5) {
                hy2Var.f = f5;
                l92 l92Var3 = hy2Var.i;
                if (l92Var3 != null) {
                    ((View) l92Var3.c).setTranslationX(f5);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 8) {
            return;
        }
        float f6 = (1.0f - f2) * hy2Var.b;
        if (hy2Var.g != f6) {
            hy2Var.g = f6;
            l92 l92Var4 = hy2Var.i;
            if (l92Var4 != null) {
                ((View) l92Var4.c).setTranslationY(f6);
            }
        }
    }
}
