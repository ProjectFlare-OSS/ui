package defpackage;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.renderscript.RSRuntimeException;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class y75 implements f4 {
    public final /* synthetic */ int a;
    public int b;
    public Object c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y75(Context context, int i, byte b) {
        this(context, ab.f(context, 0));
        this.a = i;
        switch (i) {
            case 2:
                this.c = new WeakReference(context);
                this.b = Math.min(25, n52.A((DisplayMetrics.DENSITY_DEVICE_STABLE / 160.0f) * 10.0f));
                break;
            default:
                break;
        }
    }

    public static Bitmap b(y75 y75Var, Bitmap bitmap) throws Throwable {
        Bitmap bitmap2;
        int i;
        Bitmap bitmapK;
        int i2 = y75Var.b;
        y75Var.getClass();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width == 0 || height == 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.scale(1.0f, 1.0f);
        Paint paint = new Paint();
        paint.setFlags(3);
        paint.setColorFilter(new PorterDuffColorFilter(0, PorterDuff.Mode.SRC_ATOP));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        try {
            bitmapK = y75Var.k(bitmapCreateBitmap, i2);
            bitmap2 = null;
        } catch (RSRuntimeException unused) {
            if (i2 < 1) {
                bitmapCreateBitmap = null;
                bitmap2 = null;
            } else {
                int width2 = bitmapCreateBitmap.getWidth();
                int height2 = bitmapCreateBitmap.getHeight();
                int i3 = width2 * height2;
                int[] iArr = new int[i3];
                bitmapCreateBitmap.getPixels(iArr, 0, width2, 0, 0, width2, height2);
                int i4 = width2 - 1;
                int i5 = height2 - 1;
                int i6 = i2 + i2;
                int i7 = i6 + 1;
                int[] iArr2 = new int[i3];
                int[] iArr3 = new int[i3];
                int[] iArr4 = new int[i3];
                int[] iArr5 = new int[Math.max(width2, height2)];
                int i8 = (i6 + 2) >> 1;
                int i9 = i8 * i8;
                bitmap2 = null;
                int i10 = i9 * 256;
                int[] iArr6 = new int[i10];
                for (int i11 = 0; i11 < i10; i11++) {
                    iArr6[i11] = i11 / i9;
                }
                int[][] iArr7 = new int[i7][];
                int i12 = 0;
                while (i12 < i7) {
                    iArr7[i12] = new int[3];
                    i12++;
                    iArr5 = iArr5;
                }
                int[] iArr8 = iArr5;
                int i13 = i2 + 1;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                while (i14 < height2) {
                    int i17 = i13;
                    int i18 = -i2;
                    int i19 = 0;
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = 0;
                    int i23 = 0;
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = 0;
                    int i27 = 0;
                    while (i18 <= i2) {
                        int[] iArr9 = iArr4;
                        int[][] iArr10 = iArr7;
                        int i28 = iArr[Math.min(i4, Math.max(i18, 0)) + i15];
                        int[] iArr11 = iArr10[i18 + i2];
                        iArr11[0] = (i28 & 16711680) >> 16;
                        iArr11[1] = (i28 & 65280) >> 8;
                        iArr11[2] = i28 & 255;
                        int iAbs = i17 - Math.abs(i18);
                        int i29 = iArr11[0];
                        i19 = (i29 * iAbs) + i19;
                        int i30 = iArr11[1];
                        i20 = (i30 * iAbs) + i20;
                        int i31 = iArr11[2];
                        i21 = (iAbs * i31) + i21;
                        if (i18 > 0) {
                            i25 += i29;
                            i26 += i30;
                            i27 += i31;
                        } else {
                            i22 += i29;
                            i23 += i30;
                            i24 += i31;
                        }
                        i18++;
                        iArr4 = iArr9;
                        iArr7 = iArr10;
                    }
                    int[] iArr12 = iArr4;
                    int[][] iArr13 = iArr7;
                    int i32 = i2;
                    int i33 = 0;
                    while (i33 < width2) {
                        iArr2[i15] = iArr6[i19];
                        iArr3[i15] = iArr6[i20];
                        iArr12[i15] = iArr6[i21];
                        int i34 = i19 - i22;
                        int i35 = i20 - i23;
                        int i36 = i21 - i24;
                        int[] iArr14 = iArr13[((i32 - i2) + i7) % i7];
                        int i37 = i22 - iArr14[0];
                        int i38 = i23 - iArr14[1];
                        int i39 = i24 - iArr14[2];
                        if (i14 == 0) {
                            i = i33;
                            iArr8[i] = Math.min(i33 + i2 + 1, i4);
                        } else {
                            i = i33;
                        }
                        int i40 = iArr[i16 + iArr8[i]];
                        int i41 = (i40 & 16711680) >> 16;
                        iArr14[0] = i41;
                        int i42 = (i40 & 65280) >> 8;
                        iArr14[1] = i42;
                        int i43 = i40 & 255;
                        iArr14[2] = i43;
                        int i44 = i25 + i41;
                        int i45 = i26 + i42;
                        int i46 = i27 + i43;
                        i19 = i34 + i44;
                        i20 = i35 + i45;
                        i21 = i36 + i46;
                        i32 = (i32 + 1) % i7;
                        int[] iArr15 = iArr13[i32 % i7];
                        int i47 = iArr15[0];
                        i22 = i37 + i47;
                        int i48 = iArr15[1];
                        i23 = i38 + i48;
                        int i49 = iArr15[2];
                        i24 = i39 + i49;
                        i25 = i44 - i47;
                        i26 = i45 - i48;
                        i27 = i46 - i49;
                        i15++;
                        i33 = i + 1;
                    }
                    i16 += width2;
                    i14++;
                    i13 = i17;
                    iArr4 = iArr12;
                    iArr7 = iArr13;
                }
                int i50 = i13;
                int[] iArr16 = iArr4;
                int[][] iArr17 = iArr7;
                int i51 = 0;
                while (i51 < width2) {
                    int i52 = -i2;
                    int i53 = i52 * width2;
                    int i54 = 0;
                    int i55 = 0;
                    int i56 = 0;
                    int i57 = 0;
                    int i58 = 0;
                    int i59 = 0;
                    int i60 = 0;
                    int i61 = 0;
                    int i62 = 0;
                    while (i52 <= i2) {
                        int i63 = i2;
                        int iMax = Math.max(0, i53) + i51;
                        int[] iArr18 = iArr17[i52 + i63];
                        iArr18[0] = iArr2[iMax];
                        iArr18[1] = iArr3[iMax];
                        iArr18[2] = iArr16[iMax];
                        int iAbs2 = i50 - Math.abs(i52);
                        i54 = (iArr2[iMax] * iAbs2) + i54;
                        i55 = (iArr3[iMax] * iAbs2) + i55;
                        i56 = (iArr16[iMax] * iAbs2) + i56;
                        if (i52 > 0) {
                            i60 += iArr18[0];
                            i61 += iArr18[1];
                            i62 += iArr18[2];
                        } else {
                            i57 += iArr18[0];
                            i58 += iArr18[1];
                            i59 += iArr18[2];
                        }
                        if (i52 < i5) {
                            i53 += width2;
                        }
                        i52++;
                        i2 = i63;
                    }
                    int i64 = i2;
                    int i65 = i51;
                    int i66 = i64;
                    int i67 = 0;
                    while (i67 < height2) {
                        iArr[i65] = (iArr[i65] & (-16777216)) | (iArr6[i54] << 16) | (iArr6[i55] << 8) | iArr6[i56];
                        int i68 = i54 - i57;
                        int i69 = i55 - i58;
                        int i70 = i56 - i59;
                        int[] iArr19 = iArr17[((i66 - i64) + i7) % i7];
                        int i71 = i57 - iArr19[0];
                        int i72 = i58 - iArr19[1];
                        int i73 = i59 - iArr19[2];
                        int i74 = i67;
                        if (i51 == 0) {
                            iArr8[i74] = Math.min(i74 + i50, i5) * width2;
                        }
                        int i75 = iArr8[i74] + i51;
                        int i76 = iArr2[i75];
                        iArr19[0] = i76;
                        int i77 = iArr3[i75];
                        iArr19[1] = i77;
                        int i78 = iArr16[i75];
                        iArr19[2] = i78;
                        int i79 = i60 + i76;
                        int i80 = i61 + i77;
                        int i81 = i62 + i78;
                        i54 = i68 + i79;
                        i55 = i69 + i80;
                        i56 = i70 + i81;
                        i66 = (i66 + 1) % i7;
                        int[] iArr20 = iArr17[i66];
                        int i82 = iArr20[0];
                        i57 = i71 + i82;
                        int i83 = iArr20[1];
                        i58 = i72 + i83;
                        int i84 = iArr20[2];
                        i59 = i73 + i84;
                        i60 = i79 - i82;
                        i61 = i80 - i83;
                        i62 = i81 - i84;
                        i65 += width2;
                        i67 = i74 + 1;
                    }
                    i51++;
                    i2 = i64;
                }
                bitmapCreateBitmap.setPixels(iArr, 0, width2, 0, 0, width2, height2);
            }
            bitmapK = bitmapCreateBitmap;
        }
        return bitmapK == null ? bitmap2 : bitmapK;
    }

    public void a(long j) {
        if (c(j)) {
            return;
        }
        int i = this.b;
        long[] jArrCopyOf = (long[]) this.c;
        if (i >= jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, Math.max(i + 1, jArrCopyOf.length * 2));
            this.c = jArrCopyOf;
        }
        jArrCopyOf[i] = j;
        if (i >= this.b) {
            this.b = i + 1;
        }
    }

    public boolean c(long j) {
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (((long[]) this.c)[i2] == j) {
                return true;
            }
        }
        return false;
    }

    public ab d() {
        ListAdapter yaVar;
        wa waVar = (wa) this.c;
        ContextThemeWrapper contextThemeWrapper = waVar.a;
        ContextThemeWrapper contextThemeWrapper2 = waVar.a;
        ab abVar = new ab(contextThemeWrapper, this.b);
        View view = waVar.e;
        za zaVar = abVar.g;
        if (view != null) {
            zaVar.w = view;
        } else {
            CharSequence charSequence = waVar.d;
            if (charSequence != null) {
                zaVar.d = charSequence;
                TextView textView = zaVar.u;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = waVar.c;
            if (drawable != null) {
                zaVar.s = drawable;
                ImageView imageView = zaVar.t;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    zaVar.t.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = waVar.f;
        if (charSequence2 != null) {
            zaVar.e = charSequence2;
            TextView textView2 = zaVar.v;
            if (textView2 != null) {
                textView2.setText(charSequence2);
            }
        }
        CharSequence charSequence3 = waVar.g;
        if (charSequence3 != null) {
            zaVar.c(-1, charSequence3, waVar.h);
        }
        CharSequence charSequence4 = waVar.i;
        if (charSequence4 != null) {
            zaVar.c(-2, charSequence4, waVar.j);
        }
        CharSequence charSequence5 = waVar.k;
        if (charSequence5 != null) {
            zaVar.c(-3, charSequence5, waVar.l);
        }
        if (waVar.q != null || waVar.r != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) waVar.b.inflate(zaVar.A, (ViewGroup) null);
            if (waVar.v) {
                yaVar = new ta(waVar, contextThemeWrapper2, zaVar.B, waVar.q, alertController$RecycleListView);
            } else {
                int i = waVar.w ? zaVar.C : zaVar.D;
                yaVar = waVar.r;
                if (yaVar == null) {
                    yaVar = new ya(contextThemeWrapper2, i, R.id.text1, waVar.q);
                }
            }
            zaVar.x = yaVar;
            zaVar.y = waVar.x;
            if (waVar.s != null) {
                alertController$RecycleListView.setOnItemClickListener(new ua(waVar, zaVar));
            } else if (waVar.y != null) {
                alertController$RecycleListView.setOnItemClickListener(new va(waVar, alertController$RecycleListView, zaVar));
            }
            if (waVar.w) {
                alertController$RecycleListView.setChoiceMode(1);
            } else if (waVar.v) {
                alertController$RecycleListView.setChoiceMode(2);
            }
            zaVar.f = alertController$RecycleListView;
        }
        View view2 = waVar.t;
        if (view2 != null) {
            zaVar.g = view2;
            zaVar.h = false;
        }
        abVar.setCancelable(waVar.m);
        if (waVar.m) {
            abVar.setCanceledOnTouchOutside(true);
        }
        abVar.setOnCancelListener(waVar.n);
        abVar.setOnDismissListener(waVar.o);
        z72 z72Var = waVar.p;
        if (z72Var != null) {
            abVar.setOnKeyListener(z72Var);
        }
        return abVar;
    }

    public void e(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = (char[]) this.c;
        if (cArr.length <= i3) {
            int i4 = i * 2;
            if (i3 < i4) {
                i3 = i4;
            }
            this.c = Arrays.copyOf(cArr, i3);
        }
    }

    @Override // defpackage.f4
    public boolean f(View view) {
        ((BottomSheetBehavior) this.c).M(this.b);
        return true;
    }

    public boolean g() {
        return this.b < ((ArrayList) this.c).size();
    }

    public boolean h() {
        return ((wr0) this.c) != null;
    }

    public void i() {
        x10 x10Var = x10.c;
        char[] cArr = (char[]) this.c;
        x10Var.getClass();
        cArr.getClass();
        synchronized (x10Var) {
            int i = x10Var.b;
            if (cArr.length + i < yl.a) {
                x10Var.b = i + cArr.length;
                x10Var.a.addLast(cArr);
            }
        }
    }

    public void j(long j) {
        int i = this.b;
        int i2 = 0;
        while (i2 < i) {
            if (j == ((long[]) this.c)[i2]) {
                int i3 = this.b - 1;
                while (i2 < i3) {
                    long[] jArr = (long[]) this.c;
                    int i4 = i2 + 1;
                    jArr[i2] = jArr[i4];
                    i2 = i4;
                }
                this.b--;
                return;
            }
            i2++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.Bitmap k(android.graphics.Bitmap r6, int r7) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.Object r5 = r5.c
            java.lang.ref.WeakReference r5 = (java.lang.ref.WeakReference) r5
            java.lang.Object r5 = r5.get()
            android.content.Context r5 = (android.content.Context) r5
            r0 = 0
            if (r5 != 0) goto Le
            return r0
        Le:
            android.renderscript.RenderScript r5 = android.renderscript.RenderScript.create(r5)     // Catch: java.lang.Throwable -> L59
            android.renderscript.RenderScript$RSMessageHandler r1 = new android.renderscript.RenderScript$RSMessageHandler     // Catch: java.lang.Throwable -> L55
            r1.<init>()     // Catch: java.lang.Throwable -> L55
            r5.setMessageHandler(r1)     // Catch: java.lang.Throwable -> L55
            android.renderscript.Allocation$MipmapControl r1 = android.renderscript.Allocation.MipmapControl.MIPMAP_NONE     // Catch: java.lang.Throwable -> L55
            r2 = 1
            android.renderscript.Allocation r1 = android.renderscript.Allocation.createFromBitmap(r5, r6, r1, r2)     // Catch: java.lang.Throwable -> L55
            android.renderscript.Type r2 = r1.getType()     // Catch: java.lang.Throwable -> L50
            android.renderscript.Allocation r2 = android.renderscript.Allocation.createTyped(r5, r2)     // Catch: java.lang.Throwable -> L50
            android.renderscript.Element r3 = android.renderscript.Element.U8_4(r5)     // Catch: java.lang.Throwable -> L4b
            android.renderscript.ScriptIntrinsicBlur r0 = android.renderscript.ScriptIntrinsicBlur.create(r5, r3)     // Catch: java.lang.Throwable -> L4b
            r0.setInput(r1)     // Catch: java.lang.Throwable -> L4b
            float r7 = (float) r7     // Catch: java.lang.Throwable -> L4b
            r0.setRadius(r7)     // Catch: java.lang.Throwable -> L4b
            r0.forEach(r2)     // Catch: java.lang.Throwable -> L4b
            r2.copyTo(r6)     // Catch: java.lang.Throwable -> L4b
            r5.destroy()
            r1.destroy()
            r2.destroy()
            r0.destroy()
            return r6
        L4b:
            r6 = move-exception
            r4 = r0
            r0 = r5
            r5 = r4
            goto L5d
        L50:
            r6 = move-exception
            r2 = r0
        L52:
            r0 = r5
            r5 = r2
            goto L5d
        L55:
            r6 = move-exception
            r1 = r0
            r2 = r1
            goto L52
        L59:
            r6 = move-exception
            r5 = r0
            r1 = r5
            r2 = r1
        L5d:
            if (r0 != 0) goto L60
            goto L63
        L60:
            r0.destroy()
        L63:
            if (r1 != 0) goto L66
            goto L69
        L66:
            r1.destroy()
        L69:
            if (r2 != 0) goto L6c
            goto L6f
        L6c:
            r2.destroy()
        L6f:
            if (r5 != 0) goto L72
            goto L75
        L72:
            r5.destroy()
        L75:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y75.k(android.graphics.Bitmap, int):android.graphics.Bitmap");
    }

    public void l(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        wa waVar = (wa) this.c;
        waVar.q = charSequenceArr;
        waVar.y = onMultiChoiceClickListener;
        waVar.u = zArr;
        waVar.v = true;
    }

    public void m(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        wa waVar = (wa) this.c;
        waVar.g = charSequence;
        waVar.h = onClickListener;
    }

    public void n(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
        wa waVar = (wa) this.c;
        waVar.q = charSequenceArr;
        waVar.s = onClickListener;
        waVar.x = i;
        waVar.w = true;
    }

    public ab o() {
        ab abVarD = d();
        abVarD.show();
        return abVarD;
    }

    public void p(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        e(this.b, length);
        str.getChars(0, str.length(), (char[]) this.c, this.b);
        this.b += length;
    }

    public String q(jt5 jt5Var) {
        r85 r85Var = (r85) this.c;
        int i = this.b;
        try {
            if (r85Var.G == null) {
                throw null;
            }
            v45 v45Var = r85Var.G;
            String packageName = r85Var.E.getPackageName();
            String str = i != 2 ? i != 3 ? i != 4 ? i != 5 ? i != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            l85 l85Var = new l85(jt5Var);
            t45 t45Var = (t45) v45Var;
            Parcel parcelK = t45Var.K();
            parcelK.writeString(packageName);
            parcelK.writeString(str);
            int i2 = p45.a;
            parcelK.writeStrongBinder(l85Var);
            try {
                t45Var.b.transact(1, parcelK, null, 1);
                parcelK.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                parcelK.recycle();
                throw th;
            }
        } catch (Exception e) {
            r85Var.L(95, 28, r95.r);
            z65.i("BillingClientTesting", e, "An error occurred while retrieving billing override.");
            jt5Var.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }

    public String toString() {
        switch (this.a) {
            case 5:
                return new String((char[]) this.c, 0, this.b);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ y75(int i, int i2, Object obj) {
        this.a = i2;
        this.c = obj;
        this.b = i;
    }

    public y75(int i, String str) {
        this.a = 4;
        this.b = i;
        this.c = str;
    }

    public y75() {
        this.a = 6;
        this.b = 255;
        this.c = null;
    }

    public y75(ArrayList arrayList) {
        this.a = 8;
        this.c = arrayList;
    }

    public y75(Context context, int i) {
        this.a = 1;
        this.c = new wa(new ContextThemeWrapper(context, ab.f(context, i)));
        this.b = i;
    }
}
