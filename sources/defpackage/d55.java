package defpackage;

import ads_mobile_sdk.cm0;
import ads_mobile_sdk.wi0;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.net.http.CallbackException;
import android.net.http.HttpException;
import android.os.Build;
import android.util.Base64;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationResponse;
import android.webkit.WebView;
import com.tombayley.volumepanel.R;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import org.chromium.net.CronetException;
import org.chromium.net.InlineExecutionProhibitedException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d55 {
    public static ClassLoader a;
    public static Thread b;
    public static final tp0 c = new tp0();
    public static final Object d = new Object();
    public static Method e;
    public static boolean f;
    public static final ii4 g;
    public static final wv4 h;

    static {
        int i = 11;
        g = new ii4(i);
        h = new wv4(i);
    }

    public static BigDecimal B(String str) {
        i(str);
        BigDecimal bigDecimal = new BigDecimal(str);
        if (Math.abs(bigDecimal.scale()) < 10000) {
            return bigDecimal;
        }
        throw new NumberFormatException("Number has unsupported scale: ".concat(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void C(android.content.Context r5, android.graphics.Bitmap r6, int r7) throws java.lang.Throwable {
        /*
            r0 = 0
            android.renderscript.RenderScript r5 = android.renderscript.RenderScript.create(r5)     // Catch: java.lang.Throwable -> L4c
            android.renderscript.RenderScript$RSMessageHandler r1 = new android.renderscript.RenderScript$RSMessageHandler     // Catch: java.lang.Throwable -> L48
            r1.<init>()     // Catch: java.lang.Throwable -> L48
            r5.setMessageHandler(r1)     // Catch: java.lang.Throwable -> L48
            android.renderscript.Allocation$MipmapControl r1 = android.renderscript.Allocation.MipmapControl.MIPMAP_NONE     // Catch: java.lang.Throwable -> L48
            r2 = 1
            android.renderscript.Allocation r1 = android.renderscript.Allocation.createFromBitmap(r5, r6, r1, r2)     // Catch: java.lang.Throwable -> L48
            android.renderscript.Type r2 = r1.getType()     // Catch: java.lang.Throwable -> L43
            android.renderscript.Allocation r2 = android.renderscript.Allocation.createTyped(r5, r2)     // Catch: java.lang.Throwable -> L43
            android.renderscript.Element r3 = android.renderscript.Element.U8_4(r5)     // Catch: java.lang.Throwable -> L3e
            android.renderscript.ScriptIntrinsicBlur r0 = android.renderscript.ScriptIntrinsicBlur.create(r5, r3)     // Catch: java.lang.Throwable -> L3e
            r0.setInput(r1)     // Catch: java.lang.Throwable -> L3e
            float r7 = (float) r7     // Catch: java.lang.Throwable -> L3e
            r0.setRadius(r7)     // Catch: java.lang.Throwable -> L3e
            r0.forEach(r2)     // Catch: java.lang.Throwable -> L3e
            r2.copyTo(r6)     // Catch: java.lang.Throwable -> L3e
            r5.destroy()
            r1.destroy()
            r2.destroy()
            r0.destroy()
            return
        L3e:
            r6 = move-exception
            r4 = r0
            r0 = r5
            r5 = r4
            goto L50
        L43:
            r6 = move-exception
            r2 = r0
        L45:
            r0 = r5
            r5 = r2
            goto L50
        L48:
            r6 = move-exception
            r1 = r0
            r2 = r1
            goto L45
        L4c:
            r6 = move-exception
            r5 = r0
            r1 = r5
            r2 = r1
        L50:
            if (r0 == 0) goto L55
            r0.destroy()
        L55:
            if (r1 == 0) goto L5a
            r1.destroy()
        L5a:
            if (r2 == 0) goto L5f
            r2.destroy()
        L5f:
            if (r5 == 0) goto L64
            r5.destroy()
        L64:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d55.C(android.content.Context, android.graphics.Bitmap, int):void");
    }

    public static final String E(float f2) {
        if (Float.isNaN(f2)) {
            return "NaN";
        }
        if (Float.isInfinite(f2)) {
            return f2 < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0d, iMax);
        float f3 = f2 * fPow;
        int i = (int) f3;
        if (f3 - i >= 0.5f) {
            i++;
        }
        float f4 = i / fPow;
        return iMax > 0 ? String.valueOf(f4) : String.valueOf((int) f4);
    }

    public static CronetException F(Exception exc) {
        if (!wf.D(exc)) {
            throw new IllegalArgumentException("Not an Android Cronet exception", exc);
        }
        if (wf.z(exc)) {
            return new ff(wf.q(exc));
        }
        if (wf.B(exc)) {
            return new ze(wf.p(exc), false);
        }
        if (wf.C(exc)) {
            CallbackException callbackExceptionL = wf.l(exc);
            return new jc(callbackExceptionL.getMessage(), callbackExceptionL.getCause());
        }
        if (!wf.D(exc)) {
            throw new UnsupportedOperationException("Checked exception translation discrepancy", exc);
        }
        HttpException httpExceptionO = wf.o(exc);
        return new ue(httpExceptionO.getMessage(), httpExceptionO);
    }

    public static final double G(long j) {
        return ((j >>> 11) * 2048.0d) + (j & 2047);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00b7 A[Catch: all -> 0x00b3, PHI: r2
      0x00b7: PHI (r2v1 java.lang.Thread) = (r2v0 java.lang.Thread), (r2v11 java.lang.Thread) binds: [B:7:0x000c, B:47:0x00b0] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000e, B:46:0x00ae, B:61:0x00e5, B:12:0x0023, B:52:0x00b6, B:53:0x00b7, B:64:0x00e9, B:65:0x00ea, B:13:0x0024, B:15:0x0031, B:25:0x004b, B:26:0x0052, B:28:0x005d, B:34:0x0072, B:35:0x0079, B:43:0x008a, B:44:0x00ac, B:18:0x0040, B:54:0x00b8, B:60:0x00e4, B:59:0x00c2), top: B:76:0x0003, inners: #2, #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.lang.ClassLoader H() {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d55.H():java.lang.ClassLoader");
    }

    public static boolean I(byte b2) {
        return b2 > -65;
    }

    public static final void a(Object obj, q81 q81Var, q90 q90Var) {
        boolean zC = q90Var.c(obj);
        Object objE = q90Var.E();
        if (zC || objE == l90.a) {
            objE = new rp0(q81Var);
            q90Var.W(objE);
        }
    }

    public static final void b(q90 q90Var, e91 e91Var, Object obj) {
        ye0 ye0Var = q90Var.Q;
        boolean zC = q90Var.c(obj);
        Object objE = q90Var.E();
        if (zC || objE == l90.a) {
            objE = new ot1(ye0Var, e91Var);
            q90Var.W(objE);
        }
    }

    public static final fq1 c(s53 s53Var) {
        fq1 fq1Var = new fq1();
        fq1 fq1Var2 = new fq1();
        fq1Var2.w("uri", s53Var.a.i);
        fq1Var2.w("verb", s53Var.b);
        fq1Var.t("firstline", fq1Var2);
        ge1 ge1Var = s53Var.c;
        if (ge1Var.size() > 0) {
            pp1 pp1Var = new pp1();
            Iterator it = ge1Var.iterator();
            while (true) {
                p1 p1Var = (p1) it;
                if (!p1Var.hasNext()) {
                    break;
                }
                gm2 gm2Var = (gm2) p1Var.next();
                fq1 fq1Var3 = new fq1();
                fq1Var3.w("name", (String) gm2Var.a);
                fq1Var3.w("value", (String) gm2Var.b);
                pp1Var.t(fq1Var3);
            }
            fq1Var.t("headers", pp1Var);
        }
        v53 v53Var = s53Var.d;
        if (v53Var != null) {
            byte[] bytes = v53Var.toString().getBytes(e20.a);
            bytes.getClass();
            fq1Var.w("body", Base64.encodeToString(bytes, 0));
        }
        return fq1Var;
    }

    public static final URL d(URL url, wi0 wi0Var, cm0 cm0Var) {
        String strE;
        url.getClass();
        wi0Var.getClass();
        String string = url.toString();
        string.getClass();
        if (cm0Var == null || (strE = cm0Var.E()) == null) {
            strE = "%5Bgw_fbsaeid%5D";
        }
        Uri.Builder builderBuildUpon = Uri.parse(is3.I(string, strE, wi0Var.c)).buildUpon();
        builderBuildUpon.appendQueryParameter("gmp_app_id", wi0Var.a);
        builderBuildUpon.appendQueryParameter("fbs_aiid", wi0Var.b);
        if (builderBuildUpon.build().getQueryParameter("fbs_aeid") == null) {
            builderBuildUpon.appendQueryParameter("fbs_aeid", wi0Var.c);
        }
        return new URL(builderBuildUpon.build().toString());
    }

    public static t60 e(t60 t60Var) {
        md4 md4Var = rd.h;
        b93 b93Var = b93.e;
        if (y25.k(t60Var.b, 12884901888L)) {
            f83 f83Var = (f83) t60Var;
            md4 md4Var2 = f83Var.d;
            if (!k(md4Var2, md4Var)) {
                return new f83(f83Var.a, f83Var.h, md4Var, x(j((float[]) b93Var.b, md4Var2.a(), md4Var.a()), f83Var.i), f83Var.k, f83Var.m, f83Var.e, f83Var.f, f83Var.g, -1);
            }
        }
        return t60Var;
    }

    public static float g(float[] fArr) {
        if (fArr.length < 6) {
            return 0.0f;
        }
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = (((((f4 * f7) + ((f3 * f6) + (f2 * f5))) - (f5 * f6)) - (f3 * f4)) - (f2 * f7)) * 0.5f;
        return f8 < 0.0f ? -f8 : f8;
    }

    public static final void h(View view) {
        view.getClass();
        ig3 ig3VarR = um1.r(new na4(view, null));
        while (ig3VarR.hasNext()) {
            ArrayList arrayList = t((View) ig3VarR.next()).a;
            for (int iM = ei4.m(arrayList); -1 < iM; iM--) {
                ((t94) arrayList.get(iM)).a.c();
            }
        }
    }

    public static void i(String str) {
        if (str.length() <= 10000) {
            return;
        }
        throw new NumberFormatException("Number string too large: " + str.substring(0, 30) + "...");
    }

    public static final float[] j(float[] fArr, float[] fArr2, float[] fArr3) {
        y(fArr, fArr2);
        y(fArr, fArr3);
        float[] fArr4 = {fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]};
        float[] fArrW = w(fArr);
        float f2 = fArr4[0];
        float f3 = fArr[0] * f2;
        float f4 = fArr4[1];
        float f5 = fArr[1] * f4;
        float f6 = fArr4[2];
        return x(fArrW, new float[]{f3, f5, fArr[2] * f6, fArr[3] * f2, fArr[4] * f4, fArr[5] * f6, f2 * fArr[6], f4 * fArr[7], f6 * fArr[8]});
    }

    public static final boolean k(md4 md4Var, md4 md4Var2) {
        if (md4Var == md4Var2) {
            return true;
        }
        return Math.abs(md4Var.a - md4Var2.a) < 0.001f && Math.abs(md4Var.b - md4Var2.b) < 0.001f;
    }

    public static int l(int i, int i2) {
        if (i2 <= 1073741823) {
            return Math.min(Math.max(i, i2), 1073741823);
        }
        xw.l(ll0.C("min (%s) must be less than or equal to max (%s)", Integer.valueOf(i2), 1073741823));
        return 0;
    }

    public static final zb0 m(t60 t60Var, t60 t60Var2) {
        return t60Var == t60Var2 ? new xb0(t60Var, t60Var, 1) : (y25.k(t60Var.b, 12884901888L) && y25.k(t60Var2.b, 12884901888L)) ? new yb0((f83) t60Var, (f83) t60Var2) : new zb0(t60Var, t60Var2, 0);
    }

    public static void n(de deVar, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        qf3 qf3Var;
        of3 of3Var;
        q81 q81Var;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            long jKeyAt = longSparseArray.keyAt(i);
            ViewTranslationResponse viewTranslationResponseQ = qc.q(longSparseArray.get(jKeyAt));
            if (viewTranslationResponseQ != null && (value = viewTranslationResponseQ.getValue("android:text")) != null && (text = value.getText()) != null && (qf3Var = (qf3) deVar.h().b((int) jKeyAt)) != null && (of3Var = qf3Var.a) != null) {
                Object objG = of3Var.d.a.g(jf3.k);
                if (objG == null) {
                    objG = null;
                }
                a3 a3Var = (a3) objG;
                if (a3Var != null && (q81Var = (q81) a3Var.b) != null) {
                }
            }
        }
    }

    public static final int o(Context context, Number number) {
        context.getClass();
        return n52.A(TypedValue.applyDimension(1, number.floatValue(), context.getResources().getDisplayMetrics()));
    }

    public static final float p(Context context, Number number) {
        return TypedValue.applyDimension(1, number.floatValue(), context.getResources().getDisplayMetrics());
    }

    public static Object q(ig0 ig0Var, Class cls) throws Exception {
        try {
            return ig0Var.run();
        } catch (Exception e2) {
            if (!wf.v(e2)) {
                if (wf.D(e2)) {
                    throw F(e2);
                }
                if (cls.isInstance(e2)) {
                    throw e2;
                }
                throw e2;
            }
            if (!wf.v(e2)) {
                throw new IllegalArgumentException("Not an Android Cronet exception", e2);
            }
            if (!wf.v(e2)) {
                throw new UnsupportedOperationException("Unchecked exception translation discrepancy", e2);
            }
            InlineExecutionProhibitedException inlineExecutionProhibitedException = new InlineExecutionProhibitedException();
            inlineExecutionProhibitedException.initCause(e2);
            throw inlineExecutionProhibitedException;
        }
    }

    public static InvocationHandler r() {
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, v()).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    public static final int s(Context context) {
        int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        return identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : o(context, 48);
    }

    public static final iu2 t(View view) {
        iu2 iu2Var = (iu2) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (iu2Var != null) {
            return iu2Var;
        }
        iu2 iu2Var2 = new iu2();
        view.setTag(R.id.pooling_container_listener_holder_tag, iu2Var2);
        return iu2Var2;
    }

    public static final int u(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        return identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : o(context, 24);
    }

    public static ClassLoader v() {
        if (Build.VERSION.SDK_INT >= 28) {
            return WebView.getWebViewClassLoader();
        }
        try {
            Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, null).getClass().getClassLoader();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
            zz0.m(e2);
            return null;
        }
    }

    public static final float[] w(float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[3];
        float f4 = fArr[6];
        float f5 = fArr[1];
        float f6 = fArr[4];
        float f7 = fArr[7];
        float f8 = fArr[2];
        float f9 = fArr[5];
        float f10 = fArr[8];
        float f11 = (f6 * f10) - (f7 * f9);
        float f12 = (f7 * f8) - (f5 * f10);
        float f13 = (f5 * f9) - (f6 * f8);
        float f14 = (f4 * f13) + (f3 * f12) + (f2 * f11);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f11 / f14;
        fArr2[1] = f12 / f14;
        fArr2[2] = f13 / f14;
        fArr2[3] = ((f4 * f9) - (f3 * f10)) / f14;
        fArr2[4] = ((f10 * f2) - (f4 * f8)) / f14;
        fArr2[5] = ((f8 * f3) - (f9 * f2)) / f14;
        fArr2[6] = ((f3 * f7) - (f4 * f6)) / f14;
        fArr2[7] = ((f4 * f5) - (f7 * f2)) / f14;
        fArr2[8] = ((f2 * f6) - (f3 * f5)) / f14;
        return fArr2;
    }

    public static final float[] x(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        if (fArr.length < 9 || fArr2.length < 9) {
            return fArr3;
        }
        float f2 = fArr[0] * fArr2[0];
        float f3 = fArr[3];
        float f4 = fArr2[1];
        float f5 = fArr[6];
        float f6 = fArr2[2];
        fArr3[0] = (f5 * f6) + (f3 * f4) + f2;
        float f7 = fArr[1];
        float f8 = fArr2[0];
        float f9 = fArr[4];
        float f10 = fArr[7];
        float f11 = f10 * f6;
        fArr3[1] = f11 + (f4 * f9) + (f7 * f8);
        float f12 = fArr[2] * f8;
        float f13 = fArr[5];
        float f14 = (fArr2[1] * f13) + f12;
        float f15 = fArr[8];
        fArr3[2] = (f6 * f15) + f14;
        float f16 = fArr[0];
        float f17 = fArr2[3] * f16;
        float f18 = fArr2[4];
        float f19 = (f3 * f18) + f17;
        float f20 = fArr2[5];
        fArr3[3] = (f5 * f20) + f19;
        float f21 = fArr[1];
        float f22 = fArr2[3];
        float f23 = f9 * f18;
        fArr3[4] = (f10 * f20) + f23 + (f21 * f22);
        float f24 = fArr[2];
        float f25 = f20 * f15;
        fArr3[5] = f25 + (f13 * fArr2[4]) + (f22 * f24);
        float f26 = f16 * fArr2[6];
        float f27 = fArr[3];
        float f28 = fArr2[7];
        float f29 = (f27 * f28) + f26;
        float f30 = fArr2[8];
        fArr3[6] = (f5 * f30) + f29;
        float f31 = fArr2[6];
        float f32 = f10 * f30;
        fArr3[7] = f32 + (fArr[4] * f28) + (f21 * f31);
        float f33 = f15 * f30;
        fArr3[8] = f33 + (fArr[5] * fArr2[7]) + (f24 * f31);
        return fArr3;
    }

    public static final float[] y(float[] fArr, float[] fArr2) {
        if (fArr.length < 9 || fArr2.length < 3) {
            return fArr2;
        }
        float f2 = fArr2[0];
        float f3 = fArr2[1];
        float f4 = fArr2[2];
        fArr2[0] = (fArr[6] * f4) + (fArr[3] * f3) + (fArr[0] * f2);
        fArr2[1] = (fArr[7] * f4) + (fArr[4] * f3) + (fArr[1] * f2);
        fArr2[2] = (fArr[8] * f4) + (fArr[5] * f3) + (fArr[2] * f2);
        return fArr2;
    }

    public abstract void A(Typeface typeface, boolean z);

    public abstract void D(gw3 gw3Var, gw3 gw3Var2, Window window, View view, boolean z, boolean z2);

    public void f(Window window) {
    }

    public abstract void z(int i);
}
