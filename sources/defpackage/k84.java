package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k84 extends b84 {
    public static final PorterDuff.Mode j = PorterDuff.Mode.SRC_IN;
    public i84 b;
    public PorterDuffColorFilter c;
    public ColorFilter d;
    public boolean e;
    public boolean f;
    public final float[] g;
    public final Matrix h;
    public final Rect i;

    public k84() {
        this.f = true;
        this.g = new float[9];
        this.h = new Matrix();
        this.i = new Rect();
        i84 i84Var = new i84();
        i84Var.c = null;
        i84Var.d = j;
        i84Var.b = new h84();
        this.b = i84Var;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.a;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.i;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.d;
        if (colorFilter == null) {
            colorFilter = this.c;
        }
        Matrix matrix = this.h;
        canvas.getMatrix(matrix);
        float[] fArr = this.g;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, (int) (rect.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        i84 i84Var = this.b;
        Bitmap bitmap = i84Var.f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != i84Var.f.getHeight()) {
            i84Var.f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            i84Var.k = true;
        }
        boolean z = this.f;
        i84 i84Var2 = this.b;
        if (!z) {
            i84Var2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(i84Var2.f);
            h84 h84Var = i84Var2.b;
            h84Var.a(h84Var.g, h84.p, canvas2, iMin, iMin2);
        } else if (i84Var2.k || i84Var2.g != i84Var2.c || i84Var2.h != i84Var2.d || i84Var2.j != i84Var2.e || i84Var2.i != i84Var2.b.getRootAlpha()) {
            i84 i84Var3 = this.b;
            i84Var3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(i84Var3.f);
            h84 h84Var2 = i84Var3.b;
            h84Var2.a(h84Var2.g, h84.p, canvas3, iMin, iMin2);
            i84 i84Var4 = this.b;
            i84Var4.g = i84Var4.c;
            i84Var4.h = i84Var4.d;
            i84Var4.i = i84Var4.b.getRootAlpha();
            i84Var4.j = i84Var4.e;
            i84Var4.k = false;
        }
        i84 i84Var5 = this.b;
        if (i84Var5.b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (i84Var5.l == null) {
                Paint paint2 = new Paint();
                i84Var5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            i84Var5.l.setAlpha(i84Var5.b.getRootAlpha());
            i84Var5.l.setColorFilter(colorFilter);
            paint = i84Var5.l;
        }
        canvas.drawBitmap(i84Var5.f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getAlpha() : this.b.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.b.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getColorFilter() : this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.a != null) {
            return new j84(this.a.getConstantState());
        }
        this.b.a = getChangingConfigurations();
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.b.b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.b.b.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i;
        char c;
        int i2;
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        i84 i84Var = this.b;
        i84Var.b = new h84();
        TypedArray typedArrayB = t83.B(resources, theme, attributeSet, rd.a);
        i84 i84Var2 = this.b;
        h84 h84Var = i84Var2.b;
        int i3 = !t83.s(xmlPullParser, "tintMode") ? -1 : typedArrayB.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i3 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i3 != 5) {
            if (i3 != 9) {
                switch (i3) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        i84Var2.d = mode;
        ColorStateList colorStateListA = null;
        int i4 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            typedArrayB.getValue(1, typedValue);
            int i5 = typedValue.type;
            if (i5 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i5 < 28 || i5 > 31) {
                Resources resources2 = typedArrayB.getResources();
                int resourceId = typedArrayB.getResourceId(1, 0);
                ThreadLocal threadLocal = v60.a;
                try {
                    colorStateListA = v60.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList = colorStateListA;
        if (colorStateList != null) {
            i84Var2.c = colorStateList;
        }
        boolean z = i84Var2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = typedArrayB.getBoolean(5, z);
        }
        i84Var2.e = z;
        float f = h84Var.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = typedArrayB.getFloat(7, f);
        }
        h84Var.j = f;
        float f2 = h84Var.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = typedArrayB.getFloat(8, f2);
        }
        h84Var.k = f2;
        if (h84Var.j <= 0.0f) {
            throw new XmlPullParserException(typedArrayB.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayB.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        h84Var.h = typedArrayB.getDimension(3, h84Var.h);
        float dimension = typedArrayB.getDimension(2, h84Var.i);
        h84Var.i = dimension;
        if (h84Var.h <= 0.0f) {
            throw new XmlPullParserException(typedArrayB.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayB.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = h84Var.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = typedArrayB.getFloat(4, alpha);
        }
        h84Var.setAlpha(alpha);
        String string = typedArrayB.getString(0);
        if (string != null) {
            h84Var.m = string;
            h84Var.o.put(string, h84Var);
        }
        typedArrayB.recycle();
        i84Var.a = getChangingConfigurations();
        i84Var.k = true;
        i84 i84Var3 = this.b;
        h84 h84Var2 = i84Var3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        e84 e84Var = h84Var2.g;
        xl xlVar = h84Var2.o;
        arrayDeque.push(e84Var);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                e84 e84Var2 = (e84) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    d84 d84Var = new d84();
                    d84Var.e = 0.0f;
                    d84Var.g = 1.0f;
                    d84Var.h = 1.0f;
                    d84Var.i = 0.0f;
                    d84Var.j = 1.0f;
                    d84Var.k = 0.0f;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    d84Var.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    d84Var.m = join;
                    d84Var.n = 4.0f;
                    TypedArray typedArrayB2 = t83.B(resources, theme, attributeSet, rd.c);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = typedArrayB2.getString(0);
                        if (string2 != null) {
                            d84Var.b = string2;
                        }
                        String string3 = typedArrayB2.getString(2);
                        if (string3 != null) {
                            d84Var.a = yi1.l(string3);
                        }
                        d84Var.f = t83.q(typedArrayB2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = d84Var.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = typedArrayB2.getFloat(12, f3);
                        }
                        d84Var.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayB2.getInt(8, -1) : -1;
                        d84Var.l = i6 != 0 ? i6 != 1 ? i6 != 2 ? d84Var.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayB2.getInt(9, -1) : -1;
                        d84Var.m = i7 != 0 ? i7 != 1 ? i7 != 2 ? d84Var.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = d84Var.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = typedArrayB2.getFloat(10, f4);
                        }
                        d84Var.n = f4;
                        d84Var.d = t83.q(typedArrayB2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = d84Var.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = typedArrayB2.getFloat(11, f5);
                        }
                        d84Var.g = f5;
                        float f6 = d84Var.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = typedArrayB2.getFloat(4, f6);
                        }
                        d84Var.e = f6;
                        float f7 = d84Var.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = typedArrayB2.getFloat(6, f7);
                        }
                        d84Var.j = f7;
                        float f8 = d84Var.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = typedArrayB2.getFloat(7, f8);
                        }
                        d84Var.k = f8;
                        float f9 = d84Var.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = typedArrayB2.getFloat(5, f9);
                        }
                        d84Var.i = f9;
                        int i8 = d84Var.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = typedArrayB2.getInt(13, i8);
                        }
                        d84Var.c = i8;
                    }
                    typedArrayB2.recycle();
                    e84Var2.b.add(d84Var);
                    if (d84Var.getPathName() != null) {
                        xlVar.put(d84Var.getPathName(), d84Var);
                    }
                    i84Var3.a = i84Var3.a;
                    z2 = false;
                    c = '\b';
                } else {
                    c = '\b';
                    if ("clip-path".equals(name)) {
                        c84 c84Var = new c84();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                            TypedArray typedArrayB3 = t83.B(resources, theme, attributeSet, rd.d);
                            String string4 = typedArrayB3.getString(0);
                            if (string4 != null) {
                                c84Var.b = string4;
                            }
                            String string5 = typedArrayB3.getString(1);
                            if (string5 != null) {
                                c84Var.a = yi1.l(string5);
                            }
                            c84Var.c = !t83.s(xmlPullParser, "fillType") ? 0 : typedArrayB3.getInt(2, 0);
                            typedArrayB3.recycle();
                        }
                        e84Var2.b.add(c84Var);
                        if (c84Var.getPathName() != null) {
                            xlVar.put(c84Var.getPathName(), c84Var);
                        }
                        i84Var3.a = i84Var3.a;
                    } else if ("group".equals(name)) {
                        e84 e84Var3 = new e84();
                        TypedArray typedArrayB4 = t83.B(resources, theme, attributeSet, rd.b);
                        float f10 = e84Var3.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                            f10 = typedArrayB4.getFloat(5, f10);
                        }
                        e84Var3.c = f10;
                        e84Var3.d = typedArrayB4.getFloat(1, e84Var3.d);
                        e84Var3.e = typedArrayB4.getFloat(2, e84Var3.e);
                        float f11 = e84Var3.f;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                            f11 = typedArrayB4.getFloat(3, f11);
                        }
                        e84Var3.f = f11;
                        float f12 = e84Var3.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                            f12 = typedArrayB4.getFloat(4, f12);
                        }
                        e84Var3.g = f12;
                        float f13 = e84Var3.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                            f13 = typedArrayB4.getFloat(6, f13);
                        }
                        e84Var3.h = f13;
                        float f14 = e84Var3.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                            f14 = typedArrayB4.getFloat(7, f14);
                        }
                        e84Var3.i = f14;
                        String string6 = typedArrayB4.getString(0);
                        if (string6 != null) {
                            e84Var3.k = string6;
                        }
                        e84Var3.c();
                        typedArrayB4.recycle();
                        e84Var2.b.add(e84Var3);
                        arrayDeque.push(e84Var3);
                        if (e84Var3.getGroupName() != null) {
                            xlVar.put(e84Var3.getGroupName(), e84Var3);
                        }
                        i84Var3.a = i84Var3.a;
                    }
                }
                i2 = 1;
            } else {
                i = depth;
                c = '\b';
                i2 = 1;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i4 = i2;
            depth = i;
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.c = a(i84Var.c, i84Var.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.isAutoMirrored() : this.b.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        i84 i84Var = this.b;
        if (i84Var == null) {
            return false;
        }
        h84 h84Var = i84Var.b;
        if (h84Var.n == null) {
            h84Var.n = Boolean.valueOf(h84Var.g.a());
        }
        if (h84Var.n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.b.c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.e && super.mutate() == this) {
            i84 i84Var = this.b;
            i84 i84Var2 = new i84();
            i84Var2.c = null;
            i84Var2.d = j;
            if (i84Var != null) {
                i84Var2.a = i84Var.a;
                h84 h84Var = new h84(i84Var.b);
                i84Var2.b = h84Var;
                if (i84Var.b.e != null) {
                    h84Var.e = new Paint(i84Var.b.e);
                }
                if (i84Var.b.d != null) {
                    i84Var2.b.d = new Paint(i84Var.b.d);
                }
                i84Var2.c = i84Var.c;
                i84Var2.d = i84Var.d;
                i84Var2.e = i84Var.e;
            }
            this.b = i84Var2;
            this.e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        i84 i84Var = this.b;
        ColorStateList colorStateList = i84Var.c;
        if (colorStateList == null || (mode = i84Var.d) == null) {
            z = false;
        } else {
            this.c = a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        h84 h84Var = i84Var.b;
        if (h84Var.n == null) {
            h84Var.n = Boolean.valueOf(h84Var.g.a());
        }
        if (h84Var.n.booleanValue()) {
            boolean zB = i84Var.b.g.b(iArr);
            i84Var.k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j2) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j2);
        } else {
            super.scheduleSelf(runnable, j2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.b.b.getRootAlpha() != i) {
            this.b.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.b.e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        i84 i84Var = this.b;
        if (i84Var.c != colorStateList) {
            i84Var.c = colorStateList;
            this.c = a(colorStateList, i84Var.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        i84 i84Var = this.b;
        if (i84Var.d != mode) {
            i84Var.d = mode;
            this.c = a(i84Var.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.a;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public k84(i84 i84Var) {
        this.f = true;
        this.g = new float[9];
        this.h = new Matrix();
        this.i = new Rect();
        this.b = i84Var;
        this.c = a(i84Var.c, i84Var.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
