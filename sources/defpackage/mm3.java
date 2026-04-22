package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.tombayley.volumepanel.service.ui.views.MIUISlideTrack;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mm3 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public float e;
    public float f;
    public float g;
    public final RectF h;
    public final RectF i;
    public final int j;
    public float k;
    public float l;
    public ValueAnimator m;
    public float n;
    public boolean o;
    public int p;
    public Drawable q;
    public String r;
    public int s;
    public int[] t;
    public int u;
    public int v;
    public int w;
    public int x;
    public lm3 y;

    public mm3(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setAntiAlias(true);
        paint.setColor(-16777216);
        this.a = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setAntiAlias(true);
        paint2.setColor(-7829368);
        this.b = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(style);
        paint3.setAntiAlias(true);
        paint3.setColor(-1);
        paint3.setTextSize(TypedValue.applyDimension(2, 14.0f, getResources().getDisplayMetrics()));
        paint3.setTextAlign(Paint.Align.CENTER);
        this.c = paint3;
        Paint paint4 = new Paint();
        paint4.setStyle(style);
        paint4.setAntiAlias(true);
        paint4.setColor(-1);
        paint4.setAlpha(0);
        this.d = paint4;
        this.h = new RectF();
        this.i = new RectF();
        this.j = n52.A(TypedValue.applyDimension(1, 22.0f, context.getResources().getDisplayMetrics()));
        this.k = 300.0f;
        this.l = TypedValue.applyDimension(1, 3.0f, context.getResources().getDisplayMetrics());
        this.p = -1;
        this.s = 4;
        this.t = new int[0];
        this.u = -1;
        this.v = -7829368;
        this.w = -1;
        this.x = -7829368;
        setWillNotDraw(false);
    }

    public final void a(final boolean z) {
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final float f = this.n;
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: km3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                mm3 mm3Var = this;
                Paint paint = mm3Var.d;
                valueAnimator2.getClass();
                ValueAnimator valueAnimator3 = valueAnimatorOfFloat;
                int animatedFraction = (int) (valueAnimator3.getAnimatedFraction() * 255.0f);
                Paint paint2 = mm3Var.c;
                if (z) {
                    paint2.setAlpha(255 - animatedFraction);
                    paint.setAlpha(animatedFraction);
                } else {
                    paint2.setAlpha(animatedFraction);
                    paint.setAlpha(255 - animatedFraction);
                    float animatedFraction2 = valueAnimator3.getAnimatedFraction();
                    float f2 = f;
                    mm3Var.setProgress(f2 - (animatedFraction2 * f2));
                }
                mm3Var.invalidate();
            }
        });
        valueAnimatorOfFloat.start();
        this.m = valueAnimatorOfFloat;
    }

    public abstract void b();

    public abstract void c();

    public final float getCenterY() {
        return this.g;
    }

    public final float getCornerRadius() {
        return this.k;
    }

    public final lm3 getDragToPointListener() {
        return this.y;
    }

    public final float getH() {
        return this.f;
    }

    public final String getMainText() {
        return this.r;
    }

    public final int getNumPoints() {
        return this.s;
    }

    public final ValueAnimator getOnTouchAnimator() {
        return this.m;
    }

    public final Paint getPaintBackground() {
        return this.a;
    }

    public final Paint getPaintMainText() {
        return this.c;
    }

    public final Paint getPaintPoint() {
        return this.d;
    }

    public final Paint getPaintThumb() {
        return this.b;
    }

    public final float getPointSize() {
        return this.l;
    }

    public final int[] getPointXCoords() {
        return this.t;
    }

    public final int getPreviousSelectedPoint() {
        return this.p;
    }

    public final float getProgress() {
        return this.n;
    }

    public final RectF getRectBackground() {
        return this.h;
    }

    public final RectF getRectThumb() {
        return this.i;
    }

    public final Drawable getThumbDrawable() {
        return this.q;
    }

    public final int getThumbDrawableSize() {
        return this.j;
    }

    public final int getThumbIconSelectedColor() {
        return this.w;
    }

    public final int getThumbIconUnselectedColor() {
        return this.x;
    }

    public final int getThumbSelectedColor() {
        return this.u;
    }

    public final int getThumbUnselectedColor() {
        return this.v;
    }

    public final float getW() {
        return this.e;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        float f = this.k;
        Paint paint = this.a;
        RectF rectF = this.h;
        canvas.drawRoundRect(rectF, f, f, paint);
        float f2 = rectF.bottom - rectF.top;
        float f3 = (((rectF.right - rectF.left) - f2) - f2) / (this.s - 1);
        String str = this.r;
        if (str != null && !bs3.U(str)) {
            String str2 = this.r;
            str2.getClass();
            float f4 = this.e / 2.0f;
            float f5 = this.f / 2.0f;
            Paint paint2 = this.c;
            canvas.drawText(str2, f4, f5 - ((paint2.ascent() + paint2.descent()) / 2.0f), paint2);
        }
        int i = this.s;
        for (int i2 = 0; i2 < i; i2++) {
            float paddingLeft = (((i2 * f3) + ((f2 / 2.0f) + f2)) - (this.l / 2.0f)) + getPaddingLeft();
            this.t[i2] = (int) paddingLeft;
            canvas.drawCircle(paddingLeft, this.g, this.l, this.d);
        }
        MIUISlideTrack mIUISlideTrack = (MIUISlideTrack) this;
        int iSave = canvas.save();
        canvas.clipPath(mIUISlideTrack.Q);
        RectF rectThumb = mIUISlideTrack.getRectThumb();
        Rect rect = new Rect();
        rectThumb.roundOut(rect);
        hn3 hn3Var = mIUISlideTrack.O;
        hn3Var.setBounds(rect);
        hn3Var.draw(canvas);
        canvas.restoreToCount(iSave);
        Drawable drawable = this.q;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.e = i;
        this.f = i2;
        kn3 kn3Var = (kn3) this;
        float paddingLeft = kn3Var.getPaddingLeft();
        float paddingTop = kn3Var.getPaddingTop();
        float paddingRight = kn3Var.getPaddingRight();
        float paddingBottom = kn3Var.getPaddingBottom();
        RectF rectF = kn3Var.h;
        rectF.left = paddingLeft;
        rectF.top = paddingTop;
        rectF.right = kn3Var.e - paddingRight;
        float f = kn3Var.f - paddingBottom;
        rectF.bottom = f;
        RectF rectF2 = kn3Var.i;
        rectF2.left = paddingLeft;
        rectF2.top = paddingTop;
        rectF2.bottom = f;
        float f2 = rectF.bottom;
        kn3Var.g = f2 - ((f2 - rectF.top) / 2.0f);
        kn3Var.c();
        float f3 = kn3Var.getRectBackground().top;
        RectF rectF3 = kn3Var.B;
        rectF3.top = f3;
        rectF3.bottom = kn3Var.getRectBackground().bottom;
        kn3Var.e();
        Path path = kn3Var.D;
        path.reset();
        path.addRoundRect(kn3Var.getRectBackground(), kn3Var.getCornerRadius(), kn3Var.getCornerRadius(), Path.Direction.CW);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        lm3 lm3Var;
        motionEvent.getClass();
        int action = motionEvent.getAction();
        RectF rectF = this.i;
        if (action != 0) {
            if (action == 1 || action == 3) {
                b();
                a(false);
                this.o = false;
                this.p = -1;
                Drawable drawable = this.q;
                if (drawable != null) {
                    wk.q(this.x, drawable);
                }
                lm3 lm3Var2 = this.y;
                if (lm3Var2 != null) {
                    lm3Var2.n();
                }
            }
        } else {
            if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
            MIUISlideTrack mIUISlideTrack = (MIUISlideTrack) this;
            v50 v50Var = mIUISlideTrack.P;
            v50Var.getClass();
            mIUISlideTrack.O.b(v50Var);
            a(true);
            this.o = true;
            Drawable drawable2 = this.q;
            if (drawable2 != null) {
                wk.q(this.w, drawable2);
            }
            lm3 lm3Var3 = this.y;
            if (lm3Var3 != null) {
                lm3Var3.l();
            }
        }
        setProgress((motionEvent.getX() - getPaddingLeft()) / ((this.e - getPaddingLeft()) - getPaddingRight()));
        if (motionEvent.getAction() == 2 || motionEvent.getAction() == 1) {
            float f = rectF.right;
            int length = this.t.length - 1;
            while (true) {
                if (-1 >= length) {
                    break;
                }
                int i = this.t[length];
                if (i != 0) {
                    float f2 = i;
                    if (f2 >= f && length == 0) {
                        if (this.p == -1) {
                            break;
                        }
                        this.p = -1;
                        lm3 lm3Var4 = this.y;
                        if (lm3Var4 != null) {
                            lm3Var4.k(-1);
                        }
                    } else if (f2 < f) {
                        if (length != this.p) {
                            this.p = length;
                            if (motionEvent.getAction() == 2) {
                                lm3 lm3Var5 = this.y;
                                if (lm3Var5 != null) {
                                    lm3Var5.k(length);
                                }
                            } else if (motionEvent.getAction() == 1 && (lm3Var = this.y) != null) {
                                lm3Var.q(length);
                            }
                        }
                    }
                }
                length--;
            }
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.a.setColor(i);
        invalidate();
    }

    public final void setCenterY(float f) {
        this.g = f;
    }

    public void setCornerRadius(float f) {
        this.k = f;
        invalidate();
    }

    public void setDragListener(lm3 lm3Var) {
        lm3Var.getClass();
        this.y = lm3Var;
    }

    public final void setDragToPointListener(lm3 lm3Var) {
        this.y = lm3Var;
    }

    public final void setDraggingThumb(boolean z) {
        this.o = z;
    }

    public final void setH(float f) {
        this.f = f;
    }

    public void setMainText(String str) {
        this.r = str;
        invalidate();
    }

    public void setMainTextColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    public void setNumPoints(int i) {
        this.t = new int[i];
        this.s = i;
        invalidate();
    }

    public final void setOnTouchAnimator(ValueAnimator valueAnimator) {
        this.m = valueAnimator;
    }

    public void setPointColor(int i) {
        Paint paint = this.d;
        paint.setColor(i);
        paint.setAlpha(0);
    }

    public final void setPointSize(float f) {
        this.l = f;
    }

    public final void setPointXCoords(int[] iArr) {
        iArr.getClass();
        this.t = iArr;
    }

    public final void setPreviousSelectedPoint(int i) {
        this.p = i;
    }

    public void setProgress(float f) {
        this.n = ll0.n(f, 0.0f, 1.0f);
        c();
        invalidate();
    }

    public void setTextSize(float f) {
        this.c.setTextSize(f);
        invalidate();
    }

    public void setThumbDrawable(Drawable drawable) {
        this.q = drawable;
        c();
        invalidate();
    }

    public void setThumbIconSelectedColor(int i) {
        this.w = i;
    }

    public void setThumbIconUnselectedColor(int i) {
        this.x = i;
        Drawable drawable = this.q;
        if (drawable != null) {
            wk.q(i, drawable);
        }
    }

    public void setThumbSelectedColor(int i) {
        this.u = i;
        if (this.o) {
            this.b.setColor(i);
            invalidate();
        }
    }

    public void setThumbUnselectedColor(int i) {
        this.v = i;
        if (this.o) {
            return;
        }
        this.b.setColor(i);
        invalidate();
    }

    public final void setW(float f) {
        this.e = f;
    }
}
