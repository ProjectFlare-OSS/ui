package soup.neumorphism;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.tombayley.volumepanel.R;
import defpackage.as4;
import defpackage.ff2;
import defpackage.gf2;
import defpackage.hf2;
import defpackage.o03;
import defpackage.pc0;
import defpackage.pl0;
import defpackage.um1;
import defpackage.wx4;
import defpackage.y75;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class NeumorphCardView extends FrameLayout {
    public final boolean a;
    public final hf2 b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NeumorphCardView(Context context, AttributeSet attributeSet, int i, int i2) {
        boolean z;
        boolean z2;
        super(context, attributeSet, i, i2);
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o03.a, i, i2);
        typedArrayObtainStyledAttributes.getClass();
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(12);
        float dimension = typedArrayObtainStyledAttributes.getDimension(13, 0.0f);
        int i3 = typedArrayObtainStyledAttributes.getInt(6, 0);
        int i4 = typedArrayObtainStyledAttributes.getInt(11, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, -1);
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, -1);
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(9, 0.0f);
        int iS = as4.s(context, typedArrayObtainStyledAttributes, 8, R.color.design_default_color_shadow_light);
        int iS2 = as4.s(context, typedArrayObtainStyledAttributes, 7, R.color.design_default_color_shadow_dark);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, o03.b, i, i2);
        typedArrayObtainStyledAttributes2.getClass();
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
        typedArrayObtainStyledAttributes2.recycle();
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(resourceId, o03.c);
        typedArrayObtainStyledAttributes3.getClass();
        try {
            int i5 = typedArrayObtainStyledAttributes3.getInt(0, 0);
            float fC = wx4.C(typedArrayObtainStyledAttributes3, 1, 0.0f);
            float fC2 = wx4.C(typedArrayObtainStyledAttributes3, 4, fC);
            float fC3 = wx4.C(typedArrayObtainStyledAttributes3, 5, fC);
            float fC4 = wx4.C(typedArrayObtainStyledAttributes3, 2, fC);
            float fC5 = wx4.C(typedArrayObtainStyledAttributes3, 3, fC);
            pc0 pc0Var = new pc0();
            pc0Var.a = i5;
            pc0Var.b = fC2;
            pc0Var.c = fC3;
            pc0Var.e = fC4;
            pc0Var.d = fC5;
            typedArrayObtainStyledAttributes3.recycle();
            hf2 hf2Var = new hf2(new gf2(new ff2(pc0Var), new y75(context, 2, (byte) 0)));
            boolean zIsInEditMode = isInEditMode();
            gf2 gf2Var = hf2Var.a;
            gf2Var.c = zIsInEditMode;
            if (gf2Var.i != i3) {
                gf2Var.i = i3;
                hf2Var.invalidateSelf();
            }
            gf2 gf2Var2 = hf2Var.a;
            if (gf2Var2.j != i4) {
                gf2Var2.j = i4;
                hf2Var.g = hf2.d(i4, gf2Var2);
                hf2Var.invalidateSelf();
            }
            gf2 gf2Var3 = hf2Var.a;
            if (gf2Var3.k != dimension2) {
                gf2Var3.k = dimension2;
                hf2Var.invalidateSelf();
            }
            gf2 gf2Var4 = hf2Var.a;
            if (gf2Var4.l != iS) {
                gf2Var4.l = iS;
                hf2Var.invalidateSelf();
            }
            gf2 gf2Var5 = hf2Var.a;
            if (gf2Var5.m != iS2) {
                gf2Var5.m = iS2;
                hf2Var.invalidateSelf();
            }
            hf2Var.b(colorStateList);
            hf2Var.a.g = dimension;
            hf2Var.invalidateSelf();
            if (!um1.d(hf2Var.a.f, colorStateList2)) {
                hf2Var.a.f = colorStateList2;
                int[] state = hf2Var.getState();
                state.getClass();
                hf2Var.onStateChange(state);
            }
            hf2Var.c(getTranslationZ());
            this.b = hf2Var;
            int i6 = dimensionPixelSize2 >= 0 ? dimensionPixelSize2 : dimensionPixelSize;
            int i7 = dimensionPixelSize4 >= 0 ? dimensionPixelSize4 : dimensionPixelSize;
            int i8 = dimensionPixelSize3 >= 0 ? dimensionPixelSize3 : dimensionPixelSize;
            int i9 = dimensionPixelSize5 >= 0 ? dimensionPixelSize5 : dimensionPixelSize;
            if (this.c != i6) {
                this.c = i6;
                z = true;
            } else {
                z = false;
            }
            if (this.e != i7) {
                this.e = i7;
                z2 = true;
            } else {
                z2 = z;
            }
            if (this.d != i8) {
                this.d = i8;
                z2 = true;
            }
            if (this.f != i9) {
                this.f = i9;
                z2 = true;
            }
            if (z2) {
                hf2Var.a.d.set(i6, i7, i8, i9);
                hf2Var.invalidateSelf();
                requestLayout();
                invalidateOutline();
            }
            setBackgroundInternal(hf2Var);
            this.a = true;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes3.recycle();
            throw th;
        }
    }

    private final void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.getClass();
        view.getClass();
        int iSave = canvas.save();
        canvas.clipPath(this.b.f);
        try {
            return super.drawChild(canvas, view, j);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public final ColorStateList getBackgroundColor() {
        return this.b.a.e;
    }

    public final int getLightSource() {
        return this.b.a.i;
    }

    public final float getShadowElevation() {
        return this.b.a.k;
    }

    public final ff2 getShapeAppearanceModel() {
        return this.b.a.a;
    }

    public final int getShapeType() {
        return this.b.a.j;
    }

    public final ColorStateList getStrokeColor() {
        return this.b.a.f;
    }

    public final float getStrokeWidth() {
        return this.b.a.g;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.b.b(ColorStateList.valueOf(i));
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("NeumorphCardView", "Setting a custom background is not supported.");
    }

    public final void setLightSource(int i) {
        hf2 hf2Var = this.b;
        gf2 gf2Var = hf2Var.a;
        if (gf2Var.i != i) {
            gf2Var.i = i;
            hf2Var.invalidateSelf();
        }
    }

    public final void setShadowColorDark(int i) {
        hf2 hf2Var = this.b;
        gf2 gf2Var = hf2Var.a;
        if (gf2Var.m != i) {
            gf2Var.m = i;
            hf2Var.invalidateSelf();
        }
    }

    public final void setShadowColorLight(int i) {
        hf2 hf2Var = this.b;
        gf2 gf2Var = hf2Var.a;
        if (gf2Var.l != i) {
            gf2Var.l = i;
            hf2Var.invalidateSelf();
        }
    }

    public final void setShadowElevation(float f) {
        hf2 hf2Var = this.b;
        gf2 gf2Var = hf2Var.a;
        if (gf2Var.k == f) {
            return;
        }
        gf2Var.k = f;
        hf2Var.invalidateSelf();
    }

    public final void setShapeAppearanceModel(ff2 ff2Var) {
        ff2Var.getClass();
        hf2 hf2Var = this.b;
        hf2Var.getClass();
        gf2 gf2Var = hf2Var.a;
        gf2Var.getClass();
        gf2Var.a = ff2Var;
        hf2Var.invalidateSelf();
    }

    public final void setShapeType(int i) {
        hf2 hf2Var = this.b;
        gf2 gf2Var = hf2Var.a;
        if (gf2Var.j != i) {
            gf2Var.j = i;
            hf2Var.g = hf2.d(i, gf2Var);
            hf2Var.invalidateSelf();
        }
    }

    public final void setStrokeColor(ColorStateList colorStateList) {
        hf2 hf2Var = this.b;
        if (um1.d(hf2Var.a.f, colorStateList)) {
            return;
        }
        hf2Var.a.f = colorStateList;
        int[] state = hf2Var.getState();
        state.getClass();
        hf2Var.onStateChange(state);
    }

    public final void setStrokeWidth(float f) {
        hf2 hf2Var = this.b;
        hf2Var.a.g = f;
        hf2Var.invalidateSelf();
    }

    @Override // android.view.View
    public void setTranslationZ(float f) {
        super.setTranslationZ(f);
        if (this.a) {
            this.b.c(f);
        }
    }

    public final void setBackgroundColor(ColorStateList colorStateList) {
        this.b.b(colorStateList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NeumorphCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NeumorphCardView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        context.getClass();
    }

    public /* synthetic */ NeumorphCardView(Context context, AttributeSet attributeSet, int i, int i2, int i3, pl0 pl0Var) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.neumorphCardViewStyle : i, (i3 & 8) != 0 ? R.style.Widget_Neumorph_CardView : i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NeumorphCardView(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }
}
