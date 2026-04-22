package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l73 extends oa1 {
    public final au a;
    public final i30 b;
    public final up3 c;
    public float d;

    public l73(Context context) {
        au auVar = new au();
        this.a = auVar;
        i30 i30Var = new i30(context);
        this.b = i30Var;
        oe oeVar = new oe(new kf(Choreographer.getInstance()));
        pv0 pv0Var = new pv0(this, 1);
        up3 up3VarE = oeVar.e();
        up3VarE.a = wp3.a(40.0d, 7.0d);
        up3VarE.b(0.0d);
        up3VarE.j.add(pv0Var);
        this.c = up3VarE;
        auVar.setCallback(this);
        i30Var.setCallback(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        au auVar = this.a;
        h64 h64Var = auVar.a;
        Drawable drawable = auVar;
        if (h64Var == null) {
            drawable = this.b;
        }
        float intrinsicWidth = (this.d - drawable.getIntrinsicWidth()) / 2.0f;
        float intrinsicHeight = (this.d - drawable.getIntrinsicHeight()) / 2.0f;
        float f = (float) this.c.d.a;
        canvas.save();
        canvas.translate(intrinsicWidth, intrinsicHeight);
        canvas.scale(f, f, getBounds().exactCenterX(), getBounds().exactCenterY());
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return (int) this.d;
    }

    @Override // defpackage.oa1, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
        this.a.getClass();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        this.b.setBounds(i, i2, i3, i4);
        this.a.setBounds(i, i2, i3, i4);
    }

    @Override // defpackage.oa1, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
        this.a.getClass();
    }
}
