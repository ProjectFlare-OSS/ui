package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperCustom;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bc1 extends Drawable {
    public final RectF a = new RectF();
    public final Paint b;
    public float c;
    public float d;
    public int[] e;
    public SweepGradient f;
    public vm2 g;

    public bc1() {
        Paint paint = new Paint();
        this.b = paint;
        this.d = 4.0f;
        this.e = new int[0];
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.d);
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setShader(this.f);
    }

    public final void a(ArrayList arrayList) {
        arrayList.getClass();
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (arrayList2.size() >= 1) {
            arrayList2.add(arrayList2.get(0));
        } else if (arrayList2.size() == 0) {
            arrayList2.add(0);
            arrayList2.add(0);
        }
        this.e = l50.d0(arrayList2);
        e();
    }

    public final void b(float f) {
        this.c = f;
        invalidateSelf();
    }

    public final void c(float f) {
        Matrix matrix = new Matrix();
        RectF rectF = this.a;
        matrix.setRotate(f, rectF.centerX(), rectF.centerY());
        SweepGradient sweepGradient = this.f;
        sweepGradient.getClass();
        sweepGradient.setLocalMatrix(matrix);
        invalidateSelf();
    }

    public final void d(float f) {
        this.d = f;
        this.b.setStrokeWidth(f);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        float f = this.c;
        canvas.drawRoundRect(this.a, f, f, this.b);
    }

    public final void e() {
        if (this.e.length < 2) {
            return;
        }
        RectF rectF = this.a;
        SweepGradient sweepGradient = new SweepGradient(rectF.width() / 2.0f, rectF.height() / 2.0f, this.e, (float[]) null);
        this.f = sweepGradient;
        this.b.setShader(sweepGradient);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        vm2 vm2Var = this.g;
        if (vm2Var != null) {
            ((WrapperCustom) vm2Var.b).getSlider().invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        this.a.set(rect);
        e();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
