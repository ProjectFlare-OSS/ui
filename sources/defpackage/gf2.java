package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gf2 extends Drawable.ConstantState {
    public ff2 a;
    public final y75 b;
    public boolean c;
    public final Rect d;
    public ColorStateList e;
    public ColorStateList f;
    public float g;
    public int h;
    public int i;
    public int j;
    public float k;
    public int l;
    public int m;
    public float n;
    public final Paint.Style o;

    public gf2(gf2 gf2Var) {
        gf2Var.getClass();
        this.d = new Rect();
        this.h = 255;
        this.l = -1;
        this.m = -16777216;
        this.o = Paint.Style.FILL_AND_STROKE;
        this.a = gf2Var.a;
        this.b = gf2Var.b;
        this.c = gf2Var.c;
        this.d = new Rect(gf2Var.d);
        this.e = gf2Var.e;
        this.f = gf2Var.f;
        this.g = gf2Var.g;
        this.h = gf2Var.h;
        this.i = gf2Var.i;
        this.j = gf2Var.j;
        this.k = gf2Var.k;
        this.l = gf2Var.l;
        this.m = gf2Var.m;
        this.n = gf2Var.n;
        this.o = gf2Var.o;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        hf2 hf2Var = new hf2(this);
        hf2Var.b = true;
        return hf2Var;
    }

    public gf2(ff2 ff2Var, y75 y75Var) {
        this.d = new Rect();
        this.h = 255;
        this.l = -1;
        this.m = -16777216;
        this.o = Paint.Style.FILL_AND_STROKE;
        this.a = ff2Var;
        this.b = y75Var;
    }
}
