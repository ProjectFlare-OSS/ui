package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hf2 extends Drawable {
    public gf2 a;
    public boolean b;
    public final Paint c;
    public final Paint d;
    public final RectF e;
    public final Path f;
    public mi3 g;
    public boolean h;

    public hf2(gf2 gf2Var) {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(0);
        this.c = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(0);
        this.d = paint2;
        this.e = new RectF();
        this.f = new Path();
        this.a = gf2Var;
        this.g = d(gf2Var.j, gf2Var);
    }

    public static mi3 d(int i, gf2 gf2Var) {
        if (i == 0) {
            return new h21(gf2Var);
        }
        if (i == 1) {
            return new lw2(gf2Var);
        }
        if (i == 2) {
            return new rs(gf2Var);
        }
        xw.l(pk4.l(i, "ShapeType(", ") is invalid."));
        return null;
    }

    public final Rect a() {
        Rect rect = this.a.d;
        Rect bounds = getBounds();
        bounds.getClass();
        return new Rect(bounds.left + rect.left, bounds.top + rect.top, bounds.right - rect.right, bounds.bottom - rect.bottom);
    }

    public final void b(ColorStateList colorStateList) {
        if (um1.d(this.a.e, colorStateList)) {
            return;
        }
        this.a.e = colorStateList;
        int[] state = getState();
        state.getClass();
        onStateChange(state);
    }

    public final void c(float f) {
        gf2 gf2Var = this.a;
        if (gf2Var.n == f) {
            return;
        }
        gf2Var.n = f;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Paint paint = this.c;
        int alpha = paint.getAlpha();
        int i = this.a.h;
        paint.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        float f = this.a.g;
        Paint paint2 = this.d;
        paint2.setStrokeWidth(f);
        int alpha2 = paint2.getAlpha();
        int i2 = this.a.h;
        paint2.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        boolean z = this.b;
        Path path = this.f;
        if (z) {
            Rect rectA = a();
            RectF rectF = this.e;
            rectF.set(rectA);
            gf2 gf2Var = this.a;
            ff2 ff2Var = gf2Var.a;
            Rect rect = gf2Var.d;
            float f2 = rect.left;
            float f3 = rect.top;
            float fWidth = rectF.width() + f2;
            float fHeight = rectF.height() + f3;
            path.reset();
            int i3 = ff2Var.a;
            if (i3 == 0) {
                float fMin = Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f);
                float fMin2 = Math.min(fMin, ff2Var.b);
                float fMin3 = Math.min(fMin, ff2Var.c);
                float fMin4 = Math.min(fMin, ff2Var.d);
                float fMin5 = Math.min(fMin, ff2Var.e);
                path.addRoundRect(f2, f3, fWidth, fHeight, new float[]{fMin2, fMin2, fMin3, fMin3, fMin4, fMin4, fMin5, fMin5}, Path.Direction.CW);
            } else if (i3 == 1) {
                path.addOval(f2, f3, fWidth, fHeight, Path.Direction.CW);
            }
            path.close();
            mi3 mi3Var = this.g;
            if (mi3Var != null) {
                mi3Var.b(a());
            }
            this.b = false;
        }
        Paint.Style style = this.a.o;
        Paint.Style style2 = Paint.Style.FILL_AND_STROKE;
        if (style == style2 || style == Paint.Style.FILL) {
            canvas.drawPath(path, paint);
        }
        mi3 mi3Var2 = this.g;
        if (mi3Var2 != null) {
            mi3Var2.c(canvas, path);
        }
        Paint.Style style3 = this.a.o;
        if ((style3 == style2 || style3 == Paint.Style.STROKE) && paint2.getStrokeWidth() > 0.0f) {
            canvas.drawPath(path, paint2);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.getClass();
        int i = this.a.a.a;
        if (i == 0) {
            outline.setRect(a());
        } else {
            if (i != 1) {
                return;
            }
            outline.setOval(a());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (!this.h) {
            this.b = true;
        }
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        return super.isStateful() || ((colorStateList = this.a.e) != null && colorStateList.isStateful());
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        gf2 gf2Var = new gf2(this.a);
        this.a = gf2Var;
        mi3 mi3Var = this.g;
        if (mi3Var == null) {
            return this;
        }
        mi3Var.a(gf2Var);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        this.b = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        iArr.getClass();
        ColorStateList colorStateList = this.a.e;
        boolean z = true;
        boolean z2 = false;
        if (colorStateList != null && color2 != (colorForState2 = colorStateList.getColorForState(iArr, (color2 = (paint2 = this.c).getColor())))) {
            paint2.setColor(colorForState2);
            z2 = true;
        }
        ColorStateList colorStateList2 = this.a.f;
        if (colorStateList2 == null || color == (colorForState = colorStateList2.getColorForState(iArr, (color = (paint = this.d).getColor())))) {
            z = z2;
        } else {
            paint.setColor(colorForState);
        }
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        gf2 gf2Var = this.a;
        if (gf2Var.h != i) {
            gf2Var.h = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        this.h = true;
        boolean visible = super.setVisible(z, z2);
        this.h = false;
        return visible;
    }
}
