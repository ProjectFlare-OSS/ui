package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tombayley.volumepanel.R;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gq extends Drawable implements ay3 {
    public final WeakReference a;
    public final j52 b;
    public final by3 c;
    public final Rect d;
    public final iq e;
    public float f;
    public float g;
    public final int h;
    public float i;
    public float j;
    public float k;
    public WeakReference l;
    public WeakReference m;

    public gq(Context context) {
        sx3 sx3Var;
        WeakReference weakReference = new WeakReference(context);
        this.a = weakReference;
        jw.j(context, jw.j, "Theme.MaterialComponents");
        this.d = new Rect();
        by3 by3Var = new by3(this);
        this.c = by3Var;
        Paint.Align align = Paint.Align.CENTER;
        TextPaint textPaint = by3Var.a;
        textPaint.setTextAlign(align);
        iq iqVar = new iq(context);
        this.e = iqVar;
        boolean zF = f();
        hq hqVar = iqVar.b;
        j52 j52Var = new j52(oi3.f(context, zF ? hqVar.g.intValue() : hqVar.e.intValue(), f() ? hqVar.h.intValue() : hqVar.f.intValue(), new x(0.0f)).a());
        this.b = j52Var;
        h();
        Context context2 = (Context) weakReference.get();
        if (context2 != null && by3Var.g != (sx3Var = new sx3(context2, hqVar.d.intValue()))) {
            by3Var.c(sx3Var, context2);
            textPaint.setColor(hqVar.c.intValue());
            invalidateSelf();
            j();
            invalidateSelf();
        }
        int i = hqVar.l;
        if (i != -2) {
            this.h = ((int) Math.pow(10.0d, ((double) i) - 1.0d)) - 1;
        } else {
            this.h = hqVar.m;
        }
        by3Var.e = true;
        j();
        invalidateSelf();
        by3Var.e = true;
        h();
        j();
        invalidateSelf();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(hqVar.b.intValue());
        if (j52Var.b.c != colorStateListValueOf) {
            j52Var.s(colorStateListValueOf);
            invalidateSelf();
        }
        textPaint.setColor(hqVar.c.intValue());
        invalidateSelf();
        WeakReference weakReference2 = this.l;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.l.get();
            WeakReference weakReference3 = this.m;
            i(view, weakReference3 != null ? (FrameLayout) weakReference3.get() : null);
        }
        j();
        setVisible(hqVar.t.booleanValue(), false);
    }

    @Override // defpackage.ay3
    public final void a() {
        invalidateSelf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(View view, View view2) {
        float y;
        float x;
        ViewParent parent;
        boolean z;
        FrameLayout frameLayoutD = d();
        if (frameLayoutD == null) {
            float y2 = view.getY();
            x = view.getX();
            parent = view.getParent();
            y = y2;
        } else {
            y = 0.0f;
            x = 0.0f;
            parent = frameLayoutD;
        }
        while (true) {
            z = parent instanceof View;
            if (!z || parent == view2) {
                break;
            }
            ViewParent parent2 = parent.getParent();
            if (!(parent2 instanceof ViewGroup) || ((ViewGroup) parent2).getClipChildren()) {
                break;
            }
            View view3 = (View) parent;
            y += view3.getY();
            x += view3.getX();
            parent = parent.getParent();
        }
        if (z) {
            float f = (this.g - this.k) + y;
            float f2 = (this.f - this.j) + x;
            View view4 = (View) parent;
            float height = ((this.g + this.k) - view4.getHeight()) + y;
            float width = ((this.f + this.j) - view4.getWidth()) + x;
            if (f < 0.0f) {
                this.g = Math.abs(f) + this.g;
            }
            if (f2 < 0.0f) {
                this.f = Math.abs(f2) + this.f;
            }
            if (height > 0.0f) {
                this.g -= Math.abs(height);
            }
            if (width > 0.0f) {
                this.f -= Math.abs(width);
            }
        }
    }

    public final String c() {
        iq iqVar = this.e;
        hq hqVar = iqVar.b;
        hq hqVar2 = iqVar.b;
        String str = hqVar.j;
        WeakReference weakReference = this.a;
        if (str == null) {
            if (!g()) {
                return null;
            }
            int i = this.h;
            if (i == -2 || e() <= i) {
                return NumberFormat.getInstance(hqVar2.n).format(e());
            }
            Context context = (Context) weakReference.get();
            return context == null ? "" : String.format(hqVar2.n, context.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(i), "+");
        }
        int i2 = hqVar.l;
        if (i2 == -2 || str == null || str.length() <= i2) {
            return str;
        }
        Context context2 = (Context) weakReference.get();
        if (context2 == null) {
            return "";
        }
        return String.format(context2.getString(R.string.m3_exceed_max_badge_text_suffix), str.substring(0, i2 - 1), "…");
    }

    public final FrameLayout d() {
        WeakReference weakReference = this.m;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        String strC;
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.b.draw(canvas);
        if (!f() || (strC = c()) == null) {
            return;
        }
        Rect rect = new Rect();
        by3 by3Var = this.c;
        by3Var.a.getTextBounds(strC, 0, strC.length(), rect);
        float fExactCenterY = this.g - rect.exactCenterY();
        canvas.drawText(strC, this.f, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), by3Var.a);
    }

    public final int e() {
        int i = this.e.b.k;
        if (i != -1) {
            return i;
        }
        return 0;
    }

    public final boolean f() {
        return this.e.b.j != null || g();
    }

    public final boolean g() {
        hq hqVar = this.e.b;
        return hqVar.j == null && hqVar.k != -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.e.b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        boolean zF = f();
        iq iqVar = this.e;
        this.b.setShapeAppearanceModel(oi3.f(context, zF ? iqVar.b.g.intValue() : iqVar.b.e.intValue(), f() ? iqVar.b.h.intValue() : iqVar.b.f.intValue(), new x(0.0f)).a());
        invalidateSelf();
    }

    public final void i(View view, FrameLayout frameLayout) {
        this.l = new WeakReference(view);
        this.m = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        j();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0114 A[PHI: r14
      0x0114: PHI (r14v2 int) = (r14v1 int), (r14v8 int) binds: [B:41:0x00de, B:43:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j() {
        /*
            Method dump skipped, instruction units count: 595
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq.j():void");
    }

    @Override // android.graphics.drawable.Drawable, defpackage.ay3
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        iq iqVar = this.e;
        iqVar.a.i = i;
        iqVar.b.i = i;
        this.c.a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
