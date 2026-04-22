package com.jaredrummler.android.colorpicker;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.Toast;
import defpackage.a03;
import defpackage.ei4;
import defpackage.ib;
import defpackage.s94;
import defpackage.xw;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ColorPanelView extends View {
    public ib a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public Rect f;
    public Rect g;
    public RectF h;
    public final boolean i;
    public final int j;
    public int k;
    public int l;
    public int m;

    public ColorPanelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = new RectF();
        this.k = -9539986;
        this.l = -16777216;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, a03.a);
        this.m = typedArrayObtainStyledAttributes.getInt(1, 1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(2, false);
        this.i = z;
        if (z && this.m != 1) {
            xw.p("Color preview is only available in circle mode");
            throw null;
        }
        this.k = typedArrayObtainStyledAttributes.getColor(0, -9539986);
        typedArrayObtainStyledAttributes.recycle();
        if (this.k == -9539986) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(new TypedValue().data, new int[]{R.attr.textColorSecondary});
            this.k = typedArrayObtainStyledAttributes2.getColor(0, this.k);
            typedArrayObtainStyledAttributes2.recycle();
        }
        this.j = ei4.k(context, 1.0f);
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.c = paint2;
        paint2.setAntiAlias(true);
        if (this.i) {
            this.e = new Paint();
        }
        if (this.m == 1) {
            Bitmap bitmap = ((BitmapDrawable) context.getDrawable(com.tombayley.volumepanel.R.drawable.cpv_alpha)).getBitmap();
            Paint paint3 = new Paint();
            this.d = paint3;
            paint3.setAntiAlias(true);
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.d.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        }
    }

    public final void a() {
        int[] iArr = new int[2];
        Rect rect = new Rect();
        getLocationOnScreen(iArr);
        getWindowVisibleDisplayFrame(rect);
        Context context = getContext();
        int width = getWidth();
        int height = getHeight();
        int i = (height / 2) + iArr[1];
        int i2 = (width / 2) + iArr[0];
        WeakHashMap weakHashMap = s94.a;
        if (getLayoutDirection() == 0) {
            i2 = context.getResources().getDisplayMetrics().widthPixels - i2;
        }
        StringBuilder sb = new StringBuilder("#");
        int iAlpha = Color.alpha(this.l);
        int i3 = this.l;
        if (iAlpha != 255) {
            sb.append(Integer.toHexString(i3).toUpperCase(Locale.ENGLISH));
        } else {
            sb.append(String.format("%06X", Integer.valueOf(i3 & 16777215)).toUpperCase(Locale.ENGLISH));
        }
        Toast toastMakeText = Toast.makeText(context, sb.toString(), 0);
        if (i < rect.height()) {
            toastMakeText.setGravity(8388661, i2, (iArr[1] + height) - rect.top);
        } else {
            toastMakeText.setGravity(81, 0, height);
        }
        toastMakeText.show();
    }

    public int getBorderColor() {
        return this.k;
    }

    public int getColor() {
        return this.l;
    }

    public int getShape() {
        return this.m;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i = this.k;
        Paint paint = this.b;
        paint.setColor(i);
        int i2 = this.l;
        Paint paint2 = this.c;
        paint2.setColor(i2);
        int i3 = this.m;
        int i4 = this.j;
        if (i3 == 0) {
            if (i4 > 0) {
                canvas.drawRect(this.f, paint);
            }
            ib ibVar = this.a;
            if (ibVar != null) {
                ibVar.draw(canvas);
            }
            canvas.drawRect(this.g, paint2);
            return;
        }
        if (i3 == 1) {
            int measuredWidth = getMeasuredWidth() / 2;
            if (i4 > 0) {
                canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, measuredWidth, paint);
            }
            if (Color.alpha(this.l) < 255) {
                canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, measuredWidth - i4, this.d);
            }
            if (!this.i) {
                canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, measuredWidth - i4, paint2);
            } else {
                canvas.drawArc(this.h, 90.0f, 180.0f, true, this.e);
                canvas.drawArc(this.h, 270.0f, 180.0f, true, this.c);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.m;
        if (i3 == 0) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        } else if (i3 != 1) {
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(i, i);
            setMeasuredDimension(getMeasuredWidth(), getMeasuredWidth());
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.l = bundle.getInt("color");
            parcelable = bundle.getParcelable("instanceState");
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("color", this.l);
        return bundle;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = this.m;
        boolean z = this.i;
        if (i5 == 0 || z) {
            Rect rect = new Rect();
            this.f = rect;
            rect.left = getPaddingLeft();
            this.f.right = i - getPaddingRight();
            this.f.top = getPaddingTop();
            this.f.bottom = i2 - getPaddingBottom();
            Rect rect2 = this.f;
            int i6 = this.j;
            if (z) {
                this.h = new RectF(rect2.left + i6, rect2.top + i6, rect2.right - i6, rect2.bottom - i6);
                return;
            }
            this.g = new Rect(rect2.left + i6, rect2.top + i6, rect2.right - i6, rect2.bottom - i6);
            ib ibVar = new ib(ei4.k(getContext(), 4.0f));
            this.a = ibVar;
            ibVar.setBounds(Math.round(this.g.left), Math.round(this.g.top), Math.round(this.g.right), Math.round(this.g.bottom));
        }
    }

    public void setBorderColor(int i) {
        this.k = i;
        invalidate();
    }

    public void setColor(int i) {
        this.l = i;
        invalidate();
    }

    public void setOriginalColor(int i) {
        Paint paint = this.e;
        if (paint != null) {
            paint.setColor(i);
        }
    }

    public void setShape(int i) {
        this.m = i;
        invalidate();
    }

    public ColorPanelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ColorPanelView(Context context) {
        this(context, null);
    }
}
