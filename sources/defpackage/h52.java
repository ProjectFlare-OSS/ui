package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class h52 extends Drawable.ConstantState {
    public ni3 a;
    public qu0 b;
    public ColorStateList c;
    public ColorStateList d;
    public ColorStateList e;
    public ColorStateList f;
    public PorterDuff.Mode g;
    public Rect h;
    public final float i;
    public float j;
    public float k;
    public int l;
    public float m;
    public float n;
    public int o;
    public int p;
    public int q;
    public final Paint.Style r;

    public h52(h52 h52Var) {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = PorterDuff.Mode.SRC_IN;
        this.h = null;
        this.i = 1.0f;
        this.j = 1.0f;
        this.l = 255;
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = Paint.Style.FILL_AND_STROKE;
        this.a = h52Var.a;
        this.b = h52Var.b;
        this.k = h52Var.k;
        this.c = h52Var.c;
        this.d = h52Var.d;
        this.g = h52Var.g;
        this.f = h52Var.f;
        this.l = h52Var.l;
        this.i = h52Var.i;
        this.q = h52Var.q;
        this.o = h52Var.o;
        this.j = h52Var.j;
        this.m = h52Var.m;
        this.n = h52Var.n;
        this.p = h52Var.p;
        this.e = h52Var.e;
        this.r = h52Var.r;
        if (h52Var.h != null) {
            this.h = new Rect(h52Var.h);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        j52 j52Var = new j52(this);
        j52Var.f = true;
        j52Var.g = true;
        return j52Var;
    }

    public h52(ni3 ni3Var) {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = PorterDuff.Mode.SRC_IN;
        this.h = null;
        this.i = 1.0f;
        this.j = 1.0f;
        this.l = 255;
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = Paint.Style.FILL_AND_STROKE;
        this.a = ni3Var;
        this.b = null;
    }
}
