package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.chip.Chip;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a30 extends j52 implements Drawable.Callback, ay3 {
    public static final int[] P0 = {R.attr.state_enabled};
    public static final ShapeDrawable Q0 = new ShapeDrawable(new OvalShape());
    public int A0;
    public boolean B0;
    public int C0;
    public int D0;
    public ColorFilter E0;
    public PorterDuffColorFilter F0;
    public ColorStateList G0;
    public ColorStateList H;
    public PorterDuff.Mode H0;
    public ColorStateList I;
    public int[] I0;
    public float J;
    public ColorStateList J0;
    public float K;
    public WeakReference K0;
    public ColorStateList L;
    public TextUtils.TruncateAt L0;
    public float M;
    public boolean M0;
    public ColorStateList N;
    public int N0;
    public CharSequence O;
    public boolean O0;
    public boolean P;
    public Drawable Q;
    public ColorStateList R;
    public float S;
    public boolean T;
    public boolean U;
    public Drawable V;
    public RippleDrawable W;
    public ColorStateList X;
    public float Y;
    public SpannableStringBuilder Z;
    public boolean a0;
    public boolean b0;
    public Drawable c0;
    public ColorStateList d0;
    public ma2 e0;
    public ma2 f0;
    public float g0;
    public float h0;
    public float i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public float n0;
    public final Context o0;
    public final Paint p0;
    public final Paint.FontMetrics q0;
    public final RectF r0;
    public final PointF s0;
    public final Path t0;
    public final by3 u0;
    public int v0;
    public int w0;
    public int x0;
    public int y0;
    public int z0;

    public a30(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, com.tombayley.volumepanel.R.style.Widget_MaterialComponents_Chip_Action);
        this.K = -1.0f;
        this.p0 = new Paint(1);
        this.q0 = new Paint.FontMetrics();
        this.r0 = new RectF();
        this.s0 = new PointF();
        this.t0 = new Path();
        this.D0 = 255;
        this.H0 = PorterDuff.Mode.SRC_IN;
        this.K0 = new WeakReference(null);
        o(context);
        this.o0 = context;
        by3 by3Var = new by3(this);
        this.u0 = by3Var;
        this.O = "";
        by3Var.a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = P0;
        setState(iArr);
        c0(iArr);
        this.M0 = true;
        Q0.setTint(-1);
    }

    public static boolean J(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean K(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public static void l0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public final void E(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        drawable.setLayoutDirection(getLayoutDirection());
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.V) {
            drawable.setTintList(this.X);
            if (drawable.isStateful()) {
                drawable.setState(this.I0);
                return;
            }
            return;
        }
        Drawable drawable2 = this.Q;
        if (drawable == drawable2 && this.T) {
            drawable2.setTintList(this.R);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    public final void F(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (j0() || i0()) {
            float f = this.g0 + this.h0;
            Drawable drawable = this.B0 ? this.c0 : this.Q;
            float intrinsicWidth = this.S;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (getLayoutDirection() == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + intrinsicWidth;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - intrinsicWidth;
            }
            Drawable drawable2 = this.B0 ? this.c0 : this.Q;
            float fCeil = this.S;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(z34.q(this.o0, 24));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    public final float G() {
        if (!j0() && !i0()) {
            return 0.0f;
        }
        float f = this.h0;
        Drawable drawable = this.B0 ? this.c0 : this.Q;
        float intrinsicWidth = this.S;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f + this.i0;
    }

    public final float H() {
        if (k0()) {
            return this.l0 + this.Y + this.m0;
        }
        return 0.0f;
    }

    public final float I() {
        return this.O0 ? l() : this.K;
    }

    public final void L() {
        z20 z20Var = (z20) this.K0.get();
        if (z20Var != null) {
            Chip chip = (Chip) z20Var;
            chip.c(chip.q);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean M(int[] r10, int[] r11) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a30.M(int[], int[]):boolean");
    }

    public final void N(boolean z) {
        if (this.a0 != z) {
            this.a0 = z;
            float fG = G();
            if (!z && this.B0) {
                this.B0 = false;
            }
            float fG2 = G();
            invalidateSelf();
            if (fG != fG2) {
                L();
            }
        }
    }

    public final void O(Drawable drawable) {
        if (this.c0 != drawable) {
            float fG = G();
            this.c0 = drawable;
            float fG2 = G();
            l0(this.c0);
            E(this.c0);
            invalidateSelf();
            if (fG != fG2) {
                L();
            }
        }
    }

    public final void P(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.d0 != colorStateList) {
            this.d0 = colorStateList;
            if (this.b0 && (drawable = this.c0) != null && this.a0) {
                drawable.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void Q(boolean z) {
        if (this.b0 != z) {
            boolean zI0 = i0();
            this.b0 = z;
            boolean zI02 = i0();
            if (zI0 != zI02) {
                Drawable drawable = this.c0;
                if (zI02) {
                    E(drawable);
                } else {
                    l0(drawable);
                }
                invalidateSelf();
                L();
            }
        }
    }

    public final void R(float f) {
        if (this.K != f) {
            this.K = f;
            setShapeAppearanceModel(j().a(f));
        }
    }

    public final void S(Drawable drawable) {
        Drawable drawable2 = this.Q;
        if (drawable2 == null) {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float fG = G();
            this.Q = drawable != null ? drawable.mutate() : null;
            float fG2 = G();
            l0(drawable2);
            if (j0()) {
                E(this.Q);
            }
            invalidateSelf();
            if (fG != fG2) {
                L();
            }
        }
    }

    public final void T(float f) {
        if (this.S != f) {
            float fG = G();
            this.S = f;
            float fG2 = G();
            invalidateSelf();
            if (fG != fG2) {
                L();
            }
        }
    }

    public final void U(ColorStateList colorStateList) {
        this.T = true;
        if (this.R != colorStateList) {
            this.R = colorStateList;
            if (j0()) {
                this.Q.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void V(boolean z) {
        if (this.P != z) {
            boolean zJ0 = j0();
            this.P = z;
            boolean zJ02 = j0();
            if (zJ0 != zJ02) {
                Drawable drawable = this.Q;
                if (zJ02) {
                    E(drawable);
                } else {
                    l0(drawable);
                }
                invalidateSelf();
                L();
            }
        }
    }

    public final void W(ColorStateList colorStateList) {
        if (this.L != colorStateList) {
            this.L = colorStateList;
            if (this.O0) {
                x(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void X(float f) {
        if (this.M != f) {
            this.M = f;
            this.p0.setStrokeWidth(f);
            if (this.O0) {
                z(f);
            }
            invalidateSelf();
        }
    }

    public final void Y(Drawable drawable) {
        Drawable drawable2 = this.V;
        if (drawable2 == null) {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float fH = H();
            this.V = drawable != null ? drawable.mutate() : null;
            this.W = new RippleDrawable(h83.b(this.N), this.V, Q0);
            float fH2 = H();
            l0(drawable2);
            if (k0()) {
                E(this.V);
            }
            invalidateSelf();
            if (fH != fH2) {
                L();
            }
        }
    }

    public final void Z(float f) {
        if (this.m0 != f) {
            this.m0 = f;
            invalidateSelf();
            if (k0()) {
                L();
            }
        }
    }

    @Override // defpackage.j52, defpackage.ay3
    public final void a() {
        L();
        invalidateSelf();
    }

    public final void a0(float f) {
        if (this.Y != f) {
            this.Y = f;
            invalidateSelf();
            if (k0()) {
                L();
            }
        }
    }

    public final void b0(float f) {
        if (this.l0 != f) {
            this.l0 = f;
            invalidateSelf();
            if (k0()) {
                L();
            }
        }
    }

    public final boolean c0(int[] iArr) {
        if (Arrays.equals(this.I0, iArr)) {
            return false;
        }
        this.I0 = iArr;
        if (k0()) {
            return M(getState(), iArr);
        }
        return false;
    }

    public final void d0(ColorStateList colorStateList) {
        if (this.X != colorStateList) {
            this.X = colorStateList;
            if (k0()) {
                this.V.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // defpackage.j52, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        Canvas canvas2;
        int iSaveLayerAlpha;
        float f;
        int i2;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i = this.D0) == 0) {
            return;
        }
        if (i < 255) {
            canvas2 = canvas;
            iSaveLayerAlpha = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i);
        } else {
            canvas2 = canvas;
            iSaveLayerAlpha = 0;
        }
        boolean z = this.O0;
        Paint paint = this.p0;
        RectF rectF = this.r0;
        if (!z) {
            paint.setColor(this.v0);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, I(), I(), paint);
        }
        if (!this.O0) {
            paint.setColor(this.w0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.E0;
            if (colorFilter == null) {
                colorFilter = this.F0;
            }
            paint.setColorFilter(colorFilter);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, I(), I(), paint);
        }
        if (this.O0) {
            super.draw(canvas);
        }
        if (this.M > 0.0f && !this.O0) {
            paint.setColor(this.y0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.O0) {
                ColorFilter colorFilter2 = this.E0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.F0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f2 = bounds.left;
            float f3 = this.M / 2.0f;
            rectF.set(f2 + f3, bounds.top + f3, bounds.right - f3, bounds.bottom - f3);
            float f4 = this.K - (this.M / 2.0f);
            canvas2.drawRoundRect(rectF, f4, f4, paint);
        }
        paint.setColor(this.z0);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        if (this.O0) {
            RectF rectF2 = new RectF(bounds);
            oi3 oi3VarD = this.b.a.d();
            float[] fArr = this.C;
            float f5 = this.b.j;
            te2 te2Var = this.r;
            qi3 qi3Var = this.s;
            f = 2.0f;
            Path path = this.t0;
            qi3Var.a(oi3VarD, fArr, f5, rectF2, te2Var, path);
            f(canvas2, paint, path, this.b.a.d(), this.C, h());
        } else {
            canvas2.drawRoundRect(rectF, I(), I(), paint);
            f = 2.0f;
        }
        if (j0()) {
            F(bounds, rectF);
            float f6 = rectF.left;
            float f7 = rectF.top;
            canvas2.translate(f6, f7);
            this.Q.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.Q.draw(canvas2);
            canvas2.translate(-f6, -f7);
        }
        if (i0()) {
            F(bounds, rectF);
            float f8 = rectF.left;
            float f9 = rectF.top;
            canvas2.translate(f8, f9);
            this.c0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.c0.draw(canvas2);
            canvas2.translate(-f8, -f9);
        }
        if (this.M0 && this.O != null) {
            PointF pointF = this.s0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.O;
            by3 by3Var = this.u0;
            if (charSequence != null) {
                float fG = G() + this.g0 + this.j0;
                if (getLayoutDirection() == 0) {
                    pointF.x = bounds.left + fG;
                } else {
                    pointF.x = bounds.right - fG;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = by3Var.a;
                Paint.FontMetrics fontMetrics = this.q0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / f);
            }
            rectF.setEmpty();
            if (this.O != null) {
                float fG2 = G() + this.g0 + this.j0;
                float fH = H() + this.n0 + this.k0;
                int layoutDirection = getLayoutDirection();
                int i3 = bounds.left;
                if (layoutDirection == 0) {
                    rectF.left = i3 + fG2;
                    rectF.right = bounds.right - fH;
                } else {
                    rectF.left = i3 + fH;
                    rectF.right = bounds.right - fG2;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
            sx3 sx3Var = by3Var.g;
            TextPaint textPaint2 = by3Var.a;
            if (sx3Var != null) {
                textPaint2.drawableState = getState();
                by3Var.g.d(this.o0, textPaint2, by3Var.b);
            }
            textPaint2.setTextAlign(align);
            boolean z2 = Math.round(by3Var.a(this.O.toString())) > Math.round(rectF.width());
            if (z2) {
                int iSave = canvas2.save();
                canvas2.clipRect(rectF);
                i2 = iSave;
            } else {
                i2 = 0;
            }
            CharSequence charSequenceEllipsize = this.O;
            if (z2 && this.L0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF.width(), this.L0);
            }
            canvas.drawText(charSequenceEllipsize, 0, charSequenceEllipsize.length(), pointF.x, pointF.y, textPaint2);
            canvas2 = canvas;
            if (z2) {
                canvas2.restoreToCount(i2);
            }
        }
        if (k0()) {
            rectF.setEmpty();
            if (k0()) {
                float f10 = this.n0 + this.m0;
                if (getLayoutDirection() == 0) {
                    float f11 = bounds.right - f10;
                    rectF.right = f11;
                    rectF.left = f11 - this.Y;
                } else {
                    float f12 = bounds.left + f10;
                    rectF.left = f12;
                    rectF.right = f12 + this.Y;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f13 = this.Y;
                float f14 = fExactCenterY - (f13 / f);
                rectF.top = f14;
                rectF.bottom = f14 + f13;
            }
            float f15 = rectF.left;
            float f16 = rectF.top;
            canvas2.translate(f15, f16);
            this.V.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.W.setBounds(this.V.getBounds());
            this.W.jumpToCurrentState();
            this.W.draw(canvas2);
            canvas2.translate(-f15, -f16);
        }
        if (this.D0 < 255) {
            canvas2.restoreToCount(iSaveLayerAlpha);
        }
    }

    public final void e0(boolean z) {
        if (this.U != z) {
            boolean zK0 = k0();
            this.U = z;
            boolean zK02 = k0();
            if (zK0 != zK02) {
                Drawable drawable = this.V;
                if (zK02) {
                    E(drawable);
                } else {
                    l0(drawable);
                }
                invalidateSelf();
                L();
            }
        }
    }

    public final void f0(float f) {
        if (this.i0 != f) {
            float fG = G();
            this.i0 = f;
            float fG2 = G();
            invalidateSelf();
            if (fG != fG2) {
                L();
            }
        }
    }

    public final void g0(float f) {
        if (this.h0 != f) {
            float fG = G();
            this.h0 = f;
            float fG2 = G();
            invalidateSelf();
            if (fG != fG2) {
                L();
            }
        }
    }

    @Override // defpackage.j52, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.D0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.E0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.J;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(H() + this.u0.a(this.O.toString()) + G() + this.g0 + this.j0 + this.k0 + this.n0), this.N0);
    }

    @Override // defpackage.j52, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // defpackage.j52, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.O0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.J, this.K);
        } else {
            outline.setRoundRect(bounds, this.K);
            outline2 = outline;
        }
        outline2.setAlpha(this.D0 / 255.0f);
    }

    public final void h0(ColorStateList colorStateList) {
        if (this.N != colorStateList) {
            this.N = colorStateList;
            this.J0 = null;
            onStateChange(getState());
        }
    }

    public final boolean i0() {
        return this.b0 && this.c0 != null && this.B0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // defpackage.j52, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (J(this.H) || J(this.I) || J(this.L)) {
            return true;
        }
        sx3 sx3Var = this.u0.g;
        if (sx3Var == null || (colorStateList = sx3Var.k) == null || !colorStateList.isStateful()) {
            return (this.b0 && this.c0 != null && this.a0) || K(this.Q) || K(this.c0) || J(this.G0);
        }
        return true;
    }

    public final boolean j0() {
        return this.P && this.Q != null;
    }

    public final boolean k0() {
        return this.U && this.V != null;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (j0()) {
            zOnLayoutDirectionChanged |= this.Q.setLayoutDirection(i);
        }
        if (i0()) {
            zOnLayoutDirectionChanged |= this.c0.setLayoutDirection(i);
        }
        if (k0()) {
            zOnLayoutDirectionChanged |= this.V.setLayoutDirection(i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (j0()) {
            zOnLevelChange |= this.Q.setLevel(i);
        }
        if (i0()) {
            zOnLevelChange |= this.c0.setLevel(i);
        }
        if (k0()) {
            zOnLevelChange |= this.V.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // defpackage.j52, android.graphics.drawable.Drawable, defpackage.ay3
    public final boolean onStateChange(int[] iArr) {
        if (this.O0) {
            super.onStateChange(iArr);
        }
        return M(iArr, this.I0);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // defpackage.j52, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.D0 != i) {
            this.D0 = i;
            invalidateSelf();
        }
    }

    @Override // defpackage.j52, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.E0 != colorFilter) {
            this.E0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // defpackage.j52, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.G0 != colorStateList) {
            this.G0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // defpackage.j52, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.H0 != mode) {
            this.H0 = mode;
            ColorStateList colorStateList = this.G0;
            this.F0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (j0()) {
            visible |= this.Q.setVisible(z, z2);
        }
        if (i0()) {
            visible |= this.c0.setVisible(z, z2);
        }
        if (k0()) {
            visible |= this.V.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }
}
