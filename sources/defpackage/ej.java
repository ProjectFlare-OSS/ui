package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ej extends ly2 {
    public final dj h;
    public Drawable i;
    public ColorStateList j;
    public PorterDuff.Mode k;
    public boolean l;
    public boolean m;

    public ej(dj djVar) {
        super(djVar);
        this.j = null;
        this.k = null;
        this.l = false;
        this.m = false;
        this.h = djVar;
    }

    public final void D() {
        Drawable drawable = this.i;
        if (drawable != null) {
            if (this.l || this.m) {
                Drawable drawableMutate = drawable.mutate();
                this.i = drawableMutate;
                if (this.l) {
                    drawableMutate.setTintList(this.j);
                }
                if (this.m) {
                    this.i.setTintMode(this.k);
                }
                if (this.i.isStateful()) {
                    this.i.setState(this.h.getDrawableState());
                }
            }
        }
    }

    public final void E(Canvas canvas) {
        if (this.i != null) {
            int max = this.h.getMax();
            if (max > 1) {
                int intrinsicWidth = this.i.getIntrinsicWidth();
                int intrinsicHeight = this.i.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.i.setBounds(-i, -i2, i, i2);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.i.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // defpackage.ly2
    public final void l(AttributeSet attributeSet, int i) {
        super.l(attributeSet, R.attr.seekBarStyle);
        dj djVar = this.h;
        Context context = djVar.getContext();
        int[] iArr = w03.g;
        jo2 jo2VarV = jo2.v(R.attr.seekBarStyle, 0, context, attributeSet, iArr);
        TypedArray typedArray = (TypedArray) jo2VarV.b;
        s94.m(djVar, djVar.getContext(), iArr, attributeSet, (TypedArray) jo2VarV.b, R.attr.seekBarStyle);
        Drawable drawableR = jo2VarV.r(0);
        if (drawableR != null) {
            djVar.setThumb(drawableR);
        }
        Drawable drawableQ = jo2VarV.q(1);
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.i = drawableQ;
        if (drawableQ != null) {
            drawableQ.setCallback(djVar);
            drawableQ.setLayoutDirection(djVar.getLayoutDirection());
            if (drawableQ.isStateful()) {
                drawableQ.setState(djVar.getDrawableState());
            }
            D();
        }
        djVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.k = gr0.c(typedArray.getInt(3, -1), this.k);
            this.m = true;
        }
        if (typedArray.hasValue(2)) {
            this.j = jo2VarV.o(2);
            this.l = true;
        }
        jo2VarV.A();
        D();
    }
}
