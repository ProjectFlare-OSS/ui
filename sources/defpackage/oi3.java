package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oi3 implements ni3 {
    public static final v43 m = new v43(0.5f);
    public rj2 a = new j93();
    public rj2 b = new j93();
    public rj2 c = new j93();
    public rj2 d = new j93();
    public ve0 e = new x(0.0f);
    public ve0 f = new x(0.0f);
    public ve0 g = new x(0.0f);
    public ve0 h = new x(0.0f);
    public ju0 i;
    public ju0 j;
    public ju0 k;
    public ju0 l;

    public oi3() {
        int i = 0;
        this.i = new ju0(i);
        this.j = new ju0(i);
        this.k = new ju0(i);
        this.l = new ju0(i);
    }

    public static j5 f(Context context, int i, int i2, ve0 ve0Var) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper.getTheme().applyStyle(i2, true);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(zz2.B);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(3, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(4, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(2, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(1, i3);
            ve0 ve0VarH = h(typedArrayObtainStyledAttributes, 5, ve0Var);
            ve0 ve0VarH2 = h(typedArrayObtainStyledAttributes, 8, ve0VarH);
            ve0 ve0VarH3 = h(typedArrayObtainStyledAttributes, 9, ve0VarH);
            ve0 ve0VarH4 = h(typedArrayObtainStyledAttributes, 7, ve0VarH);
            ve0 ve0VarH5 = h(typedArrayObtainStyledAttributes, 6, ve0VarH);
            j5 j5Var = new j5();
            j5Var.a = vk5.i(i4);
            j5Var.e = ve0VarH2;
            j5Var.b = vk5.i(i5);
            j5Var.f = ve0VarH3;
            j5Var.c = vk5.i(i6);
            j5Var.g = ve0VarH4;
            j5Var.d = vk5.i(i7);
            j5Var.h = ve0VarH5;
            return j5Var;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static j5 g(Context context, AttributeSet attributeSet, int i, int i2) {
        x xVar = new x(0.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, zz2.w, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return f(context, resourceId, resourceId2, xVar);
    }

    public static ve0 h(TypedArray typedArray, int i, ve0 ve0Var) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new x(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new v43(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return ve0Var;
    }

    @Override // defpackage.ni3
    public final oi3 a(float f) {
        j5 j5VarJ = j();
        j5VarJ.e = new x(f);
        j5VarJ.f = new x(f);
        j5VarJ.g = new x(f);
        j5VarJ.h = new x(f);
        return j5VarJ.a();
    }

    @Override // defpackage.ni3
    public final oi3 b(int[] iArr) {
        return this;
    }

    @Override // defpackage.ni3
    public final oi3[] c() {
        return new oi3[]{this};
    }

    @Override // defpackage.ni3
    public final oi3 d() {
        return this;
    }

    @Override // defpackage.ni3
    public final boolean e() {
        return false;
    }

    public final boolean i(RectF rectF) {
        boolean z = this.l.getClass().equals(ju0.class) && this.j.getClass().equals(ju0.class) && this.i.getClass().equals(ju0.class) && this.k.getClass().equals(ju0.class);
        float fA = this.e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && (this.b instanceof j93) && (this.a instanceof j93) && (this.c instanceof j93) && (this.d instanceof j93);
    }

    public final j5 j() {
        j5 j5Var = new j5();
        j5Var.a = this.a;
        j5Var.b = this.b;
        j5Var.c = this.c;
        j5Var.d = this.d;
        j5Var.e = this.e;
        j5Var.f = this.f;
        j5Var.g = this.g;
        j5Var.h = this.h;
        j5Var.i = this.i;
        j5Var.j = this.j;
        j5Var.k = this.k;
        j5Var.l = this.l;
        return j5Var;
    }

    public final String toString() {
        return "[" + this.e + ", " + this.f + ", " + this.g + ", " + this.h + "]";
    }
}
