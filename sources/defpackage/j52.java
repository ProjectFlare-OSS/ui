package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class j52 extends Drawable implements pj3 {
    public static final Paint F;
    public static final i52[] G;
    public xp3 A;
    public final vp3[] B;
    public float[] C;
    public float[] D;
    public g7 E;
    public final wa1 a;
    public h52 b;
    public final gj3[] c;
    public final gj3[] d;
    public final BitSet e;
    public boolean f;
    public boolean g;
    public final Matrix h;
    public final Path i;
    public final Path j;
    public final RectF k;
    public final RectF l;
    public final Region m;
    public final Region n;
    public final Paint o;
    public final Paint p;
    public final li3 q;
    public final te2 r;
    public final qi3 s;
    public PorterDuffColorFilter t;
    public PorterDuffColorFilter u;
    public int v;
    public final RectF w;
    public boolean x;
    public boolean y;
    public oi3 z;

    static {
        Paint paint = new Paint(1);
        F = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        G = new i52[4];
        int i = 0;
        while (true) {
            i52[] i52VarArr = G;
            if (i >= i52VarArr.length) {
                return;
            }
            i52VarArr[i] = new i52(i);
            i++;
        }
    }

    public j52(h52 h52Var) {
        int i = 27;
        this.a = new wa1(i, this);
        this.c = new gj3[4];
        this.d = new gj3[4];
        this.e = new BitSet(8);
        this.h = new Matrix();
        this.i = new Path();
        this.j = new Path();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new Region();
        this.n = new Region();
        Paint paint = new Paint(1);
        this.o = paint;
        Paint paint2 = new Paint(1);
        this.p = paint2;
        this.q = new li3();
        this.s = Looper.getMainLooper().getThread() == Thread.currentThread() ? pi3.a : new qi3();
        this.w = new RectF();
        this.x = true;
        this.y = true;
        this.B = new vp3[4];
        this.b = h52Var;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        C();
        A(getState());
        this.r = new te2(i, this);
    }

    public final boolean A(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.b.c == null || color2 == (colorForState2 = this.b.c.getColorForState(iArr, (color2 = (paint2 = this.o).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.b.d == null || color == (colorForState = this.b.d.getColorForState(iArr, (color = (paint = this.p).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053 A[EDGE_INSN: B:55:0x0053->B:27:0x0053 BREAK  A[LOOP:0: B:18:0x003a->B:23:0x0044]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B(int[] r9, boolean r10) {
        /*
            r8 = this;
            android.graphics.RectF r0 = r8.h()
            h52 r1 = r8.b
            ni3 r1 = r1.a
            boolean r1 = r1.e()
            if (r1 == 0) goto L98
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L16
            goto L98
        L16:
            xp3 r1 = r8.A
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L1e
            r1 = r3
            goto L1f
        L1e:
            r1 = r2
        L1f:
            r10 = r10 | r1
            float[] r1 = r8.C
            r4 = 4
            if (r1 != 0) goto L29
            float[] r1 = new float[r4]
            r8.C = r1
        L29:
            h52 r1 = r8.b
            ni3 r1 = r1.a
            oi3 r9 = r1.b(r9)
            float[] r1 = r8.C
            int r5 = r1.length
            if (r5 > r3) goto L37
            goto L47
        L37:
            r5 = r1[r2]
            r6 = r3
        L3a:
            int r7 = r1.length
            if (r6 >= r7) goto L47
            r7 = r1[r6]
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 == 0) goto L44
            goto L53
        L44:
            int r6 = r6 + 1
            goto L3a
        L47:
            android.graphics.RectF r1 = r8.h()
            boolean r1 = r9.i(r1)
            if (r1 == 0) goto L53
            r1 = r3
            goto L54
        L53:
            r1 = r2
        L54:
            r8.y = r1
            if (r1 != 0) goto L5c
            r8.f = r3
            r8.g = r3
        L5c:
            if (r2 >= r4) goto L93
            qi3 r1 = r8.s
            r1.getClass()
            if (r2 == r3) goto L74
            r1 = 2
            if (r2 == r1) goto L71
            r1 = 3
            if (r2 == r1) goto L6e
            ve0 r1 = r9.f
            goto L76
        L6e:
            ve0 r1 = r9.e
            goto L76
        L71:
            ve0 r1 = r9.h
            goto L76
        L74:
            ve0 r1 = r9.g
        L76:
            float r1 = r1.a(r0)
            if (r10 == 0) goto L80
            float[] r5 = r8.C
            r5[r2] = r1
        L80:
            vp3[] r5 = r8.B
            r6 = r5[r2]
            if (r6 == 0) goto L90
            r6.a(r1)
            if (r10 == 0) goto L90
            r1 = r5[r2]
            r1.f()
        L90:
            int r2 = r2 + 1
            goto L5c
        L93:
            if (r10 == 0) goto L98
            r8.invalidateSelf()
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j52.B(int[], boolean):void");
    }

    public final boolean C() {
        PorterDuffColorFilter porterDuffColorFilter = this.t;
        PorterDuffColorFilter porterDuffColorFilter2 = this.u;
        h52 h52Var = this.b;
        this.t = c(h52Var.f, h52Var.g, this.o, true);
        h52 h52Var2 = this.b;
        this.u = c(h52Var2.e, h52Var2.g, this.p, false);
        this.b.getClass();
        return (Objects.equals(porterDuffColorFilter, this.t) && Objects.equals(porterDuffColorFilter2, this.u)) ? false : true;
    }

    public final void D() {
        h52 h52Var = this.b;
        float f = h52Var.n + 0.0f;
        h52Var.p = (int) Math.ceil(0.75f * f);
        this.b.q = (int) Math.ceil(f * 0.25f);
        C();
        if (m() || !p()) {
            invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    public void a() {
        invalidateSelf();
    }

    public final void b(RectF rectF, Path path) {
        this.s.a(this.b.a.d(), this.C, this.b.j, rectF, this.r, path);
        if (this.b.i != 1.0f) {
            Matrix matrix = this.h;
            matrix.reset();
            float f = this.b.i;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.w, true);
    }

    public final PorterDuffColorFilter c(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        if (colorStateList != null && mode != null) {
            int colorForState = colorStateList.getColorForState(getState(), 0);
            if (z) {
                colorForState = d(colorForState);
            }
            this.v = colorForState;
            return new PorterDuffColorFilter(colorForState, mode);
        }
        if (!z) {
            return null;
        }
        int color = paint.getColor();
        int iD = d(color);
        this.v = iD;
        if (iD != color) {
            return new PorterDuffColorFilter(iD, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    public final int d(int i) {
        h52 h52Var = this.b;
        float f = h52Var.n + 0.0f + h52Var.m;
        qu0 qu0Var = h52Var.b;
        return qu0Var != null ? qu0Var.a(i, f) : i;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint;
        PorterDuffColorFilter porterDuffColorFilter = this.t;
        Paint paint2 = this.o;
        paint2.setColorFilter(porterDuffColorFilter);
        int alpha = paint2.getAlpha();
        int i = this.b.l;
        paint2.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.u;
        Paint paint3 = this.p;
        paint3.setColorFilter(porterDuffColorFilter2);
        paint3.setStrokeWidth(this.b.k);
        int alpha2 = paint3.getAlpha();
        int i2 = this.b.l;
        paint3.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        boolean z = m() || !p();
        Paint.Style style = this.b.r;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            boolean z2 = this.f;
            paint = paint2;
            Path path = this.i;
            if (z2) {
                if (z) {
                    b(h(), path);
                }
                this.f = false;
            }
            if (m()) {
                canvas.save();
                canvas.translate((int) (((double) this.b.q) * Math.sin(Math.toRadians(0.0d))), (int) (Math.cos(Math.toRadians(0.0d)) * ((double) this.b.q)));
                if (this.x) {
                    Rect bounds = getBounds();
                    RectF rectF = this.w;
                    int iWidth = (int) (rectF.width() - bounds.width());
                    int iHeight = (int) (rectF.height() - bounds.height());
                    if (iWidth < 0 || iHeight < 0) {
                        ms1.n(s82.v(iWidth, iHeight, "Invalid shadow bounds. Check that the treatments result in a valid path. extra width: ", " extra height: ", " path bounds: "), rectF);
                        return;
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.b.p * 2) + ((int) rectF.width()) + iWidth, (this.b.p * 2) + ((int) rectF.height()) + iHeight, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                    int i3 = bounds.left;
                    int i4 = this.b.p;
                    float f = (i3 - i4) - iWidth;
                    float f2 = (bounds.top - i4) - iHeight;
                    canvas2.translate(-f, -f2);
                    e(canvas2);
                    canvas.drawBitmap(bitmapCreateBitmap, f, f2, (Paint) null);
                    bitmapCreateBitmap.recycle();
                    canvas.restore();
                } else {
                    e(canvas);
                    canvas.restore();
                }
            }
            f(canvas, paint, path, this.b.a.d(), this.C, h());
        } else {
            paint = paint2;
        }
        if (n()) {
            if (this.g) {
                oi3 oi3VarJ = j();
                j5 j5VarJ = oi3VarJ.j();
                ve0 ve0Var = oi3VarJ.e;
                wa1 wa1Var = this.a;
                j5VarJ.e = wa1Var.g(ve0Var);
                j5VarJ.f = wa1Var.g(oi3VarJ.f);
                j5VarJ.h = wa1Var.g(oi3VarJ.h);
                j5VarJ.g = wa1Var.g(oi3VarJ.g);
                this.z = j5VarJ.a();
                float[] fArr = this.C;
                if (fArr != null) {
                    if (this.D == null) {
                        this.D = new float[fArr.length];
                    }
                    float fK = k();
                    int i5 = 0;
                    while (true) {
                        float[] fArr2 = this.C;
                        if (i5 >= fArr2.length) {
                            break;
                        }
                        this.D[i5] = Math.max(0.0f, fArr2[i5] - fK);
                        i5++;
                    }
                } else {
                    this.D = null;
                }
                if (z) {
                    oi3 oi3Var = this.z;
                    float[] fArr3 = this.D;
                    float f3 = this.b.j;
                    RectF rectFH = h();
                    RectF rectF2 = this.l;
                    rectF2.set(rectFH);
                    float fK2 = k();
                    rectF2.inset(fK2, fK2);
                    this.s.a(oi3Var, fArr3, f3, rectF2, null, this.j);
                }
                this.g = false;
            }
            g(canvas);
        }
        paint.setAlpha(alpha);
        paint3.setAlpha(alpha2);
    }

    public final void e(Canvas canvas) {
        if (this.e.cardinality() > 0) {
            Log.w("j52", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i = this.b.q;
        Path path = this.i;
        li3 li3Var = this.q;
        if (i != 0) {
            canvas.drawPath(path, (Paint) li3Var.d);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            gj3 gj3Var = this.c[i2];
            int i3 = this.b.p;
            Matrix matrix = gj3.b;
            gj3Var.a(matrix, li3Var, i3, canvas);
            this.d[i2].a(matrix, li3Var, this.b.p, canvas);
        }
        if (this.x) {
            int iSin = (int) (Math.sin(Math.toRadians(0.0d)) * ((double) this.b.q));
            int iCos = (int) (Math.cos(Math.toRadians(0.0d)) * ((double) this.b.q));
            canvas.translate(-iSin, -iCos);
            canvas.drawPath(path, F);
            canvas.translate(iSin, iCos);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(android.graphics.Canvas r1, android.graphics.Paint r2, android.graphics.Path r3, defpackage.oi3 r4, float[] r5, android.graphics.RectF r6) {
        /*
            r0 = this;
            if (r5 != 0) goto Lf
            boolean r5 = r4.i(r6)
            if (r5 == 0) goto L17
            ve0 r4 = r4.e
            float r4 = r4.a(r6)
            goto L19
        Lf:
            boolean r4 = r0.y
            if (r4 == 0) goto L17
            r4 = 0
            r4 = r5[r4]
            goto L19
        L17:
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
        L19:
            r5 = 0
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 < 0) goto L27
            h52 r0 = r0.b
            float r0 = r0.j
            float r4 = r4 * r0
            r1.drawRoundRect(r6, r4, r4, r2)
            return
        L27:
            r1.drawPath(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j52.f(android.graphics.Canvas, android.graphics.Paint, android.graphics.Path, oi3, float[], android.graphics.RectF):void");
    }

    public void g(Canvas canvas) {
        oi3 oi3Var = this.z;
        float[] fArr = this.D;
        RectF rectFH = h();
        RectF rectF = this.l;
        rectF.set(rectFH);
        float fK = k();
        rectF.inset(fK, fK);
        f(canvas, this.p, this.j, oi3Var, fArr, rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.b.l;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void getOutline(android.graphics.Outline r5) {
        /*
            r4 = this;
            h52 r0 = r4.b
            int r0 = r0.o
            r1 = 2
            if (r0 != r1) goto L8
            goto L12
        L8:
            android.graphics.RectF r0 = r4.h()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L13
        L12:
            return
        L13:
            h52 r1 = r4.b
            ni3 r1 = r1.a
            oi3 r1 = r1.d()
            float[] r2 = r4.C
            r3 = 0
            if (r2 != 0) goto L2d
            boolean r2 = r1.i(r0)
            if (r2 == 0) goto L34
            ve0 r1 = r1.e
            float r1 = r1.a(r0)
            goto L36
        L2d:
            boolean r1 = r4.y
            if (r1 == 0) goto L34
            r1 = r2[r3]
            goto L36
        L34:
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
        L36:
            r2 = 0
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L48
            android.graphics.Rect r0 = r4.getBounds()
            h52 r4 = r4.b
            float r4 = r4.j
            float r1 = r1 * r4
            r5.setRoundRect(r0, r1)
            return
        L48:
            boolean r1 = r4.f
            android.graphics.Path r2 = r4.i
            if (r1 == 0) goto L53
            r4.b(r0, r2)
            r4.f = r3
        L53:
            defpackage.q74.U(r5, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j52.getOutline(android.graphics.Outline):void");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.b.h;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.m;
        region.set(bounds);
        RectF rectFH = h();
        Path path = this.i;
        b(rectFH, path);
        Region region2 = this.n;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final RectF h() {
        Rect bounds = getBounds();
        RectF rectF = this.k;
        rectF.set(bounds);
        return rectF;
    }

    public final float i() {
        float[] fArr = this.C;
        if (fArr != null) {
            return (((fArr[3] + fArr[2]) - fArr[1]) - fArr[0]) / 2.0f;
        }
        RectF rectFH = h();
        oi3 oi3VarJ = j();
        qi3 qi3Var = this.s;
        qi3Var.getClass();
        float fA = oi3VarJ.e.a(rectFH);
        oi3 oi3VarJ2 = j();
        qi3Var.getClass();
        float fA2 = oi3VarJ2.h.a(rectFH) + fA;
        oi3 oi3VarJ3 = j();
        qi3Var.getClass();
        float fA3 = fA2 - oi3VarJ3.g.a(rectFH);
        oi3 oi3VarJ4 = j();
        qi3Var.getClass();
        return (fA3 - oi3VarJ4.f.a(rectFH)) / 2.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f = true;
        this.g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.b.f;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.b.e;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.b.d;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.b.c;
        return (colorStateList4 != null && colorStateList4.isStateful()) || this.b.a.e();
    }

    public final oi3 j() {
        return this.b.a.d();
    }

    public final float k() {
        if (n()) {
            return this.p.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    public final float l() {
        float[] fArr = this.C;
        return fArr != null ? fArr[3] : this.b.a.d().e.a(h());
    }

    public final boolean m() {
        h52 h52Var = this.b;
        int i = h52Var.o;
        if (i == 1 || h52Var.p <= 0) {
            return false;
        }
        return i == 2 || !(p() || this.i.isConvex() || Build.VERSION.SDK_INT >= 29);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.b = new h52(this.b);
        return this;
    }

    public final boolean n() {
        Paint.Style style = this.b.r;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.p.getStrokeWidth() > 0.0f;
    }

    public final void o(Context context) {
        this.b.b = new qu0(context);
        D();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f = true;
        this.g = true;
        super.onBoundsChange(rect);
        if (!this.b.a.e() || rect.isEmpty()) {
            return;
        }
        B(getState(), true);
    }

    @Override // android.graphics.drawable.Drawable, defpackage.ay3
    public boolean onStateChange(int[] iArr) {
        if (this.b.a.e()) {
            B(iArr, false);
        }
        boolean z = A(iArr) || C();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public final boolean p() {
        if (this.b.a.b(getState()).i(h())) {
            return this.C == null || this.y;
        }
        return false;
    }

    public final void q(xp3 xp3Var) {
        if (this.A == xp3Var) {
            return;
        }
        this.A = xp3Var;
        int i = 0;
        while (true) {
            vp3[] vp3VarArr = this.B;
            if (i >= vp3VarArr.length) {
                B(getState(), true);
                invalidateSelf();
                return;
            }
            if (vp3VarArr[i] == null) {
                vp3VarArr[i] = new vp3(this, G[i]);
            }
            vp3 vp3Var = vp3VarArr[i];
            xp3 xp3Var2 = new xp3();
            xp3Var2.a((float) xp3Var.b);
            double d = xp3Var.a;
            xp3Var2.b((float) (d * d));
            vp3Var.k = xp3Var2;
            i++;
        }
    }

    public final void r(float f) {
        h52 h52Var = this.b;
        if (h52Var.n != f) {
            h52Var.n = f;
            D();
        }
    }

    public final void s(ColorStateList colorStateList) {
        h52 h52Var = this.b;
        if (h52Var.c != colorStateList) {
            h52Var.c = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        h52 h52Var = this.b;
        if (h52Var.l != i) {
            h52Var.l = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.b.getClass();
        super.invalidateSelf();
    }

    @Override // defpackage.pj3
    public final void setShapeAppearanceModel(oi3 oi3Var) {
        this.b.a = oi3Var;
        this.C = null;
        this.D = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.b.f = colorStateList;
        C();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        h52 h52Var = this.b;
        if (h52Var.g != mode) {
            h52Var.g = mode;
            C();
            super.invalidateSelf();
        }
    }

    public final void t(float f) {
        h52 h52Var = this.b;
        if (h52Var.j != f) {
            h52Var.j = f;
            this.f = true;
            this.g = true;
            invalidateSelf();
        }
    }

    public final void u() {
        this.q.a(-12303292);
        this.b.getClass();
        super.invalidateSelf();
    }

    public final void v() {
        h52 h52Var = this.b;
        if (h52Var.o != 2) {
            h52Var.o = 2;
            super.invalidateSelf();
        }
    }

    public final void w(ni3 ni3Var) {
        if (ni3Var instanceof oi3) {
            setShapeAppearanceModel((oi3) ni3Var);
            return;
        }
        cr3 cr3Var = (cr3) ni3Var;
        h52 h52Var = this.b;
        if (h52Var.a != cr3Var) {
            h52Var.a = cr3Var;
            B(getState(), true);
            invalidateSelf();
        }
    }

    public final void x(ColorStateList colorStateList) {
        h52 h52Var = this.b;
        if (h52Var.d != colorStateList) {
            h52Var.d = colorStateList;
            onStateChange(getState());
        }
    }

    public final void y(ColorStateList colorStateList) {
        this.b.e = colorStateList;
        C();
        super.invalidateSelf();
    }

    public final void z(float f) {
        this.b.k = f;
        invalidateSelf();
    }

    public j52(Context context, AttributeSet attributeSet, int i, int i2) {
        this(oi3.g(context, attributeSet, i, i2).a());
    }

    public j52(oi3 oi3Var) {
        this(new h52(oi3Var));
    }

    public j52(ni3 ni3Var) {
        this(new h52(ni3Var));
    }

    public j52() {
        this(new oi3());
    }
}
