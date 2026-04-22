package com.jaredrummler.android.colorpicker;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import defpackage.a03;
import defpackage.ei4;
import defpackage.ib;
import defpackage.o60;
import defpackage.q60;
import defpackage.r60;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ColorPickerView extends View {
    public Rect A;
    public Rect B;
    public Rect C;
    public Point D;
    public ib E;
    public r60 F;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public LinearGradient m;
    public LinearGradient n;
    public q60 o;
    public q60 p;
    public int q;
    public float r;
    public float s;
    public float t;
    public boolean u;
    public String v;
    public int w;
    public int x;
    public final int y;
    public Rect z;

    public ColorPickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.q = 255;
        this.r = 360.0f;
        this.s = 0.0f;
        this.t = 0.0f;
        this.u = false;
        this.v = null;
        this.w = -4342339;
        this.x = -9539986;
        this.D = null;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, a03.b);
        this.u = typedArrayObtainStyledAttributes.getBoolean(2, false);
        this.v = typedArrayObtainStyledAttributes.getString(1);
        this.w = typedArrayObtainStyledAttributes.getColor(4, -4342339);
        this.x = typedArrayObtainStyledAttributes.getColor(3, -9539986);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(new TypedValue().data, new int[]{R.attr.textColorSecondary});
        if (this.x == -9539986) {
            this.x = typedArrayObtainStyledAttributes2.getColor(0, -9539986);
        }
        if (this.w == -4342339) {
            this.w = typedArrayObtainStyledAttributes2.getColor(0, -4342339);
        }
        typedArrayObtainStyledAttributes2.recycle();
        this.a = ei4.k(getContext(), 30.0f);
        this.b = ei4.k(getContext(), 20.0f);
        this.c = ei4.k(getContext(), 10.0f);
        this.d = ei4.k(getContext(), 5.0f);
        this.f = ei4.k(getContext(), 4.0f);
        this.e = ei4.k(getContext(), 2.0f);
        this.y = getResources().getDimensionPixelSize(com.tombayley.volumepanel.R.dimen.cpv_required_padding);
        this.g = new Paint();
        this.h = new Paint();
        this.k = new Paint();
        this.i = new Paint();
        this.j = new Paint();
        this.l = new Paint();
        Paint paint = this.h;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.h.setStrokeWidth(ei4.k(getContext(), 2.0f));
        this.h.setAntiAlias(true);
        this.k.setColor(this.w);
        this.k.setStyle(style);
        this.k.setStrokeWidth(ei4.k(getContext(), 2.0f));
        this.k.setAntiAlias(true);
        this.j.setColor(-14935012);
        this.j.setTextSize(ei4.k(getContext(), 14.0f));
        this.j.setAntiAlias(true);
        this.j.setTextAlign(Paint.Align.CENTER);
        this.j.setFakeBoldText(true);
        setFocusable(true);
        setFocusableInTouchMode(true);
    }

    private int getPreferredHeight() {
        int iK = ei4.k(getContext(), 200.0f);
        return this.u ? this.c + this.b + iK : iK;
    }

    private int getPreferredWidth() {
        return ei4.k(getContext(), 200.0f) + this.a + this.c;
    }

    public final boolean a(MotionEvent motionEvent) {
        Point point = this.D;
        if (point != null) {
            int i = point.x;
            int i2 = point.y;
            if (this.B.contains(i, i2)) {
                float y = motionEvent.getY();
                Rect rect = this.B;
                float fHeight = rect.height();
                float f = rect.top;
                this.r = 360.0f - (((y >= f ? y > ((float) rect.bottom) ? fHeight : y - f : 0.0f) * 360.0f) / fHeight);
                return true;
            }
            if (this.A.contains(i, i2)) {
                float x = motionEvent.getX();
                float y2 = motionEvent.getY();
                Rect rect2 = this.A;
                float fWidth = rect2.width();
                float fHeight2 = rect2.height();
                float f2 = rect2.left;
                float f3 = x < f2 ? 0.0f : x > ((float) rect2.right) ? fWidth : x - f2;
                float f4 = rect2.top;
                float[] fArr = {(1.0f / fWidth) * f3, 1.0f - ((1.0f / fHeight2) * (y2 >= f4 ? y2 > ((float) rect2.bottom) ? fHeight2 : y2 - f4 : 0.0f))};
                this.s = fArr[0];
                this.t = fArr[1];
                return true;
            }
            Rect rect3 = this.C;
            if (rect3 != null && rect3.contains(i, i2)) {
                int x2 = (int) motionEvent.getX();
                Rect rect4 = this.C;
                int iWidth = rect4.width();
                int i3 = rect4.left;
                this.q = 255 - (((x2 >= i3 ? x2 > rect4.right ? iWidth : x2 - i3 : 0) * 255) / iWidth);
                return true;
            }
        }
        return false;
    }

    public final void b(int i, boolean z) {
        r60 r60Var;
        int iAlpha = Color.alpha(i);
        float[] fArr = new float[3];
        Color.RGBToHSV(Color.red(i), Color.green(i), Color.blue(i), fArr);
        this.q = iAlpha;
        float f = fArr[0];
        this.r = f;
        float f2 = fArr[1];
        this.s = f2;
        float f3 = fArr[2];
        this.t = f3;
        if (z && (r60Var = this.F) != null) {
            ((o60) r60Var).m0(Color.HSVToColor(iAlpha, new float[]{f, f2, f3}));
        }
        invalidate();
    }

    public String getAlphaSliderText() {
        return this.v;
    }

    public int getBorderColor() {
        return this.x;
    }

    public int getColor() {
        return Color.HSVToColor(this.q, new float[]{this.r, this.s, this.t});
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return Math.max(super.getPaddingBottom(), this.y);
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return Math.max(super.getPaddingLeft(), this.y);
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return Math.max(super.getPaddingRight(), this.y);
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return Math.max(super.getPaddingTop(), this.y);
    }

    public int getSliderTrackerColor() {
        return this.w;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Rect rect;
        if (this.z.width() <= 0 || this.z.height() <= 0) {
            return;
        }
        Rect rect2 = this.A;
        int i = this.x;
        Paint paint = this.l;
        paint.setColor(i);
        Rect rect3 = this.z;
        canvas.drawRect(rect3.left, rect3.top, rect2.right + 1, rect2.bottom + 1, this.l);
        if (this.m == null) {
            float f = rect2.left;
            this.m = new LinearGradient(f, rect2.top, f, rect2.bottom, -1, -16777216, Shader.TileMode.CLAMP);
        }
        q60 q60Var = this.o;
        if (q60Var == null || q60Var.c != this.r) {
            if (q60Var == null) {
                this.o = new q60();
            }
            q60 q60Var2 = this.o;
            if (q60Var2.b == null) {
                q60Var2.b = Bitmap.createBitmap(rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888);
            }
            q60 q60Var3 = this.o;
            if (q60Var3.a == null) {
                q60Var3.a = new Canvas(this.o.b);
            }
            int iHSVToColor = Color.HSVToColor(new float[]{this.r, 1.0f, 1.0f});
            float f2 = rect2.left;
            float f3 = rect2.top;
            this.n = new LinearGradient(f2, f3, rect2.right, f3, -1, iHSVToColor, Shader.TileMode.CLAMP);
            this.g.setShader(new ComposeShader(this.m, this.n, PorterDuff.Mode.MULTIPLY));
            this.o.a.drawRect(0.0f, 0.0f, r2.b.getWidth(), this.o.b.getHeight(), this.g);
            this.o.c = this.r;
        }
        canvas.drawBitmap(this.o.b, (Rect) null, rect2, (Paint) null);
        float f4 = this.s;
        float f5 = this.t;
        Rect rect4 = this.A;
        float fHeight = rect4.height();
        float fWidth = rect4.width();
        Point point = new Point();
        point.x = (int) ((f4 * fWidth) + rect4.left);
        point.y = (int) (((1.0f - f5) * fHeight) + rect4.top);
        Paint paint2 = this.h;
        paint2.setColor(-16777216);
        float f6 = point.x;
        float f7 = point.y;
        int iK = ei4.k(getContext(), 1.0f);
        int i2 = this.d;
        canvas.drawCircle(f6, f7, i2 - iK, paint2);
        paint2.setColor(-2236963);
        canvas.drawCircle(point.x, point.y, i2, paint2);
        Rect rect5 = this.B;
        paint.setColor(this.x);
        canvas.drawRect(rect5.left - 1, rect5.top - 1, rect5.right + 1, rect5.bottom + 1, this.l);
        float f8 = 360.0f;
        if (this.p == null) {
            q60 q60Var4 = new q60();
            this.p = q60Var4;
            q60Var4.b = Bitmap.createBitmap(rect5.width(), rect5.height(), Bitmap.Config.ARGB_8888);
            this.p.a = new Canvas(this.p.b);
            int iHeight = (int) (rect5.height() + 0.5f);
            int[] iArr = new int[iHeight];
            float f9 = 360.0f;
            for (int i3 = 0; i3 < iHeight; i3++) {
                iArr[i3] = Color.HSVToColor(new float[]{f9, 1.0f, 1.0f});
                f9 -= 360.0f / iHeight;
            }
            Paint paint3 = new Paint();
            paint3.setStrokeWidth(0.0f);
            int i4 = 0;
            while (i4 < iHeight) {
                paint3.setColor(iArr[i4]);
                float f10 = f8;
                float f11 = i4;
                this.p.a.drawLine(0.0f, f11, r13.b.getWidth(), f11, paint3);
                i4++;
                f8 = f10;
            }
        }
        float f12 = f8;
        canvas.drawBitmap(this.p.b, (Rect) null, rect5, (Paint) null);
        float f13 = this.r;
        Rect rect6 = this.B;
        float fHeight2 = rect6.height();
        Point point2 = new Point();
        point2.y = (int) ((fHeight2 - ((f13 * fHeight2) / f12)) + rect6.top);
        point2.x = rect6.left;
        RectF rectF = new RectF();
        int i5 = rect5.left;
        int i6 = this.e;
        rectF.left = i5 - i6;
        rectF.right = rect5.right + i6;
        int i7 = point2.y;
        int i8 = this.f;
        int i9 = i8 / 2;
        rectF.top = i7 - i9;
        rectF.bottom = i9 + i7;
        Paint paint4 = this.k;
        canvas.drawRoundRect(rectF, 2.0f, 2.0f, paint4);
        if (!this.u || (rect = this.C) == null || this.E == null) {
            return;
        }
        paint.setColor(this.x);
        canvas.drawRect(rect.left - 1, rect.top - 1, rect.right + 1, rect.bottom + 1, this.l);
        this.E.draw(canvas);
        float[] fArr = {this.r, this.s, this.t};
        int iHSVToColor2 = Color.HSVToColor(fArr);
        int iHSVToColor3 = Color.HSVToColor(0, fArr);
        float f14 = rect.left;
        float f15 = rect.top;
        LinearGradient linearGradient = new LinearGradient(f14, f15, rect.right, f15, iHSVToColor2, iHSVToColor3, Shader.TileMode.CLAMP);
        Paint paint5 = this.i;
        paint5.setShader(linearGradient);
        canvas.drawRect(rect, paint5);
        String str = this.v;
        if (str != null && !str.equals("")) {
            canvas.drawText(this.v, rect.centerX(), ei4.k(getContext(), 4.0f) + rect.centerY(), this.j);
        }
        int i10 = this.q;
        Rect rect7 = this.C;
        float fWidth2 = rect7.width();
        Point point3 = new Point();
        point3.x = (int) ((fWidth2 - ((i10 * fWidth2) / 255.0f)) + rect7.left);
        point3.y = rect7.top;
        RectF rectF2 = new RectF();
        int i11 = point3.x;
        int i12 = i8 / 2;
        rectF2.left = i11 - i12;
        rectF2.right = i12 + i11;
        rectF2.top = rect.top - i6;
        rectF2.bottom = rect.bottom + i6;
        canvas.drawRoundRect(rectF2, 2.0f, 2.0f, paint4);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054 A[PHI: r1
      0x0054: PHI (r1v9 int) = (r1v3 int), (r1v12 int) binds: [B:38:0x0087, B:20:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r6, int r7) {
        /*
            r5 = this;
            int r0 = android.view.View.MeasureSpec.getMode(r6)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            int r6 = android.view.View.MeasureSpec.getSize(r6)
            int r2 = r5.getPaddingLeft()
            int r6 = r6 - r2
            int r2 = r5.getPaddingRight()
            int r6 = r6 - r2
            int r7 = android.view.View.MeasureSpec.getSize(r7)
            int r2 = r5.getPaddingBottom()
            int r7 = r7 - r2
            int r2 = r5.getPaddingTop()
            int r7 = r7 - r2
            r2 = 1073741824(0x40000000, float:2.0)
            if (r0 == r2) goto L5c
            if (r1 != r2) goto L2b
            goto L5c
        L2b:
            int r0 = r5.c
            int r1 = r7 + r0
            int r2 = r5.a
            int r1 = r1 + r2
            int r3 = r6 - r0
            int r3 = r3 - r2
            boolean r2 = r5.u
            if (r2 == 0) goto L40
            int r2 = r5.b
            int r4 = r0 + r2
            int r1 = r1 - r4
            int r0 = r0 + r2
            int r3 = r3 + r0
        L40:
            r0 = 1
            r2 = 0
            if (r1 > r6) goto L46
            r4 = r0
            goto L47
        L46:
            r4 = r2
        L47:
            if (r3 > r7) goto L4a
            goto L4b
        L4a:
            r0 = r2
        L4b:
            if (r4 == 0) goto L50
            if (r0 == 0) goto L50
            goto L5a
        L50:
            if (r0 != 0) goto L56
            if (r4 == 0) goto L56
        L54:
            r6 = r1
            goto L89
        L56:
            if (r4 != 0) goto L89
            if (r0 == 0) goto L89
        L5a:
            r7 = r3
            goto L89
        L5c:
            if (r0 != r2) goto L74
            if (r1 == r2) goto L74
            int r0 = r5.c
            int r1 = r6 - r0
            int r2 = r5.a
            int r1 = r1 - r2
            boolean r2 = r5.u
            if (r2 == 0) goto L6f
            int r2 = r5.b
            int r0 = r0 + r2
            int r1 = r1 + r0
        L6f:
            if (r1 <= r7) goto L72
            goto L89
        L72:
            r7 = r1
            goto L89
        L74:
            if (r1 != r2) goto L89
            if (r0 == r2) goto L89
            int r0 = r5.c
            int r1 = r7 + r0
            int r2 = r5.a
            int r1 = r1 + r2
            boolean r2 = r5.u
            if (r2 == 0) goto L87
            int r2 = r5.b
            int r0 = r0 + r2
            int r1 = r1 - r0
        L87:
            if (r1 <= r6) goto L54
        L89:
            int r0 = r5.getPaddingLeft()
            int r0 = r0 + r6
            int r6 = r5.getPaddingRight()
            int r6 = r6 + r0
            int r0 = r5.getPaddingTop()
            int r0 = r0 + r7
            int r7 = r5.getPaddingBottom()
            int r7 = r7 + r0
            r5.setMeasuredDimension(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jaredrummler.android.colorpicker.ColorPickerView.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.q = bundle.getInt("alpha");
            this.r = bundle.getFloat("hue");
            this.s = bundle.getFloat("sat");
            this.t = bundle.getFloat("val");
            this.u = bundle.getBoolean("show_alpha");
            this.v = bundle.getString("alpha_text");
            parcelable = bundle.getParcelable("instanceState");
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("alpha", this.q);
        bundle.putFloat("hue", this.r);
        bundle.putFloat("sat", this.s);
        bundle.putFloat("val", this.t);
        bundle.putBoolean("show_alpha", this.u);
        bundle.putString("alpha_text", this.v);
        return bundle;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Rect rect = new Rect();
        this.z = rect;
        rect.left = getPaddingLeft();
        this.z.right = i - getPaddingRight();
        this.z.top = getPaddingTop();
        this.z.bottom = i2 - getPaddingBottom();
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = null;
        Rect rect2 = this.z;
        int i5 = rect2.left + 1;
        int i6 = rect2.top + 1;
        int i7 = rect2.bottom - 1;
        int i8 = rect2.right - 1;
        int i9 = this.c;
        int i10 = this.a;
        int i11 = (i8 - i9) - i10;
        boolean z = this.u;
        int i12 = this.b;
        if (z) {
            i7 -= i12 + i9;
        }
        this.A = new Rect(i5, i6, i11, i7);
        Rect rect3 = this.z;
        int i13 = rect3.right;
        this.B = new Rect((i13 - i10) + 1, rect3.top + 1, i13 - 1, (rect3.bottom - 1) - (this.u ? i9 + i12 : 0));
        if (this.u) {
            Rect rect4 = this.z;
            int i14 = rect4.left + 1;
            int i15 = rect4.bottom;
            this.C = new Rect(i14, (i15 - i12) + 1, rect4.right - 1, i15 - 1);
            ib ibVar = new ib(ei4.k(getContext(), 4.0f));
            this.E = ibVar;
            ibVar.setBounds(Math.round(this.C.left), Math.round(this.C.top), Math.round(this.C.right), Math.round(this.C.bottom));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zA;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.D = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            zA = a(motionEvent);
        } else if (action != 1) {
            zA = action != 2 ? false : a(motionEvent);
        } else {
            this.D = null;
            zA = a(motionEvent);
        }
        if (!zA) {
            return super.onTouchEvent(motionEvent);
        }
        r60 r60Var = this.F;
        if (r60Var != null) {
            ((o60) r60Var).m0(Color.HSVToColor(this.q, new float[]{this.r, this.s, this.t}));
        }
        invalidate();
        return true;
    }

    public void setAlphaSliderText(int i) {
        setAlphaSliderText(getContext().getString(i));
    }

    public void setAlphaSliderVisible(boolean z) {
        if (this.u != z) {
            this.u = z;
            this.m = null;
            this.n = null;
            this.p = null;
            this.o = null;
            requestLayout();
        }
    }

    public void setBorderColor(int i) {
        this.x = i;
        invalidate();
    }

    public void setColor(int i) {
        b(i, false);
    }

    public void setOnColorChangedListener(r60 r60Var) {
        this.F = r60Var;
    }

    public void setSliderTrackerColor(int i) {
        this.w = i;
        this.k.setColor(i);
        invalidate();
    }

    public void setAlphaSliderText(String str) {
        this.v = str;
        invalidate();
    }

    public ColorPickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ColorPickerView(Context context) {
        this(context, null);
    }
}
