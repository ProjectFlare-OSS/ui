package com.tombayley.volumepanel.service.ui.slidermaster;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.tombayley.volumepanel.service.ui.fire.FireView;
import com.tombayley.volumepanel.service.ui.multiwave.MultiWaveHeader;
import defpackage.bc1;
import defpackage.d55;
import defpackage.dw1;
import defpackage.f62;
import defpackage.fn3;
import defpackage.hn3;
import defpackage.ii1;
import defpackage.ki4;
import defpackage.l50;
import defpackage.ll0;
import defpackage.n52;
import defpackage.nm3;
import defpackage.om3;
import defpackage.pl0;
import defpackage.pm3;
import defpackage.qh;
import defpackage.qm3;
import defpackage.rm3;
import defpackage.rv1;
import defpackage.sm3;
import defpackage.sz3;
import defpackage.tm3;
import defpackage.um1;
import defpackage.um3;
import defpackage.v50;
import defpackage.wk;
import defpackage.wx4;
import defpackage.wz3;
import defpackage.x20;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class SliderMaster extends FrameLayout implements ii1 {
    public static final /* synthetic */ int c0 = 0;
    public boolean A;
    public v50 B;
    public tm3 C;
    public float D;
    public float E;
    public pm3 F;
    public boolean G;
    public boolean H;
    public boolean I;
    public sm3 J;
    public float K;
    public Drawable L;
    public final int M;
    public float N;
    public float O;
    public float P;
    public final HashMap Q;
    public final HashMap R;
    public boolean S;
    public rm3 T;
    public om3 U;
    public ValueAnimator V;
    public float W;
    public qm3 a;
    public float a0;
    public MultiWaveHeader b;
    public boolean b0;
    public FireView c;
    public nm3 d;
    public final Paint e;
    public final Paint f;
    public sz3 g;
    public final hn3 h;
    public bc1 i;
    public float j;
    public float k;
    public final RectF l;
    public final RectF m;
    public final RectF n;
    public final Rect o;
    public final Rect p;
    public float q;
    public float r;
    public float s;
    public final Path t;
    public final x20 u;
    public boolean v;
    public float w;
    public float x;
    public boolean y;
    public ValueAnimator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderMaster(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.getClass();
        this.a = qm3.a;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setColor(0);
        this.e = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setDither(true);
        paint2.setColor(0);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        this.f = paint2;
        hn3 hn3Var = new hn3();
        hn3Var.e = true;
        hn3Var.c = new f62(23, this);
        this.h = hn3Var;
        this.l = new RectF();
        this.m = new RectF();
        this.n = new RectF();
        this.o = new Rect();
        this.p = new Rect();
        this.t = new Path();
        x20 x20Var = new x20(this, 1);
        this.u = x20Var;
        this.w = 50.0f;
        this.x = 50.0f;
        this.C = tm3.b;
        this.F = pm3.c;
        this.J = sm3.a;
        this.M = d55.o(context, 22);
        this.Q = new HashMap();
        this.R = new HashMap();
        this.S = true;
        setOutlineProvider(x20Var);
        this.s = getElevation();
        setWillNotDraw(false);
    }

    public static void b(SliderMaster sliderMaster, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        valueAnimator2.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        sliderMaster.setProgress(((Float) animatedValue).floatValue());
        sliderMaster.invalidate();
    }

    private final float getRoundedProgressLevelRadius() {
        if (!this.H) {
            return this.D / 2.0f;
        }
        float f = this.O;
        float f2 = this.D;
        return f >= f2 / 2.0f ? f : f2 / 2.0f;
    }

    private final void setProgress(float f) {
        nm3 nm3Var;
        this.w = f;
        qm3 qm3Var = this.a;
        if (qm3Var == qm3.b) {
            MultiWaveHeader multiWaveHeader = this.b;
            multiWaveHeader.getClass();
            multiWaveHeader.setProgress(this.w / 100.0f);
        } else if (qm3Var == qm3.c) {
            FireView fireView = this.c;
            fireView.getClass();
            fireView.setFireLevel(this.w / 100.0f);
        } else if (qm3Var == qm3.d && (nm3Var = this.d) != null) {
            nm3Var.setValue(f);
        }
        l();
        rm3 rm3Var = this.T;
        if (rm3Var != null) {
            rm3Var.d();
        }
    }

    private final void setSliderThickness(float f) {
        this.D = f;
        this.E = f / 2.0f;
        j(true);
    }

    public final void c(um3 um3Var) {
        um3Var.getClass();
        this.R.put(um3Var.a(), um3Var);
        um3Var.a = this;
    }

    public final void d(wz3 wz3Var) {
        wz3Var.getClass();
        this.Q.put(wz3Var.a(), wz3Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        bc1 bc1Var;
        canvas.getClass();
        super.dispatchDraw(canvas);
        int iSave = canvas.save();
        canvas.clipPath(this.t);
        boolean z = this.G;
        if (z && this.i == null) {
            float f = this.P;
            canvas.drawRoundRect(this.n, f, f, this.f);
        } else if (z && (bc1Var = this.i) != null) {
            bc1Var.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    public final void e(float f, boolean z) {
        ValueAnimator valueAnimator = this.z;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.z;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.z;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        float fN = ll0.n(f, 0.0f, 100.0f);
        this.x = fN;
        if (!z) {
            setProgress(fN);
            invalidate();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.w, fN);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new qh(this, valueAnimatorOfFloat, 2));
        valueAnimatorOfFloat.start();
        this.z = valueAnimatorOfFloat;
    }

    public final void f() {
        this.v = true;
        invalidate();
    }

    public final void g() {
        if (this.C == tm3.a) {
            int iOrdinal = this.F.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                this.O = this.k / 2.0f;
            } else {
                if (iOrdinal != 2 && iOrdinal != 3) {
                    ki4.a();
                    return;
                }
                this.O = this.j / 2.0f;
            }
        } else {
            this.O = this.E;
        }
        float f = this.O;
        float f2 = this.N;
        if (f > f2) {
            this.O = f2;
        }
        MultiWaveHeader multiWaveHeader = this.b;
        if (multiWaveHeader != null) {
            multiWaveHeader.setCornerRadius(this.O);
        }
        FireView fireView = this.c;
        if (fireView != null) {
            fireView.setCornerRadius(this.O);
        }
        nm3 nm3Var = this.d;
        if (nm3Var != null) {
            nm3Var.setCornerRadius(this.O);
        }
        this.P = this.O - (this.f.getStrokeWidth() / 2.0f);
        Path path = this.t;
        path.reset();
        float f3 = this.O;
        path.addRoundRect(this.l, f3, f3, Path.Direction.CW);
        j(false);
        invalidateOutline();
    }

    @Override // defpackage.ii1
    public ValueAnimator getCurrentAnimator() {
        return this.V;
    }

    public final float getProgress() {
        return this.w;
    }

    public final int getProgressBackgroundColor() {
        return this.e.getColor();
    }

    public final rm3 getProgressChangedListener() {
        return this.T;
    }

    public boolean getSliderJumpToTouch() {
        return this.S;
    }

    public om3 getSliderListener() {
        return this.U;
    }

    @Override // defpackage.ii1
    public float getSliderProgress() {
        return this.w;
    }

    public final float getSliderThickness() {
        return this.D;
    }

    public final tm3 getSliderThicknessType() {
        return this.C;
    }

    public final bc1 getStrokeDrawable() {
        return this.i;
    }

    public void h(boolean z) {
        FireView fireView;
        this.h.d(z);
        qm3 qm3Var = this.a;
        if (qm3Var == qm3.b) {
            MultiWaveHeader multiWaveHeader = this.b;
            if (multiWaveHeader != null) {
                if (!z) {
                    multiWaveHeader.b0 = false;
                    return;
                } else {
                    if (multiWaveHeader.b0) {
                        return;
                    }
                    multiWaveHeader.b0 = true;
                    multiWaveHeader.h0 = System.currentTimeMillis();
                    multiWaveHeader.invalidate();
                    return;
                }
            }
            return;
        }
        if (qm3Var != qm3.c || (fireView = this.c) == null) {
            return;
        }
        dw1 dw1Var = fireView.a;
        boolean z2 = fireView.i;
        if (z) {
            if (z2) {
                return;
            }
            fireView.i = true;
            if (fireView.isAttachedToWindow()) {
                dw1Var.e(rv1.ON_RESUME);
                return;
            }
            return;
        }
        if (z2) {
            fireView.i = false;
            if (fireView.isAttachedToWindow()) {
                dw1Var.e(rv1.ON_PAUSE);
            }
        }
    }

    public final void i() {
        float f;
        if (((getProgressBackgroundColor() >> 24) & 255) > 235) {
            ViewOutlineProvider outlineProvider = getOutlineProvider();
            x20 x20Var = this.u;
            if (!um1.d(outlineProvider, x20Var)) {
                setOutlineProvider(x20Var);
            }
            f = this.s;
        } else {
            setOutlineProvider(null);
            f = 0.0f;
        }
        setElevation(f);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.v) {
            super.invalidate();
        }
    }

    public final void j(boolean z) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int iOrdinal = this.F.ordinal();
        tm3 tm3Var = tm3.a;
        RectF rectF = this.l;
        RectF rectF2 = this.m;
        if (iOrdinal == 0 || iOrdinal == 1) {
            tm3 tm3Var2 = this.C;
            float f = tm3Var2 == tm3Var ? paddingTop : (((this.k / 2.0f) - this.E) + paddingTop) - paddingBottom;
            float f2 = this.k;
            float f3 = tm3Var2 == tm3Var ? f2 - paddingBottom : (((f2 / 2.0f) + this.E) - paddingBottom) + paddingTop;
            float f4 = paddingLeft;
            float f5 = this.j - paddingRight;
            rectF.top = f;
            rectF.bottom = f3;
            rectF.left = f4;
            rectF.right = f5;
            float f6 = f2 / 2.0f;
            float f7 = this.K;
            float f8 = paddingTop;
            float f9 = paddingBottom;
            rectF2.top = ((f6 - f7) + f8) - f9;
            rectF2.bottom = ((f6 + f7) - f9) + f8;
            rectF2.left = f4 + getRoundedProgressLevelRadius();
            rectF2.right = f5 - getRoundedProgressLevelRadius();
        } else {
            if (iOrdinal != 2 && iOrdinal != 3) {
                ki4.a();
                return;
            }
            float f10 = paddingTop;
            float f11 = this.k - paddingBottom;
            tm3 tm3Var3 = this.C;
            float f12 = tm3Var3 == tm3Var ? paddingLeft : ((this.j / 2.0f) - this.E) + paddingLeft;
            float f13 = this.j;
            if (tm3Var3 != tm3Var) {
                f13 = (f13 / 2.0f) + this.E;
            }
            float f14 = f13 - paddingRight;
            rectF.top = f10;
            rectF.bottom = f11;
            rectF.left = f12;
            rectF.right = f14;
            rectF2.top = f10 + getRoundedProgressLevelRadius();
            rectF2.bottom = f11 - getRoundedProgressLevelRadius();
            float f15 = this.j / 2.0f;
            float f16 = this.K;
            rectF2.left = (f15 - f16) + paddingLeft;
            rectF2.right = (f15 + f16) - paddingRight;
        }
        this.o.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        k();
        l();
        if (z) {
            g();
        }
        nm3 nm3Var = this.d;
        if (nm3Var != null) {
            int width = getWidth();
            int height = getHeight();
            if (width == 0 || height == 0) {
                return;
            }
            nm3Var.setThumbHeight(width);
            float f17 = width;
            nm3Var.setTrackHeight(n52.A(0.7f * f17));
            nm3Var.setTrackIconSize(n52.A(f17 * 1.4f));
            ViewGroup.LayoutParams layoutParams = nm3Var.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = width;
                layoutParams.height = height;
            }
            nm3Var.requestLayout();
        }
    }

    public final void k() {
        Paint paint = this.f;
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        RectF rectF = this.l;
        float f = rectF.left + strokeWidth;
        float f2 = rectF.top + strokeWidth;
        float f3 = rectF.right - strokeWidth;
        float f4 = rectF.bottom - strokeWidth;
        RectF rectF2 = this.n;
        rectF2.set(f, f2, f3, f4);
        bc1 bc1Var = this.i;
        if (bc1Var != null) {
            Rect rect = new Rect();
            rectF2.roundOut(rect);
            bc1Var.setBounds(rect);
        }
        this.P = this.O - (paint.getStrokeWidth() / 2.0f);
    }

    public final void l() {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        boolean z = this.H;
        float roundedProgressLevelRadius = this.k;
        if (z) {
            roundedProgressLevelRadius -= getRoundedProgressLevelRadius() * 2.0f;
        }
        int iOrdinal = this.F.ordinal();
        Rect rect = this.o;
        if (iOrdinal == 0) {
            float f = paddingLeft;
            float f2 = ((((this.j - f) - paddingRight) * this.w) / 100.0f) + f;
            this.q = f2;
            this.r = roundedProgressLevelRadius / 2.0f;
            rect.right = (int) f2;
        } else if (iOrdinal == 1) {
            float f3 = ((100.0f - this.w) * this.j) / 100.0f;
            this.q = f3;
            this.r = roundedProgressLevelRadius / 2.0f;
            rect.left = (int) f3;
        } else if (iOrdinal == 2) {
            this.q = this.j / 2.0f;
            float f4 = paddingTop;
            float f5 = (((100.0f - this.w) * ((roundedProgressLevelRadius - f4) - paddingBottom)) / 100.0f) + f4;
            this.r = f5;
            rect.top = (int) f5;
            int roundedProgressLevelRadius2 = (int) (getRoundedProgressLevelRadius() / 2.0f);
            int i = rect.top + roundedProgressLevelRadius2;
            Rect rect2 = this.p;
            rect2.top = i;
            rect2.bottom = rect.top + this.M + roundedProgressLevelRadius2;
            float f6 = this.q;
            rect2.left = (int) (f6 - (r4 / 2));
            rect2.right = (int) (f6 + (r4 / 2));
            Drawable drawable = this.L;
            if (drawable != null) {
                drawable.setBounds(rect2);
            }
        } else {
            if (iOrdinal != 3) {
                ki4.a();
                return;
            }
            this.q = this.j / 2.0f;
            float f7 = paddingTop;
            float f8 = ((((roundedProgressLevelRadius - f7) - paddingBottom) * this.w) / 100.0f) + f7;
            this.r = f8;
            rect.bottom = (int) f8;
        }
        hn3 hn3Var = this.h;
        hn3Var.setBounds(rect);
        if (this.H) {
            hn3Var.setCornerRadius(this.O);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawable;
        canvas.getClass();
        int iSave = canvas.save();
        canvas.clipPath(this.t);
        int iOrdinal = this.J.ordinal();
        Paint paint = this.e;
        if (iOrdinal == 0) {
            canvas.drawRect(this.l, paint);
        } else if (iOrdinal != 1) {
            ki4.a();
            return;
        } else {
            RectF rectF = this.m;
            float f = this.K;
            canvas.drawRoundRect(rectF, f, f, paint);
        }
        if (this.a == qm3.a) {
            this.h.draw(canvas);
        }
        if (this.I && (drawable = this.L) != null) {
            drawable.draw(canvas);
        }
        canvas.restoreToCount(iSave);
        sz3 sz3Var = this.g;
        if (sz3Var != null) {
            sz3Var.a(canvas, this.q, this.r);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        float f;
        super.onSizeChanged(i, i2, i3, i4);
        this.j = i;
        this.k = i2;
        if (this.C == tm3.a) {
            int iOrdinal = this.F.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                f = this.k;
            } else {
                if (iOrdinal != 2 && iOrdinal != 3) {
                    ki4.a();
                    return;
                }
                f = this.j;
            }
            setSliderThickness(f);
        }
        j(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r29) {
        /*
            Method dump skipped, instruction units count: 732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // defpackage.ii1
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        this.B = v50Var;
        this.h.b(v50Var);
        qm3 qm3Var = this.a;
        if (qm3Var == qm3.b) {
            int i = v50Var.b;
            MultiWaveHeader multiWaveHeader = this.b;
            multiWaveHeader.getClass();
            int iOrdinal = v50Var.a.ordinal();
            if (iOrdinal == 0) {
                multiWaveHeader.setColor(i);
            } else {
                if (iOrdinal != 1) {
                    ki4.a();
                    return;
                }
                ArrayList arrayList = v50Var.c.a;
                if (arrayList.size() <= 1) {
                    multiWaveHeader.setColor(i);
                } else {
                    int[] iArrD0 = l50.d0(arrayList);
                    if (iArrD0.length != 0) {
                        int[] iArr = new int[iArrD0.length];
                        int length = iArrD0.length - 1;
                        if (length >= 0) {
                            int i2 = 0;
                            while (true) {
                                iArr[length - i2] = iArrD0[i2];
                                if (i2 == length) {
                                    break;
                                } else {
                                    i2++;
                                }
                            }
                        }
                        iArrD0 = iArr;
                    }
                    multiWaveHeader.setColors(iArrD0);
                }
            }
            multiWaveHeader.setColorAlpha(Math.min(Color.alpha(i) / 255.0f, 1.0f));
        } else if (qm3Var == qm3.c) {
            FireView fireView = this.c;
            fireView.getClass();
            fireView.m10setFireColor8_81llA(wx4.b(v50Var.b));
        } else if (qm3Var == qm3.d) {
            nm3 nm3Var = this.d;
            nm3Var.getClass();
            nm3Var.setAccentColor(v50Var.b);
        }
        invalidate();
    }

    public final void setBackgroundTrackThickness(float f) {
        this.K = f;
        invalidate();
    }

    public final void setBackgroundType(sm3 sm3Var) {
        sm3Var.getClass();
        this.J = sm3Var;
        invalidate();
    }

    public final void setCornerRadius(float f) {
        this.N = f;
        g();
        invalidate();
    }

    @Override // defpackage.ii1
    public void setCurrentAnimator(ValueAnimator valueAnimator) {
        this.V = valueAnimator;
    }

    public final void setDirection(pm3 pm3Var) {
        fn3 fn3Var;
        GradientDrawable.Orientation orientation;
        pm3Var.getClass();
        this.F = pm3Var;
        int iOrdinal = pm3Var.ordinal();
        if (iOrdinal == 0) {
            fn3Var = fn3.a;
        } else if (iOrdinal != 1) {
            qm3 qm3Var = qm3.b;
            if (iOrdinal == 2) {
                if (this.a == qm3Var) {
                    MultiWaveHeader multiWaveHeader = this.b;
                    multiWaveHeader.getClass();
                    multiWaveHeader.setScaleY(-1.0f);
                }
                fn3Var = fn3.c;
            } else {
                if (iOrdinal != 3) {
                    ki4.a();
                    return;
                }
                if (this.a == qm3Var) {
                    MultiWaveHeader multiWaveHeader2 = this.b;
                    multiWaveHeader2.getClass();
                    multiWaveHeader2.setScaleY(1.0f);
                }
                fn3Var = fn3.d;
            }
        } else {
            fn3Var = fn3.b;
        }
        hn3 hn3Var = this.h;
        hn3Var.getClass();
        hn3Var.d = fn3Var;
        int iOrdinal2 = fn3Var.ordinal();
        if (iOrdinal2 == 0) {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        } else if (iOrdinal2 == 1) {
            orientation = GradientDrawable.Orientation.RIGHT_LEFT;
        } else if (iOrdinal2 == 2) {
            orientation = GradientDrawable.Orientation.BOTTOM_TOP;
        } else {
            if (iOrdinal2 != 3) {
                ki4.a();
                return;
            }
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        }
        hn3Var.setOrientation(orientation);
        hn3Var.e();
        j(true);
        invalidate();
    }

    public final void setEffect(qm3 qm3Var) {
        qm3Var.getClass();
        int iOrdinal = this.a.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                View view = this.b;
                if (view != null) {
                    removeView(view);
                    MultiWaveHeader multiWaveHeader = this.b;
                    if (multiWaveHeader != null) {
                        multiWaveHeader.b0 = false;
                        multiWaveHeader.V.clear();
                        multiWaveHeader.N = null;
                        multiWaveHeader.r0.clear();
                        multiWaveHeader.s0.clear();
                        multiWaveHeader.t0.clear();
                        multiWaveHeader.u0.clear();
                    }
                    this.b = null;
                }
            } else if (iOrdinal == 2) {
                View view2 = this.c;
                if (view2 != null) {
                    removeView(view2);
                    FireView fireView = this.c;
                    if (fireView != null) {
                        fireView.b();
                    }
                    this.c = null;
                }
            } else {
                if (iOrdinal != 3) {
                    ki4.a();
                    return;
                }
                View view3 = this.d;
                if (view3 != null) {
                    removeView(view3);
                    this.d = null;
                }
            }
        }
        this.a = qm3Var;
        int iOrdinal2 = qm3Var.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                Context context = getContext();
                context.getClass();
                MultiWaveHeader multiWaveHeader2 = new MultiWaveHeader(context, null, 0, 6, null);
                addView(multiWaveHeader2, 0);
                multiWaveHeader2.setScaleY(this.F == pm3.d ? 1.0f : -1.0f);
                multiWaveHeader2.setColorAlpha(1.0f);
                multiWaveHeader2.setGradientAngle(90);
                multiWaveHeader2.setCornerRadius(this.O);
                multiWaveHeader2.setProgress(this.w / 100.0f);
                ViewGroup.LayoutParams layoutParams = multiWaveHeader2.getLayoutParams();
                layoutParams.getClass();
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.width = -1;
                layoutParams2.height = -1;
                this.b = multiWaveHeader2;
            } else if (iOrdinal2 == 2) {
                Context context2 = getContext();
                context2.getClass();
                FireView fireView2 = new FireView(context2, null, 0, 6, null);
                addView(fireView2, 0);
                fireView2.setFireLevel(this.w / 100.0f);
                ViewGroup.LayoutParams layoutParams3 = fireView2.getLayoutParams();
                layoutParams3.getClass();
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                layoutParams4.width = -1;
                layoutParams4.height = -1;
                this.c = fireView2;
            } else {
                if (iOrdinal2 != 3) {
                    ki4.a();
                    return;
                }
                Context context3 = getContext();
                context3.getClass();
                nm3 nm3Var = new nm3(context3, null, 0);
                nm3Var.setLabelBehavior(2);
                nm3Var.setBackgroundColor(-65536);
                nm3Var.setOrientation(1);
                nm3Var.setThumbElevation(0.0f);
                nm3Var.setThumbTrackGapSize(d55.o(context3, 7));
                nm3Var.setThumbWidth(d55.o(context3, 5));
                nm3Var.setValueFrom(0.0f);
                nm3Var.setValueTo(100.0f);
                addView(nm3Var, 0);
                nm3Var.setValue(this.w);
                nm3Var.setEnabled(false);
                ViewGroup.LayoutParams layoutParams5 = nm3Var.getLayoutParams();
                layoutParams5.getClass();
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams5;
                layoutParams6.width = -1;
                layoutParams6.height = -1;
                layoutParams6.gravity = 17;
                nm3Var.setLayoutParams(layoutParams6);
                this.d = nm3Var;
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        j(true);
    }

    @Override // defpackage.ii1
    public /* bridge */ void setPanelBackgroundColor(int i) {
    }

    public final void setParticles(boolean z) {
        FireView fireView;
        qm3 qm3Var = this.a;
        if (qm3Var == qm3.b) {
            MultiWaveHeader multiWaveHeader = this.b;
            if (multiWaveHeader != null) {
                multiWaveHeader.setParticleEffectsEnabled(z);
                return;
            }
            return;
        }
        if (qm3Var != qm3.c || (fireView = this.c) == null) {
            return;
        }
        fireView.setParticlesEnabled(z);
    }

    public final void setProgressBackgroundColor(int i) {
        this.e.setColor(i);
        invalidate();
        i();
    }

    public final void setProgressChangedListener(rm3 rm3Var) {
        this.T = rm3Var;
    }

    public final void setRoundedProgressLevel(boolean z) {
        this.H = z;
        invalidate();
    }

    public final void setShowSliderIcon(boolean z) {
        this.I = z;
        invalidate();
    }

    public final void setSliderElevation(float f) {
        this.s = f;
        i();
    }

    public final void setSliderIconColor(int i) {
        Drawable drawable = this.L;
        if (drawable != null) {
            wk.q(i, drawable);
        }
        invalidate();
    }

    public final void setSliderIconDrawable(Drawable drawable) {
        this.L = drawable;
        l();
        invalidate();
    }

    @Override // defpackage.ii1
    public void setSliderJumpToTouch(boolean z) {
        this.S = z;
    }

    @Override // defpackage.ii1
    public void setSliderListener(om3 om3Var) {
        this.U = om3Var;
    }

    @Override // defpackage.ii1
    public void setSliderProgressSilent(int i) {
        if (this.A) {
            return;
        }
        e(i, true);
    }

    @Override // defpackage.ii1
    public void setSliderProgressSilentNow(float f) {
        nm3 nm3Var;
        if (!this.A) {
            e(f, false);
        }
        qm3 qm3Var = this.a;
        if (qm3Var == qm3.b) {
            MultiWaveHeader multiWaveHeader = this.b;
            multiWaveHeader.getClass();
            multiWaveHeader.setProgress(ll0.n(f, 0.0f, 100.0f) / 100.0f);
        } else if (qm3Var == qm3.c) {
            FireView fireView = this.c;
            fireView.getClass();
            fireView.setFireLevel(ll0.n(f, 0.0f, 100.0f) / 100.0f);
        } else {
            if (qm3Var != qm3.d || (nm3Var = this.d) == null) {
                return;
            }
            nm3Var.setValue(ll0.n(f, 0.0f, 100.0f));
        }
    }

    public final void setSliderThicknessType(tm3 tm3Var) {
        tm3Var.getClass();
        this.C = tm3Var;
    }

    public final void setStrokeColor(int i) {
        this.f.setColor(i);
        invalidate();
    }

    public final void setStrokeDrawable(bc1 bc1Var) {
        this.i = bc1Var;
    }

    public final void setStrokeThickness(float f) {
        this.f.setStrokeWidth(f);
        k();
        invalidate();
    }

    public final void setThickness(float f) {
        setSliderThickness(f);
        g();
        invalidate();
    }

    public final void setThicknessType(tm3 tm3Var) {
        tm3Var.getClass();
        this.C = tm3Var;
        j(true);
        invalidate();
    }

    public final void setThumb(sz3 sz3Var) {
        sz3Var.getClass();
        this.g = sz3Var;
        sz3Var.a = this;
        v50 v50Var = this.B;
        sz3Var.c(v50Var != null ? v50Var.b : 0);
        invalidate();
    }

    public final void setThumbColor(int i) {
        sz3 sz3Var = this.g;
        if (sz3Var != null) {
            sz3Var.c(i);
        }
    }

    public final void setWaveCount(int i) {
        MultiWaveHeader multiWaveHeader = this.b;
        if (multiWaveHeader != null) {
            multiWaveHeader.setWaves(wx4.F(i));
        }
    }

    public final void setWaveHeight(int i) {
        MultiWaveHeader multiWaveHeader = this.b;
        if (multiWaveHeader != null) {
            multiWaveHeader.setWaveHeight(i);
        }
    }

    public final void setWaveParticleBubbleColor(int i) {
        MultiWaveHeader multiWaveHeader = this.b;
        if (multiWaveHeader != null) {
            multiWaveHeader.setParticleBubbleColor(i);
        }
    }

    public final void setWaveParticleSplashColor(int i) {
        MultiWaveHeader multiWaveHeader = this.b;
        if (multiWaveHeader != null) {
            multiWaveHeader.setParticleSplashColor(i);
        }
    }

    public final void setWaveVelocity(float f) {
        MultiWaveHeader multiWaveHeader = this.b;
        if (multiWaveHeader != null) {
            multiWaveHeader.setVelocity(f);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SliderMaster(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SliderMaster(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SliderMaster(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }

    public /* synthetic */ SliderMaster(Context context, AttributeSet attributeSet, int i, int i2, int i3, pl0 pl0Var) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }
}
