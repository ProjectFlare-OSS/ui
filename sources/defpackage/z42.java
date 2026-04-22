package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.View;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z42 {
    public static final ColorDrawable A;
    public static final double z = Math.cos(Math.toRadians(45.0d));
    public final x42 a;
    public final j52 c;
    public final j52 d;
    public float e;
    public int f;
    public int g;
    public int h;
    public int i;
    public Drawable j;
    public Drawable k;
    public ColorStateList l;
    public ColorStateList m;
    public ni3 n;
    public ColorStateList o;
    public RippleDrawable p;
    public LayerDrawable q;
    public j52 r;
    public boolean t;
    public ValueAnimator u;
    public final TimeInterpolator v;
    public final int w;
    public final int x;
    public final Rect b = new Rect();
    public boolean s = false;
    public float y = 0.0f;

    static {
        A = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public z42(x42 x42Var) {
        this.e = -1.0f;
        this.a = x42Var;
        TypedArray typedArrayObtainStyledAttributes = x42Var.getContext().obtainStyledAttributes(null, b03.a, R.attr.materialCardViewStyle, R.style.CardView);
        j52 j52Var = new j52(x42Var.getContext(), null, R.attr.materialCardViewStyle, R.style.Widget_MaterialComponents_CardView);
        this.c = j52Var;
        j52Var.o(x42Var.getContext());
        j52Var.u();
        j5 j5VarJ = j52Var.j().j();
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
            this.e = dimension;
            j5VarJ.e = new x(dimension);
            j5VarJ.f = new x(dimension);
            j5VarJ.g = new x(dimension);
            j5VarJ.h = new x(dimension);
        }
        this.d = new j52();
        h(j5VarJ.a());
        this.v = nl1.K(x42Var.getContext(), R.attr.motionEasingLinearInterpolator, yg.a);
        this.w = nl1.J(x42Var.getContext(), R.attr.motionDurationShort2, 300);
        this.x = nl1.J(x42Var.getContext(), R.attr.motionDurationShort1, 300);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float b(rj2 rj2Var, float f) {
        if (rj2Var instanceof j93) {
            return (float) ((1.0d - z) * ((double) f));
        }
        if (rj2Var instanceof nj0) {
            return f / 2.0f;
        }
        return 0.0f;
    }

    public final float a() {
        float fMax = 0.0f;
        for (oi3 oi3Var : this.n.c()) {
            if (oi3Var != null) {
                rj2 rj2Var = oi3Var.a;
                j52 j52Var = this.c;
                float fB = b(rj2Var, j52Var.l());
                rj2 rj2Var2 = oi3Var.b;
                float[] fArr = j52Var.C;
                float fMax2 = Math.max(fB, b(rj2Var2, fArr != null ? fArr[0] : j52Var.b.a.d().f.a(j52Var.h())));
                rj2 rj2Var3 = oi3Var.c;
                float[] fArr2 = j52Var.C;
                float fB2 = b(rj2Var3, fArr2 != null ? fArr2[1] : j52Var.b.a.d().g.a(j52Var.h()));
                rj2 rj2Var4 = oi3Var.d;
                float[] fArr3 = j52Var.C;
                fMax = Math.max(fMax, Math.max(fMax2, Math.max(fB2, b(rj2Var4, fArr3 != null ? fArr3[2] : j52Var.b.a.d().h.a(j52Var.h())))));
            }
        }
        return fMax;
    }

    public final LayerDrawable c() {
        if (this.p == null) {
            this.r = new j52(this.n);
            this.p = new RippleDrawable(this.l, null, this.r);
        }
        if (this.q == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.p, this.d, this.k});
            this.q = layerDrawable;
            layerDrawable.setId(2, R.id.mtrl_card_checked_layer_id);
        }
        return this.q;
    }

    public final y42 d(Drawable drawable) {
        int iCeil;
        int i;
        if (this.a.getUseCompatPadding()) {
            int iCeil2 = (int) Math.ceil((r0.getMaxCardElevation() * 1.5f) + (i() ? a() : 0.0f));
            iCeil = (int) Math.ceil(r0.getMaxCardElevation() + (i() ? a() : 0.0f));
            i = iCeil2;
        } else {
            iCeil = 0;
            i = 0;
        }
        return new y42(drawable, iCeil, i, iCeil, i);
    }

    public final void e(int i, int i2) {
        int iCeil;
        int iCeil2;
        int i3;
        int i4;
        if (this.q != null) {
            x42 x42Var = this.a;
            if (x42Var.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(((x42Var.getMaxCardElevation() * 1.5f) + (i() ? a() : 0.0f)) * 2.0f);
                iCeil2 = (int) Math.ceil((x42Var.getMaxCardElevation() + (i() ? a() : 0.0f)) * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i5 = this.h;
            boolean z2 = (i5 & 8388613) == 8388613;
            int i6 = this.f;
            int i7 = z2 ? ((i - i6) - this.g) - iCeil2 : i6;
            int i8 = (i5 & 80) == 80 ? i6 : ((i2 - i6) - this.g) - iCeil;
            int i9 = (i5 & 8388613) == 8388613 ? i6 : ((i - i6) - this.g) - iCeil2;
            if ((i5 & 80) == 80) {
                i6 = ((i2 - i6) - this.g) - iCeil;
            }
            int i10 = i6;
            if (x42Var.getLayoutDirection() == 1) {
                i4 = i9;
                i3 = i7;
            } else {
                i3 = i9;
                i4 = i7;
            }
            this.q.setLayerInset(2, i4, i10, i3, i8);
        }
    }

    public final void f(boolean z2, boolean z3) {
        Drawable drawable = this.k;
        if (drawable != null) {
            if (!z3) {
                drawable.setAlpha(z2 ? 255 : 0);
                this.y = z2 ? 1.0f : 0.0f;
                return;
            }
            float f = z2 ? 1.0f : 0.0f;
            float f2 = this.y;
            if (z2) {
                f2 = 1.0f - f2;
            }
            ValueAnimator valueAnimator = this.u;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.u = null;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.y, f);
            this.u = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new tb(7, this));
            this.u.setInterpolator(this.v);
            this.u.setDuration((long) ((z2 ? this.w : this.x) * f2));
            this.u.start();
        }
    }

    public final void g(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.k = drawableMutate;
            drawableMutate.setTintList(this.m);
            f(this.a.i, false);
        } else {
            this.k = A;
        }
        LayerDrawable layerDrawable = this.q;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R.id.mtrl_card_checked_layer_id, this.k);
        }
    }

    public final void h(ni3 ni3Var) {
        this.n = ni3Var;
        j52 j52Var = this.c;
        j52Var.w(ni3Var);
        this.d.w(ni3Var);
        j52 j52Var2 = this.r;
        if (j52Var2 != null) {
            j52Var2.w(ni3Var);
        }
        j52Var.x = !j52Var.p();
    }

    public final boolean i() {
        x42 x42Var = this.a;
        return x42Var.getPreventCornerOverlap() && this.c.p() && x42Var.getUseCompatPadding();
    }

    public final boolean j() {
        View view = this.a;
        if (view.isClickable()) {
            return true;
        }
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    public final void k() {
        Drawable drawable = this.j;
        Drawable drawableC = j() ? c() : this.d;
        this.j = drawableC;
        if (drawable != drawableC) {
            x42 x42Var = this.a;
            if (x42Var.getForeground() instanceof InsetDrawable) {
                ((InsetDrawable) x42Var.getForeground()).setDrawable(drawableC);
            } else {
                x42Var.setForeground(d(drawableC));
            }
        }
    }

    public final void l() {
        x42 x42Var = this.a;
        float cardViewRadius = 0.0f;
        float fA = ((!x42Var.getPreventCornerOverlap() || this.c.p()) && !i()) ? 0.0f : a();
        if (x42Var.getPreventCornerOverlap() && x42Var.getUseCompatPadding()) {
            cardViewRadius = (float) ((1.0d - z) * ((double) x42Var.getCardViewRadius()));
        }
        int i = (int) (fA - cardViewRadius);
        Rect rect = this.b;
        x42Var.e(rect.left + i, rect.top + i, rect.right + i, rect.bottom + i);
    }

    public final void m() {
        boolean z2 = this.s;
        x42 x42Var = this.a;
        if (!z2) {
            x42Var.setBackgroundInternal(d(this.c));
        }
        x42Var.setForeground(d(this.j));
    }
}
