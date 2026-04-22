package com.tombayley.volumepanel.service.ui.multiwave;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.ViewGroup;
import defpackage.d55;
import defpackage.e43;
import defpackage.fb2;
import defpackage.gb2;
import defpackage.hb2;
import defpackage.ib2;
import defpackage.jb2;
import defpackage.l03;
import defpackage.ll0;
import defpackage.nm4;
import defpackage.pc4;
import defpackage.pl0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class MultiWaveHeader extends ViewGroup {
    public final float A;
    public final float B;
    public final float C;
    public final float D;
    public final float E;
    public final float F;
    public final float G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public Path N;
    public hb2 O;
    public final Paint P;
    public final Paint Q;
    public final Paint R;
    public final Paint S;
    public final Paint T;
    public final Matrix U;
    public final ArrayList V;
    public int W;
    public final int a;
    public int a0;
    public final int b;
    public boolean b0;
    public final float c;
    public boolean c0;
    public final float d;
    public float d0;
    public final float e;
    public float e0;
    public final int f;
    public float f0;
    public final int g;
    public float g0;
    public final long h;
    public long h0;
    public final int i;
    public int i0;
    public final float j;
    public int j0;
    public final float k;
    public float k0;
    public final int l;
    public int l0;
    public final float m;
    public int[] m0;
    public final float n;
    public int[] n0;
    public final float o;
    public final RectF o0;
    public final float p;
    public final Path p0;
    public final float q;
    public float q0;
    public final int r;
    public final ArrayList r0;
    public final int s;
    public final ArrayList s0;
    public final float t;
    public final ArrayList t0;
    public final float u;
    public final ArrayList u0;
    public final float v;
    public long v0;
    public final float w;
    public final Random w0;
    public final float x;
    public final int x0;
    public final int y;
    public boolean y0;
    public final int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiWaveHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.a = 8;
        this.b = d55.o(context, 6);
        this.c = d55.o(context, 10);
        this.d = d55.o(context, 1);
        this.e = d55.o(context, 2);
        this.f = 40;
        this.g = 100;
        this.h = 1000L;
        this.i = 2000;
        this.j = 800.0f;
        this.k = d55.o(context, 400);
        this.l = 15;
        this.m = d55.o(context, 600);
        this.n = d55.o(context, 160);
        this.o = d55.o(context, 250);
        Float fValueOf = Float.valueOf(0.8f);
        this.p = d55.o(context, fValueOf);
        this.q = 2.0f;
        this.r = 120;
        this.s = 10;
        this.t = d55.o(context, 600);
        this.u = d55.o(context, 160);
        this.v = d55.o(context, 300);
        this.w = d55.o(context, fValueOf);
        this.x = 1.9f;
        this.y = 120;
        this.z = 10;
        this.A = d55.o(context, Float.valueOf(0.7f));
        this.B = 0.6f;
        this.C = 1.3f;
        this.D = d55.o(context, Float.valueOf(0.6f));
        this.E = 0.7f;
        this.F = 1.5f;
        Float fValueOf2 = Float.valueOf(1.0f);
        this.G = d55.o(context, fValueOf2);
        this.H = 4;
        this.I = 20;
        this.J = 30;
        this.K = 70;
        this.L = 40;
        this.M = 100;
        d55.o(context, fValueOf2);
        this.O = hb2.a;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        this.P = paint;
        Paint paint2 = new Paint();
        paint2.setColor(-1);
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        paint2.setAntiAlias(true);
        this.Q = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(-1);
        paint3.setStyle(style);
        paint3.setAntiAlias(true);
        this.R = paint3;
        Paint paint4 = new Paint();
        paint4.setColor(-16776961);
        paint4.setStyle(style);
        paint4.setAntiAlias(true);
        this.S = paint4;
        Paint paint5 = new Paint();
        paint5.setColor(-1);
        paint5.setStyle(style);
        paint5.setAntiAlias(true);
        this.T = paint5;
        this.U = new Matrix();
        this.V = new ArrayList();
        this.k0 = -1.0f;
        this.l0 = Integer.MIN_VALUE;
        int[] iArr = new int[2];
        for (int i2 = 0; i2 < 2; i2++) {
            iArr[i2] = 0;
        }
        this.n0 = iArr;
        this.o0 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.p0 = new Path();
        this.r0 = new ArrayList();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new ArrayList();
        this.w0 = new Random();
        int iO = d55.o(context, 3);
        this.x0 = iO < 1 ? 1 : iO;
        this.y0 = true;
        this.P.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l03.d);
        typedArrayObtainStyledAttributes.getClass();
        this.W = typedArrayObtainStyledAttributes.getDimensionPixelOffset(10, d55.o(context, 50));
        this.e0 = typedArrayObtainStyledAttributes.getFloat(1, 0.45f);
        this.d0 = typedArrayObtainStyledAttributes.getFloat(9, 1.0f);
        this.a0 = typedArrayObtainStyledAttributes.getInt(4, 45);
        this.b0 = typedArrayObtainStyledAttributes.getBoolean(5, true);
        this.c0 = typedArrayObtainStyledAttributes.getBoolean(3, false);
        hb2[] hb2VarArrValues = hb2.values();
        hb2 hb2Var = this.O;
        hb2Var.getClass();
        this.O = hb2VarArrValues[typedArrayObtainStyledAttributes.getInt(7, hb2Var.ordinal())];
        float f = typedArrayObtainStyledAttributes.getFloat(6, 1.0f);
        this.g0 = f;
        this.f0 = f;
        if (typedArrayObtainStyledAttributes.hasValue(11)) {
            setTag(typedArrayObtainStyledAttributes.getString(11));
        } else if (getTag() == null) {
            setTag("70,25,1.4,1.4,-26\n100,5,1.4,1.2,15\n420,0,1.15,1,-10\n520,10,1.7,1.5,20\n220,0,1,1,-15");
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a(int i, int i2) {
        if (i == this.i0 && i2 == this.j0 && this.g0 == this.k0 && this.a0 == this.l0 && Arrays.equals(this.n0, this.m0)) {
            return;
        }
        this.i0 = i;
        this.j0 = i2;
        this.k0 = this.g0;
        this.l0 = this.a0;
        int[] iArr = this.n0;
        this.m0 = Arrays.copyOf(iArr, iArr.length);
        double d = i;
        double d2 = ((double) i2) * ((double) this.g0);
        double dSqrt = Math.sqrt((d2 * d2) + (d * d)) / 2.0d;
        double dSin = Math.sin((((double) this.a0) * 6.283185307179586d) / 360.0d) * dSqrt;
        double dCos = Math.cos((((double) this.a0) * 6.283185307179586d) / 360.0d) * dSqrt;
        double d3 = d / 2.0d;
        double d4 = d2 / 2.0d;
        this.P.setShader(new LinearGradient((float) (d3 - dCos), (float) (d4 - dSin), (float) (d3 + dCos), (float) (d4 + dSin), this.n0, (float[]) null, Shader.TileMode.CLAMP));
    }

    public final void b() {
        hb2 hb2Var;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0 || (hb2Var = this.O) == null || hb2Var == hb2.a) {
            this.N = null;
            return;
        }
        this.N = new Path();
        hb2 hb2Var2 = this.O;
        int i = hb2Var2 == null ? -1 : jb2.a[hb2Var2.ordinal()];
        if (i == 1) {
            Path path = this.N;
            path.getClass();
            path.addRoundRect(new RectF(0.0f, 0.0f, width, height), 0.0f, 0.0f, Path.Direction.CW);
        } else {
            if (i != 2) {
                return;
            }
            Path path2 = this.N;
            path2.getClass();
            path2.addOval(new RectF(0.0f, 0.0f, width, height), Path.Direction.CW);
        }
    }

    public final void c() {
        ArrayList arrayList = this.V;
        arrayList.clear();
        if (!(getTag() instanceof String)) {
            Context context = getContext();
            int iF = nm4.f(context, 50, context);
            Context context2 = getContext();
            int iF2 = nm4.f(context2, 0, context2);
            Context context3 = getContext();
            arrayList.add(new pc4(iF, iF2, nm4.f(context3, 5, context3), 1.7f, 2.0f, this.W / 2, this.x0));
            return;
        }
        String[] strArr = (String[]) new e43("\\s+").b(0, getTag().toString()).toArray(new String[0]);
        if ("-1".equals(getTag())) {
            strArr = (String[]) new e43("\\s+").b(0, "70,25,1.4,1.4,-26\n100,5,1.4,1.2,15\n420,0,1.15,1,-10\n520,10,1.7,1.5,20\n220,0,1,1,-15").toArray(new String[0]);
        } else if ("-2".equals(getTag())) {
            strArr = (String[]) new e43("\\s+").b(0, "0,0,1,0.5,90\n90,0,1,0.5,90").toArray(new String[0]);
        }
        for (String str : strArr) {
            String[] strArr2 = (String[]) new e43("\\s*,\\s*").b(0, str).toArray(new String[0]);
            if (strArr2.length == 5) {
                Context context4 = getContext();
                context4.getClass();
                int iO = d55.o(context4, Float.valueOf(Float.parseFloat(strArr2[0])));
                Context context5 = getContext();
                context5.getClass();
                int iO2 = d55.o(context5, Float.valueOf(Float.parseFloat(strArr2[1])));
                Context context6 = getContext();
                context6.getClass();
                arrayList.add(new pc4(iO, iO2, d55.o(context6, Float.valueOf(Float.parseFloat(strArr2[4]))), Float.parseFloat(strArr2[2]), Float.parseFloat(strArr2[3]), this.W / 2, this.x0));
            }
        }
    }

    public final void d(int i, int i2) {
        Iterator it = this.V.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            pc4 pc4Var = (pc4) next;
            int i3 = this.W / 2;
            boolean z = this.c0;
            float f = this.g0;
            pc4Var.c = i3;
            int i4 = (int) (2.0f * pc4Var.a * i);
            pc4Var.f = i4;
            pc4Var.e = pc4Var.a(f, i4, i2, z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        long j;
        int i;
        float f;
        float fNextFloat;
        float f2;
        int iNextInt;
        int i2;
        float f3;
        int i3;
        canvas.getClass();
        int iSave = canvas.save();
        canvas.clipPath(this.p0);
        super.dispatchDraw(canvas);
        if (this.V.size() > 0) {
            int height = getHeight();
            int width = getWidth();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = this.h0;
            long j3 = 0;
            long j4 = j2 > 0 ? jCurrentTimeMillis - j2 : 0L;
            if (this.N != null) {
                canvas.save();
                Path path = this.N;
                path.getClass();
                canvas.clipPath(path);
            }
            float f4 = 1.0f;
            float f5 = height;
            float f6 = (1.0f - this.g0) * f5;
            Iterator it = this.V.iterator();
            it.getClass();
            int i4 = 0;
            while (true) {
                long j5 = j3;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                next.getClass();
                float f7 = f4;
                pc4 pc4Var = (pc4) next;
                this.U.reset();
                canvas.save();
                if (this.b0) {
                    i3 = 255;
                    if (this.h0 > j5) {
                        float f8 = pc4Var.i;
                        if (f8 != 0.0f) {
                            f3 = f5;
                            float f9 = pc4Var.g - (((this.d0 * f8) * j4) / 1000.0f);
                            if ((-f8) > 0.0f) {
                                f9 %= pc4Var.f / 2.0f;
                            } else {
                                while (f9 < 0.0f) {
                                    f9 += pc4Var.f / 2.0f;
                                }
                            }
                            pc4Var.g = f9;
                            this.U.setTranslate(f9, f6);
                            canvas.translate(-f9, (-pc4Var.h) - f6);
                            this.P.getShader().setLocalMatrix(this.U);
                            i4++;
                            this.P.setAlpha((int) ((i3 / i4) * this.e0));
                            canvas.drawPath(pc4Var.e, this.P);
                            canvas.restore();
                            j3 = j5;
                            f4 = f7;
                            f5 = f3;
                        }
                    }
                    f3 = f5;
                } else {
                    f3 = f5;
                    i3 = 255;
                }
                this.U.setTranslate(pc4Var.g, f6);
                canvas.translate(-pc4Var.g, (-pc4Var.h) - f6);
                this.P.getShader().setLocalMatrix(this.U);
                i4++;
                this.P.setAlpha((int) ((i3 / i4) * this.e0));
                canvas.drawPath(pc4Var.e, this.P);
                canvas.restore();
                j3 = j5;
                f4 = f7;
                f5 = f3;
            }
            float f10 = f5;
            float f11 = f4;
            float f12 = 0.0f;
            int i5 = 255;
            if (this.b0 && this.y0) {
                ArrayList arrayList = this.u0;
                Random random = this.w0;
                if (this.g0 < 0.01f) {
                    arrayList.clear();
                } else {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (jCurrentTimeMillis2 - this.v0 <= 500 || arrayList.size() >= this.z) {
                        j = jCurrentTimeMillis2;
                    } else {
                        boolean z = random.nextFloat() < 0.3f;
                        if (z) {
                            f = this.D;
                            fNextFloat = random.nextFloat() * this.F;
                            f2 = this.E;
                        } else {
                            f = this.A;
                            fNextFloat = random.nextFloat() * this.C;
                            f2 = this.B;
                        }
                        float f13 = (fNextFloat + f2) * f;
                        float fNextFloat2 = random.nextFloat() * width;
                        float f14 = (-random.nextFloat()) * 20.0f;
                        float fNextInt = this.G * (random.nextInt(this.I) + this.H);
                        if (z) {
                            iNextInt = random.nextInt(this.M);
                            i2 = this.L;
                        } else {
                            iNextInt = random.nextInt(this.K);
                            i2 = this.J;
                        }
                        int i6 = iNextInt + i2;
                        random.nextFloat();
                        fb2 fb2Var = new fb2(fNextFloat2, f14, f13, fNextInt, i6, (random.nextFloat() * 0.005f) + 0.002f, jCurrentTimeMillis2, z);
                        j = jCurrentTimeMillis2;
                        arrayList.add(fb2Var);
                        this.v0 = j;
                    }
                    Iterator it2 = arrayList.iterator();
                    float f15 = this.g0 * f10;
                    while (it2.hasNext()) {
                        fb2 fb2Var2 = (fb2) it2.next();
                        long j6 = j - fb2Var2.g;
                        Iterator it3 = it2;
                        fb2Var2.b = ((j4 * fb2Var2.d) / 1000.0f) + fb2Var2.b;
                        long j7 = j;
                        float fSin = (((float) Math.sin(j6 * ((double) fb2Var2.f))) * 0.6f) + fb2Var2.a;
                        fb2Var2.a = fSin;
                        float f16 = fb2Var2.b;
                        if (f16 > f15) {
                            if (!fb2Var2.h || (i = fb2Var2.e) <= 0) {
                                it3.remove();
                            } else {
                                fb2Var2.b = f15;
                                int i7 = i - ((int) (j4 / 5));
                                fb2Var2.e = i7;
                                if (i7 <= 0) {
                                    it3.remove();
                                }
                            }
                        } else if (f16 > f10 + 50.0f || fSin < -50.0f || fSin > width + 50) {
                            it3.remove();
                        }
                        it2 = it3;
                        j = j7;
                    }
                }
            }
            if (this.y0) {
                ArrayList arrayList2 = this.u0;
                int size = arrayList2.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList2.get(i8);
                    i8++;
                    fb2 fb2Var3 = (fb2) obj;
                    this.Q.setAlpha(fb2Var3.e);
                    canvas.drawCircle(fb2Var3.a, fb2Var3.b, fb2Var3.c, this.Q);
                }
            }
            if (this.b0 && this.y0) {
                ArrayList arrayList3 = this.t0;
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                Random random2 = this.w0;
                if (random2.nextFloat() < 0.1f && arrayList3.size() < this.a) {
                    float f17 = this.g0;
                    if (f17 > 0.05f) {
                        arrayList3.add(new gb2(random2.nextFloat() * width, ((f17 * f10) - this.b) - ((random2.nextFloat() - 0.5f) * this.c), random2.nextInt(this.g) + this.f, this.h + ((long) random2.nextInt(this.i)), jCurrentTimeMillis3));
                    }
                }
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    gb2 gb2Var = (gb2) it4.next();
                    long j8 = jCurrentTimeMillis3 - gb2Var.g;
                    boolean z2 = gb2Var.e;
                    int i9 = gb2Var.c;
                    if (z2) {
                        int i10 = i9 + ((int) (j4 / 2));
                        gb2Var.c = i10;
                        int i11 = gb2Var.d;
                        if (i10 >= i11) {
                            gb2Var.c = i11;
                            gb2Var.e = false;
                        }
                    } else {
                        gb2Var.c = i9 - ((int) (j4 / 4));
                    }
                    gb2Var.a = ((this.e * j4) / 1000.0f) + gb2Var.a;
                    if (gb2Var.c <= 0 || j8 > gb2Var.f) {
                        it4.remove();
                    }
                }
            }
            if (this.y0) {
                ArrayList arrayList4 = this.t0;
                int size2 = arrayList4.size();
                int i12 = 0;
                while (i12 < size2) {
                    Object obj2 = arrayList4.get(i12);
                    i12++;
                    gb2 gb2Var2 = (gb2) obj2;
                    this.T.setAlpha(gb2Var2.c);
                    canvas.drawCircle(gb2Var2.a, gb2Var2.b, this.d, this.T);
                }
            }
            if (this.b0 && this.y0) {
                float f18 = this.j;
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                Iterator it5 = this.r0.iterator();
                getProgress();
                getHeight();
                while (it5.hasNext()) {
                    ib2 ib2Var = (ib2) it5.next();
                    float f19 = j4;
                    ib2Var.a = ((ib2Var.c * f19) / 1000.0f) + ib2Var.a;
                    float f20 = ib2Var.b;
                    float f21 = ib2Var.d;
                    ib2Var.b = ((f21 * f19) / 1000.0f) + f20;
                    ib2Var.d = ((this.m * f19) / 1000.0f) + f21;
                    float f22 = f18;
                    float f23 = jCurrentTimeMillis4 - ib2Var.h;
                    ib2Var.f = ll0.o((int) ((f11 - (f23 / f22)) * ib2Var.g), 0, i5);
                    float f24 = ib2Var.d;
                    ib2Var.j = ll0.n(((float) Math.sqrt((f24 * f24) + (r14 * r14))) / this.k, f12, 1.5f) + f11;
                    if (f23 > f22 || ib2Var.f <= 0) {
                        it5.remove();
                    }
                    f18 = f22;
                    f12 = 0.0f;
                    i5 = 255;
                }
            }
            float f25 = 90.0f;
            if (this.y0) {
                ArrayList arrayList5 = this.r0;
                int size3 = arrayList5.size();
                int i13 = 0;
                while (i13 < size3) {
                    Object obj3 = arrayList5.get(i13);
                    i13++;
                    ib2 ib2Var2 = (ib2) obj3;
                    this.R.setAlpha(ib2Var2.f);
                    canvas.save();
                    canvas.translate(ib2Var2.a, ib2Var2.b);
                    canvas.rotate(((float) Math.toDegrees((float) Math.atan2(ib2Var2.d, ib2Var2.c))) + 90.0f);
                    canvas.scale(f11, ib2Var2.j);
                    canvas.drawCircle(0.0f, 0.0f, ib2Var2.e, this.R);
                    canvas.restore();
                    f11 = 1.0f;
                }
            }
            if (this.b0 && this.y0) {
                float f26 = this.k;
                float f27 = this.j;
                long jCurrentTimeMillis5 = System.currentTimeMillis();
                Iterator it6 = this.s0.iterator();
                getProgress();
                getHeight();
                while (it6.hasNext()) {
                    ib2 ib2Var3 = (ib2) it6.next();
                    float f28 = f25;
                    float f29 = j4;
                    ib2Var3.a = ((ib2Var3.c * f29) / 1000.0f) + ib2Var3.a;
                    float f30 = ib2Var3.b;
                    float f31 = f26;
                    float f32 = ib2Var3.d;
                    ib2Var3.b = ((f32 * f29) / 1000.0f) + f30;
                    ib2Var3.d = f32 - ((this.t * f29) / 1000.0f);
                    float f33 = jCurrentTimeMillis5 - ib2Var3.h;
                    ib2Var3.f = ll0.o((int) ((1.0f - (f33 / f27)) * ib2Var3.g), 0, 255);
                    float f34 = ib2Var3.d;
                    float fSqrt = ((float) Math.sqrt((f34 * f34) + (r15 * r15))) / f31;
                    ib2Var3.i = ll0.n(fSqrt, 0.0f, 1.5f) + 1.0f;
                    ib2Var3.j = ll0.n(fSqrt, 0.0f, 1.5f) + 1.0f;
                    if (f33 > f27 || ib2Var3.f <= 0) {
                        it6.remove();
                    }
                    f25 = f28;
                    f26 = f31;
                }
            }
            float f35 = f25;
            if (this.y0) {
                ArrayList arrayList6 = this.s0;
                int size4 = arrayList6.size();
                int i14 = 0;
                while (i14 < size4) {
                    Object obj4 = arrayList6.get(i14);
                    i14++;
                    ib2 ib2Var4 = (ib2) obj4;
                    this.S.setAlpha(ib2Var4.f);
                    canvas.save();
                    canvas.translate(ib2Var4.a, ib2Var4.b);
                    canvas.rotate(((float) Math.toDegrees((float) Math.atan2(ib2Var4.d, ib2Var4.c))) + f35);
                    canvas.scale(ib2Var4.i, ib2Var4.j);
                    canvas.drawCircle(0.0f, 0.0f, ib2Var4.e, this.S);
                    canvas.restore();
                }
            }
            if (this.b0) {
                this.h0 = jCurrentTimeMillis;
            }
            if (this.N != null) {
                canvas.restore();
            }
            if (this.b0) {
                postInvalidateOnAnimation();
            }
        }
        canvas.restoreToCount(iSave);
    }

    public final float getColorAlpha() {
        return this.e0;
    }

    public final float getCornerRadius() {
        return this.q0;
    }

    public final int getGradientAngle() {
        return this.a0;
    }

    public final boolean getParticleEffectsEnabled() {
        return this.y0;
    }

    public final float getProgress() {
        return this.f0;
    }

    public final hb2 getShape() {
        return this.O;
    }

    public final float getVelocity() {
        return this.d0;
    }

    public final int getWaveHeight() {
        return this.W;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.V.isEmpty()) {
            c();
            d(i3 - i, i4 - i2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b();
        d(i, i2);
        a(i, i2);
        RectF rectF = this.o0;
        rectF.right = i;
        rectF.bottom = i2;
        Path path = this.p0;
        path.reset();
        float f = this.q0;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        invalidate();
    }

    public final void setColor(int i) {
        int[] iArr = new int[2];
        for (int i2 = 0; i2 < 2; i2++) {
            iArr[i2] = i;
        }
        setColors(iArr);
    }

    public final void setColorAlpha(float f) {
        this.e0 = f;
        if (this.V.isEmpty()) {
            return;
        }
        a(getWidth(), getHeight());
    }

    public final void setColors(int[] iArr) {
        iArr.getClass();
        if (iArr.length == 0) {
            int[] iArr2 = new int[2];
            for (int i = 0; i < 2; i++) {
                iArr2[i] = 0;
            }
            this.n0 = iArr2;
        } else if (iArr.length == 1) {
            int[] iArr3 = new int[2];
            for (int i2 = 0; i2 < 2; i2++) {
                iArr3[i2] = iArr[0];
            }
            this.n0 = iArr3;
        } else {
            this.n0 = iArr;
        }
        if (this.V.isEmpty()) {
            return;
        }
        a(getWidth(), getHeight());
    }

    public final void setCornerRadius(float f) {
        this.q0 = f;
        Path path = this.p0;
        path.reset();
        float f2 = this.q0;
        path.addRoundRect(this.o0, f2, f2, Path.Direction.CW);
        invalidate();
    }

    public final void setEnableFullScreen(boolean z) {
        this.c0 = z;
    }

    public final void setGradientAngle(int i) {
        this.a0 = i;
        if (this.V.isEmpty()) {
            return;
        }
        a(getWidth(), getHeight());
    }

    public final void setParticleBubbleColor(int i) {
        this.Q.setColor(i);
        this.R.setColor(i);
        this.T.setColor(i);
    }

    public final void setParticleEffectsEnabled(boolean z) {
        this.y0 = z;
        if (z) {
            return;
        }
        this.r0.clear();
        this.s0.clear();
        this.t0.clear();
        this.u0.clear();
    }

    public final void setParticleSplashColor(int i) {
        this.S.setColor(i);
    }

    public final void setProgress(float f) {
        this.f0 = f;
        this.g0 = f;
        a(getWidth(), getHeight());
        if (this.c0) {
            Iterator it = this.V.iterator();
            it.getClass();
            while (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                pc4 pc4Var = (pc4) next;
                int width = getWidth();
                int height = getHeight();
                float f2 = this.g0;
                int i = (int) (pc4Var.b * pc4Var.c);
                float fMax = Math.max(0.0f, 1.0f - f2) * height;
                if (i > fMax) {
                    i = (int) fMax;
                }
                if (pc4Var.j != i) {
                    int i2 = (int) (2.0f * pc4Var.a * width);
                    pc4Var.f = i2;
                    pc4Var.e = pc4Var.a(f2, i2, height, true);
                }
            }
        }
        if (this.b0) {
            return;
        }
        invalidate();
    }

    public final void setRunning(boolean z) {
        this.b0 = z;
    }

    public final void setShape(hb2 hb2Var) {
        this.O = hb2Var;
        b();
    }

    public final void setVelocity(float f) {
        this.d0 = f;
    }

    public final void setWaveHeight(int i) {
        Context context = getContext();
        this.W = nm4.f(context, i, context);
        if (this.V.isEmpty()) {
            return;
        }
        d(getWidth(), getHeight());
    }

    public final void setWaves(String str) {
        setTag(str);
        if (this.h0 > 0) {
            c();
            d(getWidth(), getHeight());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiWaveHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiWaveHeader(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ MultiWaveHeader(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
