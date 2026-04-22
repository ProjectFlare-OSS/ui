package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import com.tombayley.volumepanel.service.ui.views.MIUISlideTrack;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kn3 extends mm3 {
    public final Paint A;
    public final RectF B;
    public final Rect C;
    public final Path D;
    public boolean E;
    public long F;
    public long G;
    public float H;
    public CountDownTimer I;
    public String J;
    public long[] K;
    public lm3 L;
    public in3 M;
    public final Paint z;

    public kn3(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setAntiAlias(true);
        paint.setColor(-16777216);
        this.z = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setAntiAlias(true);
        paint2.setColor(-16777216);
        paint2.setTextSize(TypedValue.applyDimension(2, 14.0f, getResources().getDisplayMetrics()));
        paint2.setTextAlign(Paint.Align.CENTER);
        this.A = paint2;
        this.B = new RectF();
        this.C = new Rect();
        this.D = new Path();
        this.J = "";
        this.K = new long[0];
        setDragToPointListener(new s42(20, (MIUISlideTrack) this));
    }

    public final void d() {
        this.E = false;
        CountDownTimer countDownTimer = this.I;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        invalidate();
    }

    public abstract void e();

    public final Path getClipPath() {
        return this.D;
    }

    public final long getCountDownFrom() {
        return this.F;
    }

    public final long getCountDownMillisLeft() {
        return this.G;
    }

    public final float getCountDownProgressPct() {
        return this.H;
    }

    public final String getCountDownText() {
        return this.J;
    }

    public final CountDownTimer getCountDownTimer() {
        return this.I;
    }

    public final in3 getCountDownTimerListener() {
        return this.M;
    }

    public final long[] getCountDownValues() {
        return this.K;
    }

    public final lm3 getExternalDragListener() {
        return this.L;
    }

    public final Paint getPaintCountdownProgress() {
        return this.z;
    }

    public final Paint getPaintCountdownText() {
        return this.A;
    }

    public final RectF getRectCountDownProgress() {
        return this.B;
    }

    public final Rect getRectCountDownText() {
        return this.C;
    }

    @Override // defpackage.mm3, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        if (!this.E) {
            super.onDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.D);
        float f = this.k;
        canvas.drawRoundRect(this.h, f, f, this.a);
        ((MIUISlideTrack) this).N.draw(canvas);
        float h = (getH() / 2.0f) - ((getPaintMainText().ascent() + getPaintMainText().descent()) / 2.0f);
        float f2 = this.H;
        Paint paint = this.A;
        Rect rect = this.C;
        RectF rectF = this.B;
        if (f2 > 0.5f) {
            canvas.drawText(this.J, (((rectF.right - rectF.left) / 2.0f) + getRectBackground().left) - (rect.left / 2), h, paint);
        } else {
            float f3 = getRectBackground().right;
            float f4 = rectF.right;
            canvas.drawText(this.J, (((f3 - f4) / 2.0f) + f4) - (rect.left / 2), h, paint);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // defpackage.mm3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (this.E) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // defpackage.mm3
    public void setCornerRadius(float f) {
        super.setCornerRadius(f);
        Path path = this.D;
        path.reset();
        path.addRoundRect(getRectBackground(), getCornerRadius(), getCornerRadius(), Path.Direction.CW);
    }

    public final void setCountDownFrom(long j) {
        this.F = j;
    }

    public void setCountDownListener(in3 in3Var) {
        in3Var.getClass();
        this.M = in3Var;
    }

    public final void setCountDownMillisLeft(long j) {
        this.G = j;
    }

    public final void setCountDownProgressPct(float f) {
        this.H = f;
    }

    public final void setCountDownText(String str) {
        str.getClass();
        this.J = str;
    }

    public final void setCountDownTimer(CountDownTimer countDownTimer) {
        this.I = countDownTimer;
    }

    public final void setCountDownTimerListener(in3 in3Var) {
        this.M = in3Var;
    }

    public void setCountDownValues(long[] jArr) {
        jArr.getClass();
        this.K = jArr;
        setNumPoints(jArr.length);
        invalidate();
    }

    public final void setCountingDown(boolean z) {
        this.E = z;
    }

    @Override // defpackage.mm3
    public void setDragListener(lm3 lm3Var) {
        lm3Var.getClass();
        this.L = lm3Var;
    }

    public final void setExternalDragListener(lm3 lm3Var) {
        this.L = lm3Var;
    }

    @Override // defpackage.mm3
    public void setThumbSelectedColor(int i) {
        super.setThumbSelectedColor(i);
        this.z.setColor(i);
    }
}
