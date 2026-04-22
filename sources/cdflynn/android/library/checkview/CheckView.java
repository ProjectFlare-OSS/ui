package cdflynn.android.library.checkview;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.PathInterpolator;
import cdflynn.android.library.checkview.CheckView;
import defpackage.rz2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class CheckView extends View {
    public PathInterpolator a;
    public Path b;
    public Path c;
    public float d;
    public float e;
    public float f;
    public int g;
    public RectF h;
    public RectF i;
    public Paint j;
    public PathMeasure k;
    public float[] l;
    public PointF m;
    public PointF n;
    public PointF o;
    public PointF p;
    public ValueAnimator q;
    public ValueAnimator r;
    public ValueAnimator s;
    public boolean t;
    public final ValueAnimator.AnimatorUpdateListener u;
    public final ValueAnimator.AnimatorUpdateListener v;
    public final ValueAnimator.AnimatorUpdateListener w;

    public CheckView(Context context) {
        super(context);
        this.f = 8.0f;
        this.g = -15029504;
        this.t = false;
        final int i = 0;
        this.u = new ValueAnimator.AnimatorUpdateListener(this) { // from class: i20
            public final /* synthetic */ CheckView b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i2 = i;
                CheckView checkView = this.b;
                switch (i2) {
                    case 0:
                        CheckView.c(checkView, valueAnimator);
                        break;
                    case 1:
                        CheckView.a(checkView, valueAnimator);
                        break;
                    default:
                        CheckView.b(checkView, valueAnimator);
                        break;
                }
            }
        };
        final int i2 = 1;
        this.v = new ValueAnimator.AnimatorUpdateListener(this) { // from class: i20
            public final /* synthetic */ CheckView b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i22 = i2;
                CheckView checkView = this.b;
                switch (i22) {
                    case 0:
                        CheckView.c(checkView, valueAnimator);
                        break;
                    case 1:
                        CheckView.a(checkView, valueAnimator);
                        break;
                    default:
                        CheckView.b(checkView, valueAnimator);
                        break;
                }
            }
        };
        final int i3 = 2;
        this.w = new ValueAnimator.AnimatorUpdateListener(this) { // from class: i20
            public final /* synthetic */ CheckView b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i22 = i3;
                CheckView checkView = this.b;
                switch (i22) {
                    case 0:
                        CheckView.c(checkView, valueAnimator);
                        break;
                    case 1:
                        CheckView.a(checkView, valueAnimator);
                        break;
                    default:
                        CheckView.b(checkView, valueAnimator);
                        break;
                }
            }
        };
        d(context, null);
    }

    public static /* synthetic */ void a(CheckView checkView, ValueAnimator valueAnimator) {
        checkView.setCirclePathPercentage(valueAnimator.getAnimatedFraction());
        checkView.invalidate();
    }

    public static /* synthetic */ void b(CheckView checkView, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        checkView.setScaleX(fFloatValue);
        checkView.setScaleY(fFloatValue);
        checkView.invalidate();
    }

    public static /* synthetic */ void c(CheckView checkView, ValueAnimator valueAnimator) {
        checkView.setCheckPathPercentage(valueAnimator.getAnimatedFraction());
        checkView.invalidate();
    }

    private void setCheckPathPercentage(float f) {
        this.c.reset();
        Path path = this.c;
        PointF pointF = this.m;
        path.moveTo(pointF.x, pointF.y);
        Path path2 = this.c;
        PointF pointF2 = this.n;
        path2.lineTo(pointF2.x, pointF2.y);
        Path path3 = this.c;
        PointF pointF3 = this.o;
        path3.lineTo(pointF3.x, pointF3.y);
        float f2 = this.d;
        float f3 = this.e + f2;
        float f4 = f2 / f3;
        if (f <= f4) {
            if (f >= f4) {
                if (f == f4) {
                    Path path4 = this.c;
                    PointF pointF4 = this.n;
                    path4.lineTo(pointF4.x, pointF4.y);
                    return;
                }
                return;
            }
            this.k.setPath(this.c, false);
            this.k.getPosTan((f / f4) * f2, this.l, null);
            this.c.reset();
            Path path5 = this.c;
            PointF pointF5 = this.m;
            path5.moveTo(pointF5.x, pointF5.y);
            Path path6 = this.c;
            float[] fArr = this.l;
            path6.lineTo(fArr[0], fArr[1]);
            return;
        }
        float f5 = (f - f4) * f3;
        this.c.reset();
        Path path7 = this.c;
        PointF pointF6 = this.n;
        path7.moveTo(pointF6.x, pointF6.y);
        Path path8 = this.c;
        PointF pointF7 = this.o;
        path8.lineTo(pointF7.x, pointF7.y);
        this.k.setPath(this.c, false);
        this.k.getPosTan(f5, this.l, null);
        this.c.reset();
        Path path9 = this.c;
        PointF pointF8 = this.m;
        path9.moveTo(pointF8.x, pointF8.y);
        Path path10 = this.c;
        PointF pointF9 = this.n;
        path10.lineTo(pointF9.x, pointF9.y);
        Path path11 = this.c;
        float[] fArr2 = this.l;
        path11.lineTo(fArr2[0], fArr2[1]);
    }

    private void setCirclePathPercentage(float f) {
        this.b.reset();
        Path path = this.b;
        PointF pointF = this.p;
        path.moveTo(pointF.x, pointF.y);
        this.b.addArc(this.i, 0.0f, 360.0f);
        this.k.setPath(this.b, false);
        this.k.getPosTan(this.k.getLength() * f, this.l, null);
        this.b.reset();
        Path path2 = this.b;
        PointF pointF2 = this.p;
        path2.moveTo(pointF2.x, pointF2.y);
        this.b.arcTo(this.i, 0.0f, f * 359.0f);
    }

    public final void d(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, rz2.a, 0, 0);
            try {
                this.f = typedArrayObtainStyledAttributes.getDimension(1, 8.0f);
                this.g = typedArrayObtainStyledAttributes.getColor(0, -15029504);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.c = new Path();
        this.b = new Path();
        this.h = new RectF();
        this.i = new RectF();
        this.k = new PathMeasure();
        this.l = new float[2];
        this.m = new PointF();
        this.n = new PointF();
        this.o = new PointF();
        this.p = new PointF();
        this.q = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.r = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.s = ValueAnimator.ofFloat(1.0f, 0.8f, 1.0f);
        this.a = new PathInterpolator(0.755f, 0.05f, 0.855f, 0.06f);
        int i = this.g;
        float f = this.f;
        Paint paint = new Paint();
        paint.setColor(i);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setAntiAlias(true);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.j = paint;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.t) {
            canvas.drawPath(this.c, this.j);
            canvas.drawPath(this.b, this.j);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            this.h.left = getPaddingLeft();
            this.h.top = getPaddingTop();
            this.h.right = getMeasuredWidth() - getPaddingRight();
            this.h.bottom = getMeasuredHeight() - getPaddingBottom();
            PointF pointF = this.m;
            RectF rectF = this.h;
            pointF.x = (rectF.width() / 4.0f) + rectF.left;
            PointF pointF2 = this.m;
            RectF rectF2 = this.h;
            pointF2.y = (rectF2.height() / 2.0f) + rectF2.top;
            PointF pointF3 = this.n;
            RectF rectF3 = this.h;
            pointF3.x = (rectF3.width() * 0.426f) + rectF3.left;
            PointF pointF4 = this.n;
            RectF rectF4 = this.h;
            pointF4.y = (rectF4.height() * 0.66f) + rectF4.top;
            PointF pointF5 = this.o;
            RectF rectF5 = this.h;
            pointF5.x = (rectF5.width() * 0.75f) + rectF5.left;
            PointF pointF6 = this.o;
            RectF rectF6 = this.h;
            pointF6.y = (rectF6.height() * 0.3f) + rectF6.top;
            PointF pointF7 = this.m;
            float f = pointF7.x;
            float f2 = pointF7.y;
            PointF pointF8 = this.n;
            float f3 = pointF8.x;
            float f4 = pointF8.y;
            float fAbs = Math.abs(f - f3);
            float fAbs2 = Math.abs(f2 - f4);
            this.d = (float) Math.sqrt((fAbs * fAbs) + (fAbs2 * fAbs2));
            PointF pointF9 = this.n;
            float f5 = pointF9.x;
            float f6 = pointF9.y;
            PointF pointF10 = this.o;
            float f7 = pointF10.x;
            float f8 = pointF10.y;
            float fAbs3 = Math.abs(f5 - f7);
            float fAbs4 = Math.abs(f6 - f8);
            this.e = (float) Math.sqrt((fAbs3 * fAbs3) + (fAbs4 * fAbs4));
            RectF rectF7 = this.i;
            RectF rectF8 = this.h;
            float f9 = rectF8.left;
            float f10 = this.f / 2.0f;
            rectF7.left = f9 + f10;
            rectF7.top = rectF8.top + f10;
            float f11 = rectF8.right - f10;
            rectF7.right = f11;
            float f12 = rectF8.bottom - f10;
            rectF7.bottom = f12;
            PointF pointF11 = this.p;
            pointF11.x = f11;
            pointF11.y = f12 / 2.0f;
        }
    }

    public CheckView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = 8.0f;
        this.g = -15029504;
        this.t = false;
        final int i = 0;
        this.u = new ValueAnimator.AnimatorUpdateListener(this) { // from class: i20
            public final /* synthetic */ CheckView b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i22 = i;
                CheckView checkView = this.b;
                switch (i22) {
                    case 0:
                        CheckView.c(checkView, valueAnimator);
                        break;
                    case 1:
                        CheckView.a(checkView, valueAnimator);
                        break;
                    default:
                        CheckView.b(checkView, valueAnimator);
                        break;
                }
            }
        };
        final int i2 = 1;
        this.v = new ValueAnimator.AnimatorUpdateListener(this) { // from class: i20
            public final /* synthetic */ CheckView b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i22 = i2;
                CheckView checkView = this.b;
                switch (i22) {
                    case 0:
                        CheckView.c(checkView, valueAnimator);
                        break;
                    case 1:
                        CheckView.a(checkView, valueAnimator);
                        break;
                    default:
                        CheckView.b(checkView, valueAnimator);
                        break;
                }
            }
        };
        final int i3 = 2;
        this.w = new ValueAnimator.AnimatorUpdateListener(this) { // from class: i20
            public final /* synthetic */ CheckView b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i22 = i3;
                CheckView checkView = this.b;
                switch (i22) {
                    case 0:
                        CheckView.c(checkView, valueAnimator);
                        break;
                    case 1:
                        CheckView.a(checkView, valueAnimator);
                        break;
                    default:
                        CheckView.b(checkView, valueAnimator);
                        break;
                }
            }
        };
        d(context, attributeSet);
    }

    public CheckView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f = 8.0f;
        this.g = -15029504;
        this.t = false;
        final int i2 = 0;
        this.u = new ValueAnimator.AnimatorUpdateListener(this) { // from class: i20
            public final /* synthetic */ CheckView b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i22 = i2;
                CheckView checkView = this.b;
                switch (i22) {
                    case 0:
                        CheckView.c(checkView, valueAnimator);
                        break;
                    case 1:
                        CheckView.a(checkView, valueAnimator);
                        break;
                    default:
                        CheckView.b(checkView, valueAnimator);
                        break;
                }
            }
        };
        final int i3 = 1;
        this.v = new ValueAnimator.AnimatorUpdateListener(this) { // from class: i20
            public final /* synthetic */ CheckView b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i22 = i3;
                CheckView checkView = this.b;
                switch (i22) {
                    case 0:
                        CheckView.c(checkView, valueAnimator);
                        break;
                    case 1:
                        CheckView.a(checkView, valueAnimator);
                        break;
                    default:
                        CheckView.b(checkView, valueAnimator);
                        break;
                }
            }
        };
        final int i4 = 2;
        this.w = new ValueAnimator.AnimatorUpdateListener(this) { // from class: i20
            public final /* synthetic */ CheckView b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i22 = i4;
                CheckView checkView = this.b;
                switch (i22) {
                    case 0:
                        CheckView.c(checkView, valueAnimator);
                        break;
                    case 1:
                        CheckView.a(checkView, valueAnimator);
                        break;
                    default:
                        CheckView.b(checkView, valueAnimator);
                        break;
                }
            }
        };
        d(context, attributeSet);
    }

    public CheckView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f = 8.0f;
        this.g = -15029504;
        this.t = false;
        final int i3 = 0;
        this.u = new ValueAnimator.AnimatorUpdateListener(this) { // from class: i20
            public final /* synthetic */ CheckView b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i22 = i3;
                CheckView checkView = this.b;
                switch (i22) {
                    case 0:
                        CheckView.c(checkView, valueAnimator);
                        break;
                    case 1:
                        CheckView.a(checkView, valueAnimator);
                        break;
                    default:
                        CheckView.b(checkView, valueAnimator);
                        break;
                }
            }
        };
        final int i4 = 1;
        this.v = new ValueAnimator.AnimatorUpdateListener(this) { // from class: i20
            public final /* synthetic */ CheckView b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i22 = i4;
                CheckView checkView = this.b;
                switch (i22) {
                    case 0:
                        CheckView.c(checkView, valueAnimator);
                        break;
                    case 1:
                        CheckView.a(checkView, valueAnimator);
                        break;
                    default:
                        CheckView.b(checkView, valueAnimator);
                        break;
                }
            }
        };
        final int i5 = 2;
        this.w = new ValueAnimator.AnimatorUpdateListener(this) { // from class: i20
            public final /* synthetic */ CheckView b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i22 = i5;
                CheckView checkView = this.b;
                switch (i22) {
                    case 0:
                        CheckView.c(checkView, valueAnimator);
                        break;
                    case 1:
                        CheckView.a(checkView, valueAnimator);
                        break;
                    default:
                        CheckView.b(checkView, valueAnimator);
                        break;
                }
            }
        };
        d(context, attributeSet);
    }
}
