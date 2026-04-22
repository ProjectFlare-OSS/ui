package com.jem.rubberpicker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import defpackage.aw3;
import defpackage.b7;
import defpackage.c03;
import defpackage.hb3;
import defpackage.ki4;
import defpackage.nu0;
import defpackage.rd;
import defpackage.vp3;
import defpackage.xp3;
import defpackage.xw;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class RubberSeekBar extends View {
    public hb3 A;
    public final aw3 a;
    public final Path b;
    public vp3 c;
    public float d;
    public float e;
    public final ArrayBlockingQueue f;
    public float g;
    public float h;
    public float i;
    public float j;
    public nu0 k;
    public Drawable l;
    public int m;
    public int n;
    public boolean o;
    public float p;
    public float q;
    public float r;
    public int s;
    public int t;
    public int u;
    public int v;
    public float w;
    public float x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RubberSeekBar(Context context) {
        super(context);
        context.getClass();
        this.a = new aw3(new b7(9, this));
        this.b = new Path();
        this.d = -1.0f;
        this.e = -1.0f;
        this.f = new ArrayBlockingQueue(1);
        this.j = -1.0f;
        this.k = nu0.b;
        this.z = 100;
        d(null);
    }

    public static Paint a(RubberSeekBar rubberSeekBar) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(rubberSeekBar.s);
        paint.setStrokeWidth(5.0f);
        paint.setAntiAlias(true);
        return paint;
    }

    public static void b(RubberSeekBar rubberSeekBar) {
        rubberSeekBar.e = rubberSeekBar.getTrackY();
        rubberSeekBar.invalidate();
    }

    private final Paint getPaint() {
        return (Paint) this.a.getValue();
    }

    private final float getTrackEndX() {
        float width;
        float f;
        if (this.l != null) {
            e();
            width = getWidth();
            f = this.m;
        } else {
            width = getWidth();
            f = this.p;
        }
        return width - f;
    }

    private final float getTrackStartX() {
        if (this.l == null) {
            return this.p;
        }
        e();
        return this.m;
    }

    private final float getTrackY() {
        return getHeight() / 2.0f;
    }

    public final void c(Canvas canvas) {
        getPaint().setColor(this.t);
        getPaint().setStrokeWidth(this.r);
        canvas.drawLine(getTrackStartX(), getTrackY(), this.d, getTrackY(), getPaint());
        getPaint().setColor(this.s);
        getPaint().setStrokeWidth(this.q);
        canvas.drawLine(this.d, getTrackY(), getTrackEndX(), getTrackY(), getPaint());
    }

    public final void d(AttributeSet attributeSet) {
        nu0 nu0Var;
        Context context = getContext();
        context.getClass();
        this.j = rd.j(context, 24.0f);
        Context context2 = getContext();
        context2.getClass();
        this.p = rd.j(context2, 16.0f);
        Context context3 = getContext();
        context3.getClass();
        this.q = rd.j(context3, 2.0f);
        Context context4 = getContext();
        context4.getClass();
        this.r = rd.j(context4, 4.0f);
        this.s = -7829368;
        this.t = -13062932;
        this.u = -8205574;
        this.v = -1;
        this.w = 0.2f;
        this.x = 200.0f;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, c03.a, 0, 0);
            typedArrayObtainStyledAttributes.getClass();
            getContext().getClass();
            this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, (int) rd.j(r10, 24.0f));
            getContext().getClass();
            this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, (int) rd.j(r1, 16.0f));
            getContext().getClass();
            this.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, (int) rd.j(r1, 2.0f));
            getContext().getClass();
            this.r = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, (int) rd.j(r1, 4.0f));
            this.l = typedArrayObtainStyledAttributes.getDrawable(14);
            this.s = typedArrayObtainStyledAttributes.getColor(10, -7829368);
            this.t = typedArrayObtainStyledAttributes.getColor(5, -13062932);
            this.u = typedArrayObtainStyledAttributes.getColor(4, -8205574);
            this.v = typedArrayObtainStyledAttributes.getColor(1, -1);
            this.w = typedArrayObtainStyledAttributes.getFloat(0, 0.2f);
            this.x = typedArrayObtainStyledAttributes.getFloat(12, 200.0f);
            this.y = typedArrayObtainStyledAttributes.getInt(9, 0);
            this.z = typedArrayObtainStyledAttributes.getInt(8, 100);
            int i = typedArrayObtainStyledAttributes.getInt(3, 1);
            if (i != 0) {
                nu0Var = nu0.b;
                if (i != 1 && i == 2) {
                    nu0Var = nu0.c;
                }
            } else {
                nu0Var = nu0.a;
            }
            this.k = nu0Var;
            if (typedArrayObtainStyledAttributes.hasValue(7)) {
                setCurrentValue(typedArrayObtainStyledAttributes.getInt(7, this.y));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void e() {
        Drawable drawable;
        if ((this.m == 0 || this.n == 0) && (drawable = this.l) != null) {
            this.m = Math.abs(drawable.getBounds().right - drawable.getBounds().left) / 2;
            this.n = Math.abs(drawable.getBounds().bottom - drawable.getBounds().top) / 2;
        }
    }

    public final int getCurrentValue() {
        return this.d <= getTrackStartX() ? this.y : this.d >= getTrackEndX() ? this.z : Math.round(((this.d - getTrackStartX()) / (getTrackEndX() - getTrackStartX())) * (this.z - this.y)) + this.y;
    }

    public final float getDampingRation() {
        return this.w;
    }

    public final nu0 getElasticBehavior() {
        return this.k;
    }

    public final int getMax() {
        return this.z;
    }

    public final int getMin() {
        return this.y;
    }

    public final float getStiffness() {
        return this.x;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
        }
        ViewParent parent2 = getParent();
        ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup2 != null) {
            viewGroup2.setClipToPadding(false);
        }
        if (this.e == getTrackY()) {
            c(canvas);
        } else {
            Path path = this.b;
            path.reset();
            path.moveTo(getTrackStartX(), getTrackY());
            int iOrdinal = this.k.ordinal();
            if (iOrdinal == 0) {
                getPaint().setColor(this.t);
                getPaint().setStrokeWidth(this.r);
                path.lineTo(this.d, this.e);
                canvas.drawPath(path, getPaint());
                path.reset();
                path.moveTo(this.d, this.e);
                getPaint().setColor(this.s);
                getPaint().setStrokeWidth(this.q);
                path.lineTo(getTrackEndX(), getHeight() / 2.0f);
                canvas.drawPath(path, getPaint());
            } else if (iOrdinal == 1) {
                this.g = (this.d + getTrackStartX()) / 2.0f;
                float height = getHeight() / 2.0f;
                this.h = height;
                float f = this.g;
                this.i = f;
                float f2 = this.e;
                path.cubicTo(f, height, f, f2, this.d, f2);
                getPaint().setColor(this.t);
                getPaint().setStrokeWidth(this.r);
                canvas.drawPath(path, getPaint());
                path.reset();
                path.moveTo(this.d, this.e);
                float trackEndX = (this.d + getTrackEndX()) / 2.0f;
                this.g = trackEndX;
                this.h = this.e;
                this.i = trackEndX;
                path.cubicTo(this.g, this.h, this.i, getHeight() / 2.0f, getTrackEndX(), getTrackY());
                getPaint().setColor(this.s);
                getPaint().setStrokeWidth(this.q);
                canvas.drawPath(path, getPaint());
            } else {
                if (iOrdinal != 2) {
                    ki4.a();
                    return;
                }
                c(canvas);
            }
        }
        if (this.k == nu0.c) {
            this.e = getTrackY();
        }
        if (this.l != null) {
            canvas.translate(this.d, this.e);
            Drawable drawable = this.l;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        getPaint().setColor(this.t);
        getPaint().setStyle(Paint.Style.FILL);
        canvas.drawCircle(this.d, this.e, this.p, getPaint());
        if (this.o) {
            getPaint().setColor(this.u);
        } else {
            getPaint().setColor(this.v);
        }
        canvas.drawCircle(this.d, this.e, this.p - this.r, getPaint());
        getPaint().setStyle(Paint.Style.STROKE);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.d < getTrackStartX()) {
            ArrayBlockingQueue arrayBlockingQueue = this.f;
            if (arrayBlockingQueue.isEmpty()) {
                this.d = getTrackStartX();
            } else {
                Object objPoll = arrayBlockingQueue.poll();
                objPoll.getClass();
                setCurrentValue(((Number) objPoll).intValue());
            }
            this.e = getTrackY();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.l != null) {
            e();
            i3 = this.n * 2;
        } else {
            i3 = (int) (this.p * 2.0f);
        }
        int defaultSize = View.getDefaultSize(getSuggestedMinimumWidth(), i);
        int paddingBottom = getPaddingBottom() + getPaddingTop() + i3;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            paddingBottom = size;
        } else if (mode == Integer.MIN_VALUE) {
            paddingBottom = Math.min(paddingBottom, size);
        }
        setMeasuredDimension(defaultSize, paddingBottom);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0217, code lost:
    
        invalidate();
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x021a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01e1, code lost:
    
        if (r0 < (r2 + r4)) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01f2, code lost:
    
        if (r1 <= (r0 * r0)) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01f4, code lost:
    
        r7 = r6.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01f6, code lost:
    
        if (r7 == null) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01f8, code lost:
    
        r7.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01fb, code lost:
    
        r6.o = true;
        r7 = r6.A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01ff, code lost:
    
        if (r7 == null) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0201, code lost:
    
        r7 = (com.tombayley.volumepanel.service.ui.sliders.StyleHorizontalRubber) ((defpackage.vm2) r7).b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0209, code lost:
    
        if (r7.e != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x020c, code lost:
    
        r7.d = true;
        r7 = r7.getSliderListener();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0212, code lost:
    
        if (r7 == null) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0214, code lost:
    
        r7.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00be A[PHI: r7
      0x00be: PHI (r7v30 float) = (r7v21 float), (r7v36 float) binds: [B:43:0x011c, B:35:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0140  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instruction units count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jem.rubberpicker.RubberSeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setCurrentValue(int i) {
        int i2 = this.y;
        if (i < i2) {
            i = i2;
        }
        int i3 = this.z;
        if (i > i3) {
            i = i3;
        }
        if (getTrackEndX() < 0.0f) {
            ArrayBlockingQueue arrayBlockingQueue = this.f;
            if (!arrayBlockingQueue.isEmpty()) {
                arrayBlockingQueue.clear();
            }
            arrayBlockingQueue.offer(Integer.valueOf(i));
            return;
        }
        int i4 = this.y;
        this.d = ((getTrackEndX() - getTrackStartX()) * ((i - i4) / (this.z - i4))) + getTrackStartX();
        if (this.A != null) {
            getCurrentValue();
        }
        invalidate();
    }

    public final void setDampingRatio(float f) {
        xp3 xp3Var;
        if (f < 0.0f) {
            xw.l("Damping ratio must be non-negative");
            return;
        }
        this.w = f;
        vp3 vp3Var = this.c;
        if (vp3Var != null && (xp3Var = vp3Var.k) != null) {
            xp3Var.a(f);
        }
        vp3 vp3Var2 = this.c;
        if (vp3Var2 != null && vp3Var2.f) {
            vp3Var2.a(getTrackY());
        }
        invalidate();
    }

    public final void setDefaultThumbInsideColor(int i) {
        this.v = i;
        invalidate();
    }

    public final void setElasticBehavior(nu0 nu0Var) {
        vp3 vp3Var;
        nu0Var.getClass();
        this.k = nu0Var;
        if (nu0Var == nu0.c && (vp3Var = this.c) != null) {
            vp3Var.b();
        }
        invalidate();
    }

    public final void setHighlightThumbOnTouchColor(int i) {
        this.u = i;
        invalidate();
    }

    public final void setHighlightTrackColor(int i) {
        this.t = i;
        invalidate();
    }

    public final void setHighlightTrackWidth(float f) {
        Context context = getContext();
        context.getClass();
        this.r = rd.j(context, f);
        invalidate();
    }

    public final void setMax(int i) {
        if (i <= this.y) {
            xw.l("Max value must be greater than min value");
            return;
        }
        int currentValue = getCurrentValue();
        this.z = i;
        if (i < currentValue) {
            setCurrentValue(i);
        } else {
            setCurrentValue(currentValue);
        }
    }

    public final void setMin(int i) {
        if (i >= this.z) {
            xw.l("Min value must be smaller than max value");
            return;
        }
        int currentValue = getCurrentValue();
        this.y = i;
        if (i > currentValue) {
            setCurrentValue(i);
        } else {
            setCurrentValue(currentValue);
        }
    }

    public final void setNormalTrackColor(int i) {
        this.s = i;
        invalidate();
    }

    public final void setNormalTrackWidth(float f) {
        Context context = getContext();
        context.getClass();
        this.q = rd.j(context, f);
        invalidate();
    }

    public final void setOnRubberSeekBarChangeListener(hb3 hb3Var) {
        hb3Var.getClass();
        this.A = hb3Var;
    }

    public final void setStiffness(float f) {
        xp3 xp3Var;
        if (f <= 0.0f) {
            xw.l("Spring stiffness constant must be positive.");
            return;
        }
        this.x = f;
        vp3 vp3Var = this.c;
        if (vp3Var != null && (xp3Var = vp3Var.k) != null) {
            xp3Var.b(f);
        }
        vp3 vp3Var2 = this.c;
        if (vp3Var2 != null && vp3Var2.f) {
            vp3Var2.a(getTrackY());
        }
        invalidate();
    }

    public final void setStretchRange(float f) {
        if (f < 0.0f) {
            xw.l("Stretch range value can not be negative");
            return;
        }
        Context context = getContext();
        context.getClass();
        this.j = rd.j(context, f);
        invalidate();
    }

    public final void setThumbRadius(float f) {
        if (f <= 0.0f) {
            xw.l("Thumb radius must be non-negative");
            return;
        }
        if (this.l != null) {
            xw.p("Thumb radius can not be set when drawable is used as thumb");
            return;
        }
        float trackY = getTrackY();
        int currentValue = getCurrentValue();
        Context context = getContext();
        context.getClass();
        this.p = rd.j(context, f);
        setCurrentValue(currentValue);
        float f2 = this.e;
        float f3 = this.p;
        this.e = (f2 * f3) / trackY;
        vp3 vp3Var = this.c;
        if (vp3Var != null && vp3Var.f) {
            vp3Var.a(f3);
        }
        invalidate();
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RubberSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.a = new aw3(new b7(9, this));
        this.b = new Path();
        this.d = -1.0f;
        this.e = -1.0f;
        this.f = new ArrayBlockingQueue(1);
        this.j = -1.0f;
        this.k = nu0.b;
        this.z = 100;
        d(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RubberSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.a = new aw3(new b7(9, this));
        this.b = new Path();
        this.d = -1.0f;
        this.e = -1.0f;
        this.f = new ArrayBlockingQueue(1);
        this.j = -1.0f;
        this.k = nu0.b;
        this.z = 100;
        d(attributeSet);
    }
}
