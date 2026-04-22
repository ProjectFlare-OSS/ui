package com.sdsmdg.harjot.crollerTest;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.tombayley.volumepanel.service.ui.sliders.StyleKnobCroller;
import defpackage.eg0;
import defpackage.f03;
import defpackage.gj2;
import defpackage.mi2;
import defpackage.om3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class Croller extends View {
    public float A;
    public int B;
    public int C;
    public float D;
    public String E;
    public String F;
    public int G;
    public float H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public boolean N;
    public boolean O;
    public boolean P;
    public RectF Q;
    public mi2 R;
    public float a;
    public float b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public float g;
    public float h;
    public float i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public float u;
    public float v;
    public float w;
    public float x;
    public float y;
    public float z;

    public Croller(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = 0.0f;
        this.h = 3.0f;
        this.i = 0.0f;
        this.j = false;
        this.k = Color.parseColor("#222222");
        this.l = Color.parseColor("#000000");
        this.m = Color.parseColor("#FFA036");
        this.n = Color.parseColor("#FFA036");
        this.o = Color.parseColor("#111111");
        this.p = Color.parseColor("#82222222");
        this.q = Color.parseColor("#82000000");
        this.r = Color.parseColor("#82FFA036");
        this.s = Color.parseColor("#82FFA036");
        this.t = Color.parseColor("#82111111");
        this.u = -1.0f;
        this.v = -1.0f;
        this.w = 25.0f;
        this.x = 10.0f;
        this.y = -1.0f;
        this.z = -1.0f;
        this.A = -1.0f;
        this.B = 25;
        this.C = 1;
        this.D = 7.0f;
        this.E = "Label";
        this.G = 0;
        this.H = 14.0f;
        this.I = -1;
        this.J = -16777216;
        this.K = 30;
        this.L = 0;
        this.M = -1;
        this.N = true;
        this.O = false;
        this.P = false;
        c(context, attributeSet);
        b();
    }

    public final void a() {
        Typeface typefaceCreateFromAsset = Typeface.DEFAULT;
        if (getLabelFont() != null && !getLabelFont().isEmpty()) {
            typefaceCreateFromAsset = Typeface.createFromAsset(getContext().getAssets(), getLabelFont());
        }
        int labelStyle = getLabelStyle();
        if (labelStyle == 0) {
            this.c.setTypeface(typefaceCreateFromAsset);
            return;
        }
        if (labelStyle == 1) {
            this.c.setTypeface(Typeface.create(typefaceCreateFromAsset, 1));
        } else if (labelStyle == 2) {
            this.c.setTypeface(Typeface.create(typefaceCreateFromAsset, 2));
        } else {
            if (labelStyle != 3) {
                return;
            }
            this.c.setTypeface(Typeface.create(typefaceCreateFromAsset, 3));
        }
    }

    public final void b() {
        Paint paint = new Paint();
        this.c = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.c.setFakeBoldText(true);
        this.c.setTextAlign(Paint.Align.CENTER);
        this.c.setTextSize(this.H);
        a();
        Paint paint3 = new Paint();
        this.d = paint3;
        paint3.setAntiAlias(true);
        this.d.setStrokeWidth(this.x);
        this.d.setStyle(style);
        Paint paint4 = new Paint();
        this.e = paint4;
        paint4.setAntiAlias(true);
        this.e.setStrokeWidth(this.w);
        this.e.setStyle(style);
        Paint paint5 = new Paint();
        this.f = paint5;
        paint5.setAntiAlias(true);
        this.f.setStrokeWidth(this.D);
        boolean z = this.N;
        Paint paint6 = this.e;
        if (z) {
            paint6.setColor(this.n);
            this.d.setColor(this.o);
            this.f.setColor(this.m);
            this.c.setColor(this.I);
        } else {
            paint6.setColor(this.s);
            this.d.setColor(this.t);
            this.f.setColor(this.r);
            this.c.setColor(this.J);
        }
        this.Q = new RectF();
    }

    public final void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f03.a);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(4, true));
        setProgress(typedArrayObtainStyledAttributes.getInt(30, 1));
        setLabel(typedArrayObtainStyledAttributes.getString(9));
        setBackCircleColor(typedArrayObtainStyledAttributes.getColor(1, this.k));
        setMainCircleColor(typedArrayObtainStyledAttributes.getColor(15, this.l));
        setIndicatorColor(typedArrayObtainStyledAttributes.getColor(5, this.m));
        setProgressPrimaryColor(typedArrayObtainStyledAttributes.getColor(21, this.n));
        setProgressSecondaryColor(typedArrayObtainStyledAttributes.getColor(26, this.o));
        setBackCircleDisabledColor(typedArrayObtainStyledAttributes.getColor(2, this.p));
        setMainCircleDisabledColor(typedArrayObtainStyledAttributes.getColor(16, this.q));
        setIndicatorDisabledColor(typedArrayObtainStyledAttributes.getColor(6, this.r));
        setProgressPrimaryDisabledColor(typedArrayObtainStyledAttributes.getColor(22, this.s));
        setProgressSecondaryDisabledColor(typedArrayObtainStyledAttributes.getColor(27, this.t));
        setLabelSize(typedArrayObtainStyledAttributes.getDimension(13, (int) TypedValue.applyDimension(1, this.H, getResources().getDisplayMetrics())));
        setLabelColor(typedArrayObtainStyledAttributes.getColor(10, this.I));
        setlabelDisabledColor(typedArrayObtainStyledAttributes.getColor(11, this.J));
        setLabelFont(typedArrayObtainStyledAttributes.getString(12));
        setLabelStyle(typedArrayObtainStyledAttributes.getInt(14, 0));
        setIndicatorWidth(typedArrayObtainStyledAttributes.getFloat(7, 7.0f));
        setIsContinuous(typedArrayObtainStyledAttributes.getBoolean(8, false));
        setProgressPrimaryCircleSize(typedArrayObtainStyledAttributes.getFloat(20, -1.0f));
        setProgressSecondaryCircleSize(typedArrayObtainStyledAttributes.getFloat(25, -1.0f));
        setProgressPrimaryStrokeWidth(typedArrayObtainStyledAttributes.getFloat(23, 25.0f));
        setProgressSecondaryStrokeWidth(typedArrayObtainStyledAttributes.getFloat(28, 10.0f));
        setSweepAngle(typedArrayObtainStyledAttributes.getInt(31, -1));
        setStartOffset(typedArrayObtainStyledAttributes.getInt(29, 30));
        setMax(typedArrayObtainStyledAttributes.getInt(18, 25));
        setMin(typedArrayObtainStyledAttributes.getInt(19, 1));
        this.h = this.C + 2;
        setBackCircleRadius(typedArrayObtainStyledAttributes.getFloat(3, -1.0f));
        setProgressRadius(typedArrayObtainStyledAttributes.getFloat(24, -1.0f));
        setAntiClockwise(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null && motionEvent.getAction() == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getBackCircleColor() {
        return this.k;
    }

    public int getBackCircleDisabledColor() {
        return this.p;
    }

    public float getBackCircleRadius() {
        return this.z;
    }

    public int getIndicatorColor() {
        return this.m;
    }

    public int getIndicatorDisabledColor() {
        return this.r;
    }

    public float getIndicatorWidth() {
        return this.D;
    }

    public String getLabel() {
        return this.E;
    }

    public int getLabelColor() {
        return this.I;
    }

    public String getLabelFont() {
        return this.F;
    }

    public float getLabelSize() {
        return this.H;
    }

    public int getLabelStyle() {
        return this.G;
    }

    public int getMainCircleColor() {
        return this.l;
    }

    public int getMainCircleDisabledColor() {
        return this.q;
    }

    public float getMainCircleRadius() {
        return this.y;
    }

    public int getMax() {
        return this.B;
    }

    public int getMin() {
        return this.C;
    }

    public int getProgress() {
        return (int) (this.h - 2.0f);
    }

    public float getProgressPrimaryCircleSize() {
        return this.u;
    }

    public int getProgressPrimaryColor() {
        return this.n;
    }

    public int getProgressPrimaryDisabledColor() {
        return this.s;
    }

    public float getProgressPrimaryStrokeWidth() {
        return this.w;
    }

    public float getProgressRadius() {
        return this.A;
    }

    public float getProgressSecondaryCircleSize() {
        return this.v;
    }

    public int getProgressSecondaryColor() {
        return this.o;
    }

    public int getProgressSecondaryDisabledColor() {
        return this.t;
    }

    public float getProgressSecondaryStrokeWidth() {
        return this.x;
    }

    public int getStartOffset() {
        return this.K;
    }

    public int getSweepAngle() {
        return this.M;
    }

    public int getlabelDisabledColor() {
        return this.J;
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.N;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        int i2;
        om3 sliderListener;
        super.onDraw(canvas);
        mi2 mi2Var = this.R;
        if (mi2Var != null) {
            int i3 = (int) (this.h - 2.0f);
            StyleKnobCroller styleKnobCroller = (StyleKnobCroller) ((gj2) mi2Var).a;
            if (styleKnobCroller.e && styleKnobCroller.f && (sliderListener = styleKnobCroller.getSliderListener()) != null) {
                sliderListener.b(i3, true);
            }
        }
        boolean z = this.N;
        Paint paint = this.e;
        if (z) {
            paint.setColor(this.n);
            this.d.setColor(this.o);
            this.f.setColor(this.m);
            this.c.setColor(this.I);
        } else {
            paint.setColor(this.s);
            this.d.setColor(this.t);
            this.f.setColor(this.r);
            this.c.setColor(this.J);
        }
        if (this.j) {
            int iMin = (int) (Math.min(this.a, this.b) * 0.90625f);
            if (this.M == -1) {
                this.M = 360 - (this.K * 2);
            }
            if (this.y == -1.0f) {
                this.y = iMin * 0.73333335f;
            }
            if (this.z == -1.0f) {
                this.z = iMin * 0.8666667f;
            }
            if (this.A == -1.0f) {
                this.A = iMin;
            }
            this.d.setStrokeWidth(this.x);
            Paint paint2 = this.d;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            this.e.setStrokeWidth(this.w);
            this.e.setStyle(style);
            this.f.setStrokeWidth(this.D);
            this.c.setTextSize(this.H);
            float fMin = Math.min(this.h, this.B + 2);
            RectF rectF = this.Q;
            float f = this.a;
            float f2 = this.A;
            float f3 = this.b;
            rectF.set(f - f2, f3 - f2, f + f2, f3 + f2);
            canvas.drawArc(this.Q, this.K + 90.0f, this.M, false, this.d);
            boolean z2 = this.O;
            RectF rectF2 = this.Q;
            int i4 = this.K;
            if (z2) {
                canvas2 = canvas;
                canvas2.drawArc(rectF2, 90.0f - i4, (this.M / this.B) * (fMin - 2.0f) * (-1.0f), false, this.e);
            } else {
                canvas2 = canvas;
                canvas2.drawArc(rectF2, i4 + 90.0f, (this.M / this.B) * (fMin - 2.0f), false, this.e);
            }
            float f4 = (((this.h - 2.0f) / this.B) * (this.M / 360.0f)) + (this.K / 360.0f);
            if (this.O) {
                f4 = 1.0f - f4;
            }
            float f5 = iMin;
            double d = f5 * 0.4f;
            double d2 = (1.0d - ((double) f4)) * 6.283185307179586d;
            float fSin = this.a + ((float) (Math.sin(d2) * d));
            float fCos = this.b + ((float) (Math.cos(d2) * d));
            double d3 = f5 * 0.6f;
            float fSin2 = ((float) (Math.sin(d2) * d3)) + this.a;
            float fCos2 = this.b + ((float) (Math.cos(d2) * d3));
            this.d.setStyle(Paint.Style.FILL);
            boolean z3 = this.N;
            Paint paint3 = this.d;
            if (z3) {
                paint3.setColor(this.k);
            } else {
                paint3.setColor(this.p);
            }
            canvas2.drawCircle(this.a, this.b, this.z, this.d);
            boolean z4 = this.N;
            Paint paint4 = this.d;
            if (z4) {
                paint4.setColor(this.l);
            } else {
                paint4.setColor(this.q);
            }
            canvas2.drawCircle(this.a, this.b, this.y, this.d);
            canvas2.drawText(this.E, this.a, (this.b + ((float) (((double) iMin) * 1.1d))) - this.c.getFontMetrics().descent, this.c);
            canvas2.drawLine(fSin, fCos, fSin2, fCos2, this.f);
            return;
        }
        this.L = this.K - 15;
        this.f.setStrokeWidth(this.D);
        this.c.setTextSize(this.H);
        int iMin2 = (int) (Math.min(this.a, this.b) * 0.90625f);
        if (this.M == -1) {
            this.M = 360 - (this.L * 2);
        }
        if (this.y == -1.0f) {
            this.y = iMin2 * 0.73333335f;
        }
        if (this.z == -1.0f) {
            this.z = iMin2 * 0.8666667f;
        }
        if (this.A == -1.0f) {
            this.A = iMin2;
        }
        float fMax = Math.max(3.0f, this.h);
        float fMin2 = Math.min(this.h, this.B + 2);
        int i5 = (int) fMax;
        while (true) {
            if (i5 >= this.B + 3) {
                break;
            }
            float f6 = (((this.M / 360.0f) * i5) / (r5 + 5)) + (this.L / 360.0f);
            if (this.O) {
                f6 = 1.0f - f6;
            }
            double d4 = (1.0d - ((double) f6)) * 6.283185307179586d;
            float fSin3 = this.a + ((float) (((double) this.A) * Math.sin(d4)));
            float fCos3 = this.b + ((float) (Math.cos(d4) * ((double) this.A)));
            float f7 = this.v;
            if (f7 == -1.0f) {
                canvas.drawCircle(fSin3, fCos3, (this.M / 270.0f) * (20.0f / this.B) * (iMin2 / 30.0f), this.d);
            } else {
                canvas.drawCircle(fSin3, fCos3, f7, this.d);
            }
            i5++;
        }
        int i6 = 3;
        while (true) {
            float f8 = i6;
            i = this.L;
            i2 = this.M;
            if (f8 > fMin2) {
                break;
            }
            float f9 = (((i2 / 360.0f) * f8) / (this.B + 5)) + (i / 360.0f);
            if (this.O) {
                f9 = 1.0f - f9;
            }
            double d5 = (1.0d - ((double) f9)) * 6.283185307179586d;
            float fSin4 = this.a + ((float) (Math.sin(d5) * ((double) this.A)));
            float fCos4 = this.b + ((float) (Math.cos(d5) * ((double) this.A)));
            float f10 = this.u;
            if (f10 == -1.0f) {
                canvas.drawCircle(fSin4, fCos4, (this.M / 270.0f) * (20.0f / this.B) * (this.A / 15.0f), this.e);
            } else {
                canvas.drawCircle(fSin4, fCos4, f10, this.e);
            }
            i6++;
        }
        float f11 = (((i2 / 360.0f) * this.h) / (this.B + 5)) + (i / 360.0f);
        if (this.O) {
            f11 = 1.0f - f11;
        }
        float f12 = iMin2;
        double d6 = f12 * 0.4f;
        double d7 = (1.0d - ((double) f11)) * 6.283185307179586d;
        float fSin5 = this.a + ((float) (Math.sin(d7) * d6));
        float fCos5 = this.b + ((float) (Math.cos(d7) * d6));
        double d8 = f12 * 0.6f;
        float fSin6 = this.a + ((float) (Math.sin(d7) * d8));
        float fCos6 = this.b + ((float) (Math.cos(d7) * d8));
        boolean z5 = this.N;
        Paint paint5 = this.d;
        if (z5) {
            paint5.setColor(this.k);
        } else {
            paint5.setColor(this.p);
        }
        canvas.drawCircle(this.a, this.b, this.z, this.d);
        boolean z6 = this.N;
        Paint paint6 = this.d;
        if (z6) {
            paint6.setColor(this.l);
        } else {
            paint6.setColor(this.q);
        }
        canvas.drawCircle(this.a, this.b, this.y, this.d);
        canvas.drawText(this.E, this.a, (this.b + ((float) (((double) iMin2) * 1.1d))) - this.c.getFontMetrics().descent, this.c);
        canvas.drawLine(fSin5, fCos5, fSin6, fCos6, this.f);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a = getWidth() / 2;
        this.b = getHeight() / 2;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = (int) ((getContext().getResources().getDisplayMetrics().densityDpi / 160.0f) * 160.0f);
        int i4 = (int) ((getContext().getResources().getDisplayMetrics().densityDpi / 160.0f) * 160.0f);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int iMin = mode == 1073741824 ? size : mode == Integer.MIN_VALUE ? Math.min(i3, size) : size2;
        if (mode2 == 1073741824) {
            size = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            size = Math.min(i4, size2);
        }
        if (mode != 0 || mode2 != 0) {
            i4 = size;
            i3 = iMin;
        }
        setMeasuredDimension(i3, i4);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mi2 mi2Var;
        if (!this.N) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float f = x - this.a;
        float f2 = y - this.b;
        if (((float) Math.sqrt((f2 * f2) + (f * f))) > Math.max(this.y, Math.max(this.z, this.A))) {
            if (this.P && (mi2Var = this.R) != null) {
                StyleKnobCroller styleKnobCroller = (StyleKnobCroller) ((gj2) mi2Var).a;
                if (styleKnobCroller.e) {
                    styleKnobCroller.f = false;
                    om3 sliderListener = styleKnobCroller.getSliderListener();
                    if (sliderListener != null) {
                        sliderListener.e();
                    }
                }
                this.P = false;
            }
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            float fAtan2 = ((float) ((Math.atan2(motionEvent.getY() - this.b, motionEvent.getX() - this.a) * 180.0d) / 3.141592653589793d)) - 90.0f;
            this.i = fAtan2;
            if (fAtan2 < 0.0f) {
                this.i = fAtan2 + 360.0f;
            }
            this.i = (float) Math.floor((this.i / 360.0f) * (this.B + 5));
            mi2 mi2Var2 = this.R;
            if (mi2Var2 != null) {
                StyleKnobCroller styleKnobCroller2 = (StyleKnobCroller) ((gj2) mi2Var2).a;
                if (styleKnobCroller2.e) {
                    styleKnobCroller2.f = true;
                    om3 sliderListener2 = styleKnobCroller2.getSliderListener();
                    if (sliderListener2 != null) {
                        sliderListener2.a();
                    }
                }
                this.P = true;
                return true;
            }
        } else {
            if (motionEvent.getAction() == 2) {
                float fAtan22 = ((float) ((Math.atan2(motionEvent.getY() - this.b, motionEvent.getX() - this.a) * 180.0d) / 3.141592653589793d)) - 90.0f;
                this.g = fAtan22;
                if (fAtan22 < 0.0f) {
                    this.g = fAtan22 + 360.0f;
                }
                float fFloor = (float) Math.floor((this.g / 360.0f) * (this.B + 5));
                this.g = fFloor;
                int i = this.B;
                float f3 = i + 4;
                if (fFloor / f3 <= 0.75f || (this.i - 0.0f) / f3 >= 0.25f) {
                    float f4 = this.i;
                    if (f4 / f3 <= 0.75f || (fFloor - 0.0f) / f3 >= 0.25f) {
                        boolean z = this.O;
                        float f5 = this.h;
                        if (z) {
                            this.h = f5 - (fFloor - f4);
                        } else {
                            this.h = (fFloor - f4) + f5;
                        }
                        float f6 = i + 2;
                        if (this.h > f6) {
                            this.h = f6;
                        }
                        float f7 = this.h;
                        float f8 = this.C + 2;
                        if (f7 < f8) {
                            this.h = f8;
                        }
                    } else {
                        boolean z2 = this.O;
                        float f9 = this.h;
                        if (z2) {
                            float f10 = f9 - 1.0f;
                            this.h = f10;
                            float f11 = this.C + 2;
                            if (f10 < f11) {
                                this.h = f11;
                            }
                        } else {
                            float f12 = f9 + 1.0f;
                            this.h = f12;
                            float f13 = i + 2;
                            if (f12 > f13) {
                                this.h = f13;
                            }
                        }
                    }
                } else {
                    boolean z3 = this.O;
                    float f14 = this.h;
                    if (z3) {
                        float f15 = f14 + 1.0f;
                        this.h = f15;
                        float f16 = i + 2;
                        if (f15 > f16) {
                            this.h = f16;
                        }
                    } else {
                        float f17 = f14 - 1.0f;
                        this.h = f17;
                        float f18 = this.C + 2;
                        if (f17 < f18) {
                            this.h = f18;
                        }
                    }
                }
                this.i = fFloor;
                invalidate();
                return true;
            }
            if (motionEvent.getAction() != 1) {
                return super.onTouchEvent(motionEvent);
            }
            mi2 mi2Var3 = this.R;
            if (mi2Var3 != null) {
                StyleKnobCroller styleKnobCroller3 = (StyleKnobCroller) ((gj2) mi2Var3).a;
                if (styleKnobCroller3.e) {
                    styleKnobCroller3.f = false;
                    om3 sliderListener3 = styleKnobCroller3.getSliderListener();
                    if (sliderListener3 != null) {
                        sliderListener3.e();
                    }
                }
                this.P = false;
            }
        }
        return true;
    }

    public void setAntiClockwise(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setBackCircleColor(int i) {
        this.k = i;
        invalidate();
    }

    public void setBackCircleDisabledColor(int i) {
        this.p = i;
        invalidate();
    }

    public void setBackCircleRadius(float f) {
        this.z = f;
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.N = z;
        invalidate();
    }

    public void setIndicatorColor(int i) {
        this.m = i;
        invalidate();
    }

    public void setIndicatorDisabledColor(int i) {
        this.r = i;
        invalidate();
    }

    public void setIndicatorWidth(float f) {
        this.D = f;
        invalidate();
    }

    public void setIsContinuous(boolean z) {
        this.j = z;
        invalidate();
    }

    public void setLabel(String str) {
        this.E = str;
        invalidate();
    }

    public void setLabelColor(int i) {
        this.I = i;
        invalidate();
    }

    public void setLabelFont(String str) {
        this.F = str;
        if (this.c != null) {
            a();
        }
        invalidate();
    }

    public void setLabelSize(float f) {
        this.H = f;
        invalidate();
    }

    public void setLabelStyle(int i) {
        this.G = i;
        invalidate();
    }

    public void setMainCircleColor(int i) {
        this.l = i;
        invalidate();
    }

    public void setMainCircleDisabledColor(int i) {
        this.q = i;
        invalidate();
    }

    public void setMainCircleRadius(float f) {
        this.y = f;
        invalidate();
    }

    public void setMax(int i) {
        int i2 = this.C;
        if (i < i2) {
            this.B = i2;
        } else {
            this.B = i;
        }
        invalidate();
    }

    public void setMin(int i) {
        if (i < 0) {
            this.C = 0;
        } else {
            int i2 = this.B;
            if (i > i2) {
                this.C = i2;
            } else {
                this.C = i;
            }
        }
        invalidate();
    }

    public void setOnCrollerChangeListener(mi2 mi2Var) {
        this.R = mi2Var;
    }

    public void setOnProgressChangedListener(eg0 eg0Var) {
    }

    public void setProgress(int i) {
        this.h = i + 2;
        invalidate();
    }

    public void setProgressPrimaryCircleSize(float f) {
        this.u = f;
        invalidate();
    }

    public void setProgressPrimaryColor(int i) {
        this.n = i;
        invalidate();
    }

    public void setProgressPrimaryDisabledColor(int i) {
        this.s = i;
        invalidate();
    }

    public void setProgressPrimaryStrokeWidth(float f) {
        this.w = f;
        invalidate();
    }

    public void setProgressRadius(float f) {
        this.A = f;
        invalidate();
    }

    public void setProgressSecondaryCircleSize(float f) {
        this.v = f;
        invalidate();
    }

    public void setProgressSecondaryColor(int i) {
        this.o = i;
        invalidate();
    }

    public void setProgressSecondaryDisabledColor(int i) {
        this.t = i;
        invalidate();
    }

    public void setProgressSecondaryStrokeWidth(float f) {
        this.x = f;
        invalidate();
    }

    public void setStartOffset(int i) {
        this.K = i;
        invalidate();
    }

    public void setSweepAngle(int i) {
        this.M = i;
        invalidate();
    }

    public void setlabelDisabledColor(int i) {
        this.J = i;
        invalidate();
    }

    public Croller(Context context) {
        super(context);
        this.g = 0.0f;
        this.h = 3.0f;
        this.i = 0.0f;
        this.j = false;
        this.k = Color.parseColor("#222222");
        this.l = Color.parseColor("#000000");
        this.m = Color.parseColor("#FFA036");
        this.n = Color.parseColor("#FFA036");
        this.o = Color.parseColor("#111111");
        this.p = Color.parseColor("#82222222");
        this.q = Color.parseColor("#82000000");
        this.r = Color.parseColor("#82FFA036");
        this.s = Color.parseColor("#82FFA036");
        this.t = Color.parseColor("#82111111");
        this.u = -1.0f;
        this.v = -1.0f;
        this.w = 25.0f;
        this.x = 10.0f;
        this.y = -1.0f;
        this.z = -1.0f;
        this.A = -1.0f;
        this.B = 25;
        this.C = 1;
        this.D = 7.0f;
        this.E = "Label";
        this.G = 0;
        this.H = 14.0f;
        this.I = -1;
        this.J = -16777216;
        this.K = 30;
        this.L = 0;
        this.M = -1;
        this.N = true;
        this.O = false;
        this.P = false;
        b();
    }

    public Croller(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = 0.0f;
        this.h = 3.0f;
        this.i = 0.0f;
        this.j = false;
        this.k = Color.parseColor("#222222");
        this.l = Color.parseColor("#000000");
        this.m = Color.parseColor("#FFA036");
        this.n = Color.parseColor("#FFA036");
        this.o = Color.parseColor("#111111");
        this.p = Color.parseColor("#82222222");
        this.q = Color.parseColor("#82000000");
        this.r = Color.parseColor("#82FFA036");
        this.s = Color.parseColor("#82FFA036");
        this.t = Color.parseColor("#82111111");
        this.u = -1.0f;
        this.v = -1.0f;
        this.w = 25.0f;
        this.x = 10.0f;
        this.y = -1.0f;
        this.z = -1.0f;
        this.A = -1.0f;
        this.B = 25;
        this.C = 1;
        this.D = 7.0f;
        this.E = "Label";
        this.G = 0;
        this.H = 14.0f;
        this.I = -1;
        this.J = -16777216;
        this.K = 30;
        this.L = 0;
        this.M = -1;
        this.N = true;
        this.O = false;
        this.P = false;
        c(context, attributeSet);
        b();
    }
}
