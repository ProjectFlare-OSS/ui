package com.tombayley.switchbutton;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.media.AudioManager;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import com.tombayley.volumepanel.app.ui.TransparentActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalSmartisan;
import defpackage.cd;
import defpackage.f62;
import defpackage.fv;
import defpackage.h7;
import defpackage.k03;
import defpackage.ki4;
import defpackage.l92;
import defpackage.nl1;
import defpackage.nm4;
import defpackage.qv3;
import defpackage.rn2;
import defpackage.rv3;
import defpackage.vm2;
import defpackage.yp;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class SwitchButton extends View implements Checkable {
    public static final int Q = (int) b(58.0f);
    public static final int R = (int) b(36.0f);
    public rv3 A;
    public int B;
    public ValueAnimator C;
    public final ArgbEvaluator D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public qv3 L;
    public long M;
    public final cd N;
    public final fv O;
    public final yp P;
    public int a;
    public int b;
    public int c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public float p;
    public float q;
    public float r;
    public int s;
    public int t;
    public float u;
    public float v;
    public Paint w;
    public Paint x;
    public rv3 y;
    public rv3 z;

    public SwitchButton(Context context) {
        super(context);
        new RectF();
        this.B = 0;
        this.D = new ArgbEvaluator();
        this.I = false;
        this.J = false;
        this.K = false;
        this.N = new cd(24, this);
        this.O = new fv(11, this);
        this.P = new yp(2, this);
        c(context, null);
    }

    public static float b(float f) {
        return TypedValue.applyDimension(1, f, Resources.getSystem().getDisplayMetrics());
    }

    public final void a() {
        qv3 qv3Var = this.L;
        if (qv3Var != null) {
            this.K = true;
            boolean z = this.E;
            h7 h7Var = (h7) qv3Var;
            PanelHorizontalSmartisan panelHorizontalSmartisan = (PanelHorizontalSmartisan) h7Var.b;
            Context context = (Context) h7Var.c;
            panelHorizontalSmartisan.g0 = true;
            int i = z ? 0 : 2;
            try {
                l92 l92Var = panelHorizontalSmartisan.f0;
                if (l92Var != null) {
                    ((AudioManager) l92Var.c).setRingerMode(i);
                }
            } catch (SecurityException unused) {
                rn2 panelActions = panelHorizontalSmartisan.getPanelActions();
                if (panelActions != null) {
                    ((vm2) panelActions).j();
                }
                int i2 = TransparentActivity.A;
                nl1.N(context);
            }
            panelHorizontalSmartisan.h0.postDelayed(new f62(10, panelHorizontalSmartisan), 300L);
        }
        this.K = false;
    }

    public final void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = attributeSet != null ? context.obtainStyledAttributes(attributeSet, k03.a) : null;
        this.G = typedArrayObtainStyledAttributes == null ? true : typedArrayObtainStyledAttributes.getBoolean(11, true);
        if (typedArrayObtainStyledAttributes != null) {
            typedArrayObtainStyledAttributes.getColor(17, -5592406);
        }
        int iB = (int) b(1.5f);
        if (typedArrayObtainStyledAttributes != null) {
            typedArrayObtainStyledAttributes.getDimensionPixelOffset(19, iB);
        }
        b(10.0f);
        float fB = b(4.0f);
        if (typedArrayObtainStyledAttributes != null) {
            typedArrayObtainStyledAttributes.getDimension(18, fB);
        }
        this.q = b(4.0f);
        this.r = b(4.0f);
        int iB2 = (int) b(2.5f);
        if (typedArrayObtainStyledAttributes != null) {
            iB2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(13, iB2);
        }
        this.a = iB2;
        int iB3 = (int) b(2.5f);
        if (typedArrayObtainStyledAttributes != null) {
            iB3 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(12, iB3);
        }
        this.b = iB3;
        this.c = typedArrayObtainStyledAttributes != null ? typedArrayObtainStyledAttributes.getColor(10, 855638016) : 855638016;
        this.l = typedArrayObtainStyledAttributes != null ? typedArrayObtainStyledAttributes.getColor(15, -2236963) : -2236963;
        this.m = typedArrayObtainStyledAttributes != null ? typedArrayObtainStyledAttributes.getColor(4, -11414681) : -11414681;
        int iB4 = (int) b(1.0f);
        if (typedArrayObtainStyledAttributes != null) {
            iB4 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, iB4);
        }
        this.n = iB4;
        this.o = typedArrayObtainStyledAttributes == null ? -1 : typedArrayObtainStyledAttributes.getColor(6, -1);
        int iB5 = (int) b(1.0f);
        if (typedArrayObtainStyledAttributes != null) {
            typedArrayObtainStyledAttributes.getDimensionPixelOffset(7, iB5);
        }
        this.p = b(6.0f);
        int color = typedArrayObtainStyledAttributes == null ? -1 : typedArrayObtainStyledAttributes.getColor(2, -1);
        this.s = typedArrayObtainStyledAttributes == null ? color : typedArrayObtainStyledAttributes.getColor(16, color);
        this.t = typedArrayObtainStyledAttributes == null ? color : typedArrayObtainStyledAttributes.getColor(5, color);
        int i = typedArrayObtainStyledAttributes != null ? typedArrayObtainStyledAttributes.getInt(8, 300) : 300;
        this.E = typedArrayObtainStyledAttributes == null ? false : typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.H = typedArrayObtainStyledAttributes == null ? true : typedArrayObtainStyledAttributes.getBoolean(14, true);
        this.k = typedArrayObtainStyledAttributes != null ? typedArrayObtainStyledAttributes.getColor(0, -1) : -1;
        this.F = typedArrayObtainStyledAttributes == null ? true : typedArrayObtainStyledAttributes.getBoolean(9, true);
        if (typedArrayObtainStyledAttributes != null) {
            typedArrayObtainStyledAttributes.recycle();
        }
        this.x = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        paint.setColor(color);
        if (this.G) {
            this.w.setShadowLayer(this.a, 0.0f, this.b, this.c);
        }
        this.y = new rv3();
        this.z = new rv3();
        this.A = new rv3();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.C = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(i);
        this.C.setRepeatCount(0);
        this.C.addUpdateListener(this.O);
        this.C.addListener(this.P);
        super.setClickable(true);
        super.setPadding(0, 0, 0, 0);
    }

    public final void d() {
        int i = this.B;
        if (i == 2 || i == 1 || i == 3) {
            if (this.C.isRunning()) {
                this.C.cancel();
            }
            this.B = 3;
            this.z.a(this.y);
            boolean z = this.E;
            rv3 rv3Var = this.A;
            if (z) {
                setCheckedViewState(rv3Var);
            } else {
                setUncheckViewState(rv3Var);
            }
            this.C.start();
        }
    }

    public final void e(boolean z, boolean z2) {
        if (isEnabled()) {
            if (this.K) {
                ki4.g("should NOT switch the state in method: [onCheckedChanged]!");
                return;
            }
            if (!this.J) {
                this.E = !this.E;
                if (z2) {
                    a();
                    return;
                }
                return;
            }
            if (this.C.isRunning()) {
                this.C.cancel();
            }
            if (this.F && z) {
                this.B = 5;
                this.z.a(this.y);
                boolean z3 = this.E;
                rv3 rv3Var = this.A;
                if (z3) {
                    setUncheckViewState(rv3Var);
                } else {
                    setCheckedViewState(rv3Var);
                }
                this.C.start();
                return;
            }
            boolean z4 = this.E;
            this.E = !z4;
            rv3 rv3Var2 = this.y;
            if (z4) {
                setUncheckViewState(rv3Var2);
            } else {
                setCheckedViewState(rv3Var2);
            }
            postInvalidate();
            if (z2) {
                a();
            }
        }
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.E;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.x.setStrokeWidth(this.n);
        Paint paint = this.x;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.x.setColor(this.k);
        float f = this.f;
        float f2 = this.g;
        float f3 = this.h;
        float f4 = this.i;
        float f5 = this.d;
        canvas.drawRoundRect(f, f2, f3, f4, f5, f5, this.x);
        Paint paint2 = this.x;
        Paint.Style style2 = Paint.Style.STROKE;
        paint2.setStyle(style2);
        this.x.setColor(this.l);
        float f6 = this.f;
        float f7 = this.g;
        float f8 = this.h;
        float f9 = this.i;
        float f10 = this.d;
        canvas.drawRoundRect(f6, f7, f8, f9, f10, f10, this.x);
        float f11 = this.y.d * 0.5f;
        this.x.setStyle(style2);
        this.x.setColor(this.y.b);
        this.x.setStrokeWidth((f11 * 2.0f) + this.n);
        float f12 = this.f + f11;
        float f13 = this.g + f11;
        float f14 = this.h - f11;
        float f15 = this.i - f11;
        float f16 = this.d;
        canvas.drawRoundRect(f12, f13, f14, f15, f16, f16, this.x);
        this.x.setStyle(style);
        this.x.setStrokeWidth(1.0f);
        float f17 = this.f;
        float f18 = this.g;
        float f19 = this.d;
        canvas.drawArc(f17, f18, (f19 * 2.0f) + f17, (f19 * 2.0f) + f18, 90.0f, 180.0f, true, this.x);
        float f20 = this.f;
        float f21 = this.d;
        float f22 = this.g;
        canvas.drawRect(f20 + f21, f22, this.y.a, (f21 * 2.0f) + f22, this.x);
        if (this.H) {
            int i = this.y.c;
            float f23 = this.f + this.d;
            float f24 = f23 - this.q;
            float f25 = this.j;
            float f26 = this.p;
            float f27 = f25 - f26;
            float f28 = f23 - this.r;
            float f29 = f25 + f26;
            Paint paint3 = this.x;
            paint3.setStyle(style);
            paint3.setColor(i);
            canvas.drawCircle((f28 - ((f28 - f24) / 2.0f)) + 18.0f, f29 - ((f29 - f27) / 2.0f), 14.0f, paint3);
        }
        float f30 = this.y.a;
        float f31 = this.j;
        canvas.drawCircle(f30, f31, this.e, this.w);
        this.x.setStyle(style2);
        this.x.setStrokeWidth(1.0f);
        this.x.setColor(-2236963);
        canvas.drawCircle(f30, f31, this.e, this.x);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == 0 || mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(Q, 1073741824);
        }
        if (mode2 == 0 || mode2 == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec(R, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float fMax = Math.max(this.a + this.b, this.n);
        float f = i2 - fMax;
        float f2 = (f - fMax) * 0.5f;
        this.d = f2;
        this.e = f2 - this.n;
        this.f = fMax;
        this.g = fMax;
        float f3 = i - fMax;
        this.h = f3;
        this.i = f;
        this.j = (f + fMax) * 0.5f;
        this.u = fMax + f2;
        this.v = f3 - f2;
        boolean z = this.E;
        rv3 rv3Var = this.y;
        if (z) {
            setCheckedViewState(rv3Var);
        } else {
            setUncheckViewState(rv3Var);
        }
        this.J = true;
        postInvalidate();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        cd cdVar = this.N;
        if (actionMasked == 0) {
            this.I = true;
            this.M = System.currentTimeMillis();
            removeCallbacks(cdVar);
            postDelayed(cdVar, 100L);
            return true;
        }
        if (actionMasked == 1) {
            this.I = false;
            removeCallbacks(cdVar);
            if (System.currentTimeMillis() - this.M <= 300) {
                e(true, true);
                return true;
            }
            int i = this.B;
            if (i != 2) {
                if (i != 1 && i != 3) {
                    return true;
                }
                d();
                return true;
            }
            boolean z = Math.max(0.0f, Math.min(1.0f, motionEvent.getX() / ((float) getWidth()))) > 0.5f;
            if (z == this.E) {
                d();
                return true;
            }
            this.E = z;
            if (this.C.isRunning()) {
                this.C.cancel();
            }
            this.B = 4;
            this.z.a(this.y);
            boolean z2 = this.E;
            rv3 rv3Var = this.A;
            if (z2) {
                setCheckedViewState(rv3Var);
            } else {
                setUncheckViewState(rv3Var);
            }
            this.C.start();
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3) {
                return true;
            }
            this.I = false;
            removeCallbacks(cdVar);
            int i2 = this.B;
            if (i2 != 1 && i2 != 3 && i2 != 2) {
                return true;
            }
            d();
            return true;
        }
        float x = motionEvent.getX();
        int i3 = this.B;
        if (i3 == 1 || i3 == 3) {
            float fMax = Math.max(0.0f, Math.min(1.0f, x / getWidth()));
            rv3 rv3Var2 = this.y;
            float f = this.u;
            rv3Var2.a = nm4.d(this.v, f, fMax, f);
            return true;
        }
        if (i3 == 2) {
            float fMax2 = Math.max(0.0f, Math.min(1.0f, x / getWidth()));
            rv3 rv3Var3 = this.y;
            float f2 = this.u;
            rv3Var3.a = nm4.d(this.v, f2, fMax2, f2);
            rv3Var3.b = ((Integer) this.D.evaluate(fMax2, Integer.valueOf(this.l), Integer.valueOf(this.m))).intValue();
            postInvalidate();
        }
        return true;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (z == this.E) {
            postInvalidate();
        } else {
            e(this.F, false);
        }
    }

    public void setCheckedViewState(rv3 rv3Var) {
        rv3Var.d = this.d;
        rv3Var.b = this.m;
        rv3Var.c = this.o;
        rv3Var.a = this.v;
        this.w.setColor(this.t);
    }

    public void setEnableEffect(boolean z) {
        this.F = z;
    }

    public void setOnCheckedChangeListener(qv3 qv3Var) {
        this.L = qv3Var;
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
    }

    @Override // android.view.View
    public final void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(0, 0, 0, 0);
    }

    public void setShadowEffect(boolean z) {
        if (this.G == z) {
            return;
        }
        this.G = z;
        Paint paint = this.w;
        if (z) {
            paint.setShadowLayer(this.a, 0.0f, this.b, this.c);
        } else {
            paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        }
    }

    public void setUncheckViewState(rv3 rv3Var) {
        rv3Var.d = 0.0f;
        rv3Var.b = this.l;
        rv3Var.c = 0;
        rv3Var.a = this.u;
        this.w.setColor(this.s);
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        e(true, true);
    }

    public SwitchButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new RectF();
        this.B = 0;
        this.D = new ArgbEvaluator();
        this.I = false;
        this.J = false;
        this.K = false;
        this.N = new cd(24, this);
        this.O = new fv(11, this);
        this.P = new yp(2, this);
        c(context, attributeSet);
    }

    public SwitchButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        new RectF();
        this.B = 0;
        this.D = new ArgbEvaluator();
        this.I = false;
        this.J = false;
        this.K = false;
        this.N = new cd(24, this);
        this.O = new fv(11, this);
        this.P = new yp(2, this);
        c(context, attributeSet);
    }

    public SwitchButton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        new RectF();
        this.B = 0;
        this.D = new ArgbEvaluator();
        this.I = false;
        this.J = false;
        this.K = false;
        this.N = new cd(24, this);
        this.O = new fv(11, this);
        this.P = new yp(2, this);
        c(context, attributeSet);
    }
}
