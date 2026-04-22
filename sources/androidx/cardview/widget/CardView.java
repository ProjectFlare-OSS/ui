package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import defpackage.b03;
import defpackage.f93;
import defpackage.jg0;
import defpackage.ly2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {
    public static final int[] f = {R.attr.colorBackground};
    public boolean a;
    public boolean b;
    public final Rect c;
    public final Rect d;
    public final ly2 e;

    public CardView(Context context, AttributeSet attributeSet, int i) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i);
        Rect rect = new Rect();
        this.c = rect;
        this.d = new Rect();
        ly2 ly2Var = new ly2(25, this);
        this.e = ly2Var;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b03.a, i, com.tombayley.volumepanel.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(com.tombayley.volumepanel.R.color.cardview_light_background) : getResources().getColor(com.tombayley.volumepanel.R.color.cardview_dark_background));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.a = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.b = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        f93 f93Var = new f93(colorStateListValueOf, dimension);
        ly2Var.b = f93Var;
        setBackgroundDrawable(f93Var);
        setClipToOutline(true);
        setElevation(dimension2);
        jg0.z(ly2Var, dimension3);
    }

    public void c(int i, int i2, int i3, int i4) {
        this.c.set(i, i2, i3, i4);
        jg0.E(this.e);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((f93) this.e.b).h;
    }

    public float getCardElevation() {
        return ((CardView) this.e.c).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.c.left;
    }

    public int getContentPaddingRight() {
        return this.c.right;
    }

    public int getContentPaddingTop() {
        return this.c.top;
    }

    public float getMaxCardElevation() {
        return ((f93) this.e.b).e;
    }

    public boolean getPreventCornerOverlap() {
        return this.b;
    }

    public float getRadius() {
        return ((f93) this.e.b).a;
    }

    public boolean getUseCompatPadding() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        f93 f93Var = (f93) this.e.b;
        if (colorStateListValueOf == null) {
            f93Var.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        f93Var.h = colorStateListValueOf;
        f93Var.b.setColor(colorStateListValueOf.getColorForState(f93Var.getState(), f93Var.h.getDefaultColor()));
        f93Var.invalidateSelf();
    }

    public void setCardElevation(float f2) {
        ((CardView) this.e.c).setElevation(f2);
    }

    public void setMaxCardElevation(float f2) {
        jg0.z(this.e, f2);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.b) {
            this.b = z;
            ly2 ly2Var = this.e;
            jg0.z(ly2Var, ((f93) ly2Var.b).e);
        }
    }

    public void setRadius(float f2) {
        f93 f93Var = (f93) this.e.b;
        if (f2 == f93Var.a) {
            return;
        }
        f93Var.a = f2;
        f93Var.b(null);
        f93Var.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.a != z) {
            this.a = z;
            ly2 ly2Var = this.e;
            jg0.z(ly2Var, ((f93) ly2Var.b).e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f93 f93Var = (f93) this.e.b;
        if (colorStateList == null) {
            f93Var.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        f93Var.h = colorStateList;
        f93Var.b.setColor(colorStateList.getColorForState(f93Var.getState(), f93Var.h.getDefaultColor()));
        f93Var.invalidateSelf();
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.tombayley.volumepanel.R.attr.cardViewStyle);
    }

    public CardView(Context context) {
        this(context, null);
    }
}
