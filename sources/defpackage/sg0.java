package defpackage;

import ads_mobile_sdk.fp0;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.ColorStateList;
import android.database.SQLException;
import android.graphics.Paint;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.text.SpannableString;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.ActionMode;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sg0 implements rw2 {
    public static Context b;
    public static Bundle c;
    public static final Object a = new Object();
    public static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final Type[] e = new Type[0];
    public static final Object f = new Object();
    public static final ii4 g = new ii4(18);
    public static final String[] h = {"ad_activeview", "ad_click", "ad_exposure", "ad_query", "ad_reward", "adunit_exposure", "app_clear_data", "app_exception", "app_remove", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "app_upgrade", "app_update", "ga_campaign", "error", "first_open", "first_visit", "in_app_purchase", "notification_dismiss", "notification_foreground", "notification_open", "notification_receive", "os_update", "session_start", "session_start_with_rollout", "user_engagement", "ad_impression", "screen_view", "ga_extra_parameter", "app_background", "firebase_campaign"};
    public static final String[] i = {"ad_impression"};
    public static final String[] j = {"_aa", "_ac", "_xa", "_aq", "_ar", "_xu", "_cd", "_ae", "_ui", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "_ug", "_au", "_cmp", "_err", "_f", "_v", "_iap", "_nd", "_nf", "_no", "_nr", "_ou", "_s", "_ssr", "_e", "_ai", "_vs", "_ep", "_ab", "_cmp"};
    public static final String[] k = {"purchase", "refund", "add_payment_info", "add_shipping_info", "add_to_cart", "add_to_wishlist", "begin_checkout", "remove_from_cart", "select_item", "select_promotion", "view_cart", "view_item", "view_item_list", "view_promotion", "ecommerce_purchase", "purchase_refund", "set_checkout_option", "checkout_progress", "select_content", "view_search_results"};

    public static Type A(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i2 = 0; i2 < length; i2++) {
                Class<?> cls3 = interfaces[i2];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i2];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return A(cls.getGenericInterfaces()[i2], interfaces[i2], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return A(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static Bundle B(Context context) {
        Bundle bundle;
        ServiceInfo serviceInfo;
        Bundle bundle2;
        Context applicationContext = context.getApplicationContext();
        synchronized (a) {
            if (applicationContext != b) {
                ud3.b("CronetManifest#getMetaData fetching info");
                try {
                    try {
                        serviceInfo = applicationContext.getPackageManager().getServiceInfo(new ComponentName(applicationContext, "android.net.http.MetaDataHolder"), 787072);
                    } finally {
                    }
                } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
                    serviceInfo = null;
                }
                if (serviceInfo == null || (bundle2 = serviceInfo.metaData) == null) {
                    bundle2 = new Bundle();
                }
                c = bundle2;
                b = applicationContext;
                Trace.endSection();
            }
            bundle = c;
        }
        return bundle;
    }

    public static Class C(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) type).getRawType();
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) C(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return C(((WildcardType) type).getUpperBounds()[0]);
        }
        tk3.m("Expected a Class, ParameterizedType, or GenericArrayType, but <", type, "> is of type ", type == null ? "null" : type.getClass().getName());
        return null;
    }

    public static final fr3 D(oo3 oo3Var) {
        fr3 fr3Var = oo3Var.a;
        fr3Var.getClass();
        return (fr3) fo3.t(fr3Var, oo3Var);
    }

    public static final int E(oo3 oo3Var) {
        fr3 fr3Var = oo3Var.a;
        fr3Var.getClass();
        return ((fr3) fo3.h(fr3Var)).e;
    }

    public static Type F(Type type, Class cls, Class cls2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        if (cls2.isAssignableFrom(cls)) {
            return Z(type, cls, A(type, cls, cls2), new HashMap());
        }
        throw new IllegalArgumentException(cls + " is not the same as or a subtype of " + cls2);
    }

    public static pu2 G(AppCompatTextView appCompatTextView) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            return new pu2(be0.o(appCompatTextView));
        }
        TextPaint textPaint = new TextPaint(appCompatTextView.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int breakStrategy = appCompatTextView.getBreakStrategy();
        int hyphenationFrequency = appCompatTextView.getHyphenationFrequency();
        if (appCompatTextView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i2 < 28 || (appCompatTextView.getInputType() & 15) != 3) {
            boolean z = appCompatTextView.getLayoutDirection() == 1;
            switch (appCompatTextView.getTextDirection()) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case 5:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case 6:
                    break;
                case 7:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(be0.e(DecimalFormatSymbols.getInstance(appCompatTextView.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new pu2(textPaint, textDirectionHeuristic, breakStrategy, hyphenationFrequency);
    }

    public static void H(String str, String str2, q90 q90Var, Object... objArr) throws Exception {
        try {
            Class<?> cls = Class.forName(str);
            Method methodX = x(cls, str2, Arrays.copyOf(objArr, objArr.length));
            if (methodX != null) {
                methodX.setAccessible(true);
                if (Modifier.isStatic(methodX.getModifiers())) {
                    I(methodX, null, q90Var, Arrays.copyOf(objArr, objArr.length));
                    return;
                } else {
                    I(methodX, cls.getConstructor(null).newInstance(null), q90Var, Arrays.copyOf(objArr, objArr.length));
                    return;
                }
            }
            throw new NoSuchMethodException("Composable " + str + '.' + str2 + " not found");
        } catch (Exception e2) {
            Log.w("PreviewLogger", "Failed to invoke Composable Method '" + str + '.' + str2 + '\'', null);
            throw e2;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void I(java.lang.reflect.Method r10, java.lang.Object r11, defpackage.q90 r12, java.lang.Object... r13) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg0.I(java.lang.reflect.Method, java.lang.Object, q90, java.lang.Object[]):void");
    }

    public static final long J(float[] fArr, long j2) {
        if (fArr.length < 16) {
            return j2;
        }
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[7];
        float f8 = fArr[12];
        float f9 = fArr[13];
        float f10 = fArr[15];
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        float f11 = 1.0f / (((f7 * fIntBitsToFloat2) + (f4 * fIntBitsToFloat)) + f10);
        if ((Float.floatToRawIntBits(f11) & Integer.MAX_VALUE) >= 2139095040) {
            f11 = 0.0f;
        }
        float f12 = ((f6 * fIntBitsToFloat2) + (f3 * fIntBitsToFloat) + f9) * f11;
        return (((long) Float.floatToRawIntBits((((f5 * fIntBitsToFloat2) + (f2 * fIntBitsToFloat)) + f8) * f11)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L);
    }

    public static final void K(float[] fArr, kc2 kc2Var) {
        if (fArr.length < 16) {
            return;
        }
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[7];
        float f8 = fArr[12];
        float f9 = fArr[13];
        float f10 = fArr[15];
        float f11 = kc2Var.a;
        float f12 = kc2Var.b;
        float f13 = kc2Var.c;
        float f14 = kc2Var.d;
        float f15 = f4 * f11;
        float f16 = f7 * f12;
        float f17 = 1.0f / ((f15 + f16) + f10);
        if ((Float.floatToRawIntBits(f17) & Integer.MAX_VALUE) >= 2139095040) {
            f17 = 0.0f;
        }
        float f18 = f2 * f11;
        float f19 = f5 * f12;
        float f20 = (f18 + f19 + f8) * f17;
        float f21 = f11 * f3;
        float f22 = f12 * f6;
        float f23 = (f21 + f22 + f9) * f17;
        float f24 = f7 * f14;
        float f25 = 1.0f / ((f15 + f24) + f10);
        if ((Float.floatToRawIntBits(f25) & Integer.MAX_VALUE) >= 2139095040) {
            f25 = 0.0f;
        }
        float f26 = f5 * f14;
        float f27 = (f18 + f26 + f8) * f25;
        float f28 = f6 * f14;
        float f29 = (f21 + f28 + f9) * f25;
        float f30 = f4 * f13;
        float f31 = 1.0f / ((f16 + f30) + f10);
        if ((Float.floatToRawIntBits(f31) & Integer.MAX_VALUE) >= 2139095040) {
            f31 = 0.0f;
        }
        float f32 = f2 * f13;
        float f33 = (f32 + f19 + f8) * f31;
        float f34 = f13 * f3;
        float f35 = (f22 + f34 + f9) * f31;
        float f36 = 1.0f / ((f30 + f24) + f10);
        float f37 = (Float.floatToRawIntBits(f36) & Integer.MAX_VALUE) < 2139095040 ? f36 : 0.0f;
        float f38 = (f32 + f26 + f8) * f37;
        float f39 = (f34 + f28 + f9) * f37;
        kc2Var.a = Math.min(f20, Math.min(f27, Math.min(f33, f38)));
        kc2Var.b = Math.min(f23, Math.min(f29, Math.min(f35, f39)));
        kc2Var.c = Math.max(f20, Math.max(f27, Math.max(f33, f38)));
        kc2Var.d = Math.max(f23, Math.max(f29, Math.max(f35, f39)));
    }

    public static cq2 L(Object obj) {
        return new cq2(obj, ke1.s);
    }

    public static final boolean M(oo3 oo3Var, q81 q81Var) {
        int i2;
        c2 c2Var;
        Object objInvoke;
        zn3 zn3VarJ;
        boolean zH;
        do {
            synchronized (f) {
                fr3 fr3Var = oo3Var.a;
                fr3Var.getClass();
                fr3 fr3Var2 = (fr3) fo3.h(fr3Var);
                i2 = fr3Var2.d;
                c2Var = fr3Var2.c;
            }
            c2Var.getClass();
            ls2 ls2VarK = c2Var.k();
            objInvoke = q81Var.invoke(ls2VarK);
            c2 c2VarC = ls2VarK.c();
            if (um1.d(c2VarC, c2Var)) {
                break;
            }
            fr3 fr3Var3 = oo3Var.a;
            fr3Var3.getClass();
            synchronized (fo3.c) {
                zn3VarJ = fo3.j();
                zH = h((fr3) fo3.w(fr3Var3, oo3Var, zn3VarJ), i2, c2VarC, true);
            }
            fo3.n(zn3VarJ, oo3Var);
        } while (!zH);
        return ((Boolean) objInvoke).booleanValue();
    }

    public static ge1 N(String... strArr) {
        if (strArr.length % 2 != 0) {
            xw.l("Expected alternating header names and values");
            return null;
        }
        String[] strArr2 = (String[]) strArr.clone();
        int length = strArr2.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            String str = strArr2[i3];
            if (str == null) {
                xw.l("Headers cannot be null");
                return null;
            }
            strArr2[i3] = bs3.i0(str).toString();
        }
        int iA = rx.A(0, strArr2.length - 1, 2);
        if (iA >= 0) {
            while (true) {
                String str2 = strArr2[i2];
                String str3 = strArr2[i2 + 1];
                m(str2);
                o(str3, str2);
                if (i2 == iA) {
                    break;
                }
                i2 += 2;
            }
        }
        return new ge1(strArr2);
    }

    public static cg O(rq1 rq1Var, f12 f12Var) {
        return new cg(0, gs1.a(rq1Var, f12Var, 1.0f, ju0.e, false));
    }

    public static dg P(kq1 kq1Var, f12 f12Var, boolean z) {
        return new dg(gs1.a(kq1Var, f12Var, z ? r74.c() : 1.0f, tx.u, false));
    }

    public static cg Q(rq1 rq1Var, f12 f12Var, int i2) {
        g02 g02Var = new g02();
        g02Var.a = i2;
        ArrayList arrayListA = gs1.a(rq1Var, f12Var, 1.0f, g02Var, false);
        for (int i3 = 0; i3 < arrayListA.size(); i3++) {
            ds1 ds1Var = (ds1) arrayListA.get(i3);
            cc1 cc1Var = (cc1) ds1Var.b;
            cc1 cc1Var2 = (cc1) ds1Var.c;
            if (cc1Var != null && cc1Var2 != null) {
                float[] fArr = cc1Var.a;
                int length = fArr.length;
                float[] fArr2 = cc1Var2.a;
                if (length != fArr2.length) {
                    int length2 = fArr.length + fArr2.length;
                    float[] fArr3 = new float[length2];
                    System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
                    System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
                    Arrays.sort(fArr3);
                    float f2 = Float.NaN;
                    int i4 = 0;
                    for (int i5 = 0; i5 < length2; i5++) {
                        float f3 = fArr3[i5];
                        if (f3 != f2) {
                            fArr3[i4] = f3;
                            i4++;
                            f2 = fArr3[i5];
                        }
                    }
                    float[] fArrCopyOfRange = Arrays.copyOfRange(fArr3, 0, i4);
                    ds1Var = new ds1(cc1Var.b(fArrCopyOfRange), cc1Var2.b(fArrCopyOfRange));
                }
            }
            arrayListA.set(i3, ds1Var);
        }
        return new cg(1, arrayListA);
    }

    public static cg R(kq1 kq1Var, f12 f12Var) {
        return new cg(2, gs1.a(kq1Var, f12Var, 1.0f, ke1.m, false));
    }

    public static cg S(rq1 rq1Var, f12 f12Var) {
        return new cg(3, gs1.a(rq1Var, f12Var, r74.c(), tx.B, true));
    }

    public static xp1 T(jq1 jq1Var) {
        int i2 = jq1Var.o;
        if (i2 == 2) {
            jq1Var.o = 1;
        }
        try {
            try {
                return qg0.J(jq1Var);
            } finally {
                jq1Var.i0(i2);
            }
        } catch (OutOfMemoryError | StackOverflowError e2) {
            throw new gq1("Failed parsing JSON source: " + jq1Var + " to Json", e2);
        }
    }

    public static xp1 U(String str) {
        try {
            try {
                jq1 jq1Var = new jq1(new StringReader(str));
                xp1 xp1VarT = T(jq1Var);
                try {
                    xp1VarT.getClass();
                    if (!(xp1VarT instanceof eq1) && jq1Var.f0() != 10) {
                        throw new mq1("Did not consume the entire document.");
                    }
                    return xp1VarT;
                } catch (NumberFormatException e2) {
                    e = e2;
                    throw new mq1(e);
                }
            } catch (IOException e3) {
                throw new bq1(e3);
            }
        } catch (NumberFormatException | x22 e4) {
            e = e4;
        }
    }

    public static final boolean W(v41 v41Var, rq0 rq0Var) {
        Object[] objArr = new v41[16];
        if (!v41Var.b.o) {
            mk1.b("visitChildren called on an unattached node");
        }
        wc2 wc2Var = new wc2(new w92[16]);
        w92 w92Var = v41Var.b;
        w92 w92Var2 = w92Var.g;
        if (w92Var2 == null) {
            jg0.e(wc2Var, w92Var);
        } else {
            wc2Var.b(w92Var2);
        }
        int i2 = 0;
        while (true) {
            int i3 = wc2Var.c;
            if (i3 == 0) {
                break;
            }
            w92 w92VarG = (w92) wc2Var.l(i3 - 1);
            if ((w92VarG.e & UserMetadata.MAX_ATTRIBUTE_SIZE) == 0) {
                jg0.e(wc2Var, w92VarG);
            } else {
                while (true) {
                    if (w92VarG == null) {
                        break;
                    }
                    if ((w92VarG.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                        wc2 wc2Var2 = null;
                        while (w92VarG != null) {
                            if (w92VarG instanceof v41) {
                                v41 v41Var2 = (v41) w92VarG;
                                int i4 = i2 + 1;
                                if (objArr.length < i4) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i4, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i2] = v41Var2;
                                i2 = i4;
                            } else if ((w92VarG.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0 && (w92VarG instanceof hn0)) {
                                int i5 = 0;
                                for (w92 w92Var3 = null; w92Var3 != null; w92Var3 = w92Var3.g) {
                                    if ((w92Var3.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            w92VarG = w92Var3;
                                        } else {
                                            if (wc2Var2 == null) {
                                                wc2Var2 = new wc2(new w92[16]);
                                            }
                                            if (w92VarG != null) {
                                                wc2Var2.b(w92VarG);
                                                w92VarG = null;
                                            }
                                            wc2Var2.b(w92Var3);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            w92VarG = jg0.g(wc2Var2);
                        }
                    } else {
                        w92VarG = w92VarG.g;
                    }
                }
            }
        }
        Arrays.sort(objArr, 0, i2, w41.b);
        int i6 = i2 - 1;
        if (i6 < objArr.length) {
            while (i6 >= 0) {
                v41 v41Var3 = (v41) objArr[i6];
                if (nl1.B(v41Var3) && i(v41Var3, rq0Var)) {
                    return true;
                }
                i6--;
            }
        }
        return false;
    }

    public static final boolean X(v41 v41Var, rq0 rq0Var) {
        Object[] objArr = new v41[16];
        if (!v41Var.b.o) {
            mk1.b("visitChildren called on an unattached node");
        }
        wc2 wc2Var = new wc2(new w92[16]);
        w92 w92Var = v41Var.b;
        w92 w92Var2 = w92Var.g;
        if (w92Var2 == null) {
            jg0.e(wc2Var, w92Var);
        } else {
            wc2Var.b(w92Var2);
        }
        int i2 = 0;
        while (true) {
            int i3 = wc2Var.c;
            if (i3 == 0) {
                break;
            }
            w92 w92VarG = (w92) wc2Var.l(i3 - 1);
            if ((w92VarG.e & UserMetadata.MAX_ATTRIBUTE_SIZE) == 0) {
                jg0.e(wc2Var, w92VarG);
            } else {
                while (true) {
                    if (w92VarG == null) {
                        break;
                    }
                    if ((w92VarG.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                        wc2 wc2Var2 = null;
                        while (w92VarG != null) {
                            if (w92VarG instanceof v41) {
                                v41 v41Var2 = (v41) w92VarG;
                                int i4 = i2 + 1;
                                if (objArr.length < i4) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i4, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i2] = v41Var2;
                                i2 = i4;
                            } else if ((w92VarG.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0 && (w92VarG instanceof hn0)) {
                                int i5 = 0;
                                for (w92 w92Var3 = null; w92Var3 != null; w92Var3 = w92Var3.g) {
                                    if ((w92Var3.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            w92VarG = w92Var3;
                                        } else {
                                            if (wc2Var2 == null) {
                                                wc2Var2 = new wc2(new w92[16]);
                                            }
                                            if (w92VarG != null) {
                                                wc2Var2.b(w92VarG);
                                                w92VarG = null;
                                            }
                                            wc2Var2.b(w92Var3);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            w92VarG = jg0.g(wc2Var2);
                        }
                    } else {
                        w92VarG = w92VarG.g;
                    }
                }
            }
        }
        Arrays.sort(objArr, 0, i2, w41.b);
        for (int i6 = 0; i6 < i2; i6++) {
            v41 v41Var3 = (v41) objArr[i6];
            if (nl1.B(v41Var3) && y(v41Var3, rq0Var)) {
                return true;
            }
        }
        return false;
    }

    public static final void Y(float[] fArr) {
        if (fArr.length < 16) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 1.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = 0.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 1.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013f A[EDGE_INSN: B:86:0x013f->B:80:0x013f BREAK  A[LOOP:0: B:3:0x0002->B:89:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[LOOP:0: B:3:0x0002->B:89:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v17, types: [java.lang.reflect.Type[]] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r12v3, types: [gd1] */
    /* JADX WARN: Type inference failed for: r12v4, types: [gd1] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.reflect.Type Z(java.lang.reflect.Type r10, java.lang.Class r11, java.lang.reflect.Type r12, java.util.HashMap r13) {
        /*
            Method dump skipped, instruction units count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg0.Z(java.lang.reflect.Type, java.lang.Class, java.lang.reflect.Type, java.util.HashMap):java.lang.reflect.Type");
    }

    public static void a(String str) {
        sp3 sp3Var = fp0.a;
        fp0.b("4: ".concat(str), null);
    }

    public static void a0(TextView textView, int i2) {
        if (i2 < 0) {
            m23.h();
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            be0.r(textView, i2);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), i2 + i3, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static final void b(TextView textView, Animator animator) {
        WeakHashMap weakHashMap = ey2.b;
        if (weakHashMap.containsKey(textView)) {
            Object obj = weakHashMap.get(textView);
            if (obj == null) {
                um1.v();
                throw null;
            }
            List list = (List) obj;
            list.remove(animator);
            if (list.isEmpty()) {
                weakHashMap.remove(textView);
            }
        }
    }

    public static void b0(TextView textView, int i2) {
        if (i2 < 0) {
            m23.h();
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i2 - i3);
        }
    }

    public static final int c(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' <= c2 && c2 < 'G') {
            return c2 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c2);
    }

    public static void c0(TextView textView, int i2) {
        if (i2 < 0) {
            m23.h();
            return;
        }
        if (i2 != textView.getPaint().getFontMetricsInt(null)) {
            textView.setLineSpacing(i2 - r0, 1.0f);
        }
    }

    public static final void d(TextView textView) {
        textView.getClass();
        WeakHashMap weakHashMap = ey2.a;
        if (weakHashMap.containsKey(textView)) {
            Object obj = weakHashMap.get(textView);
            if (obj == null) {
                um1.v();
                throw null;
            }
            ColorStateList colorStateList = ((tx3) obj).a;
            if (colorStateList != null) {
                textView.setTextColor(colorStateList);
            } else {
                textView.setTextColor(0);
            }
        }
    }

    public static final lh4 d0(np1 np1Var, ng3 ng3Var) {
        ng3Var.getClass();
        n52 n52VarE = ng3Var.e();
        if (n52VarE instanceof tt2) {
            return lh4.f;
        }
        if (um1.d(n52VarE, ls3.h)) {
            return lh4.d;
        }
        if (!um1.d(n52VarE, ls3.i)) {
            return lh4.c;
        }
        ng3 ng3VarL = l(ng3Var.i(0), np1Var.b);
        n52 n52VarE2 = ng3VarL.e();
        if ((n52VarE2 instanceof xw2) || um1.d(n52VarE2, qg3.h)) {
            return lh4.e;
        }
        np1Var.a.getClass();
        throw a74.b(ng3VarL);
    }

    public static final void e(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException("index (" + i2 + ") is out of bound of [0, " + i3 + ')');
        }
    }

    public static final void e0(int i2, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("Error code: " + i2);
        sb.append(", message: ".concat(str));
        throw new SQLException(sb.toString());
    }

    public static void f(Throwable th, Throwable th2) {
        th.getClass();
        th2.getClass();
        if (th != th2) {
            Integer num = vn1.a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = xs2.a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static String f0(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static final void g(TextView textView, SpannableString spannableString) {
        int colorForState;
        textView.getClass();
        j(textView);
        WeakHashMap weakHashMap = ey2.a;
        Object obj = weakHashMap.get(textView);
        if (obj == null) {
            um1.v();
            throw null;
        }
        Object obj2 = weakHashMap.get(textView);
        if (obj2 == null) {
            um1.v();
            throw null;
        }
        tx3 tx3Var = (tx3) obj2;
        if (tx3Var.a != null) {
            int[] drawableState = textView.getDrawableState();
            ColorStateList colorStateList = tx3Var.a;
            if (colorStateList == null) {
                um1.v();
                throw null;
            }
            colorForState = colorStateList.getColorForState(drawableState, -16777216);
        } else {
            colorForState = 0;
        }
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(textView, "textColor", x60.f(colorForState, 0), colorForState);
        objectAnimatorOfInt.setDuration(150L);
        objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
        objectAnimatorOfInt.addListener(new yp(1, textView));
        objectAnimatorOfInt.start();
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(textView, "textColor", colorForState, x60.f(colorForState, 0));
        objectAnimatorOfInt2.setDuration(150L);
        objectAnimatorOfInt2.setEvaluator(new ArgbEvaluator());
        objectAnimatorOfInt2.addListener(new wx(textView, spannableString, objectAnimatorOfInt));
        objectAnimatorOfInt2.start();
    }

    public static ActionMode.Callback g0(ActionMode.Callback callback) {
        return (!(callback instanceof vy3) || Build.VERSION.SDK_INT < 26) ? callback : ((vy3) callback).a;
    }

    public static final boolean h(fr3 fr3Var, int i2, c2 c2Var, boolean z) {
        boolean z2;
        synchronized (f) {
            try {
                int i3 = fr3Var.d;
                if (i3 == i2) {
                    fr3Var.c = c2Var;
                    z2 = true;
                    if (z) {
                        fr3Var.e++;
                    }
                    fr3Var.d = i3 + 1;
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public static ActionMode.Callback h0(ActionMode.Callback callback, TextView textView) {
        int i2 = Build.VERSION.SDK_INT;
        return (i2 < 26 || i2 > 27 || (callback instanceof vy3) || callback == null) ? callback : new vy3(callback, textView);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0076 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean i(defpackage.v41 r7, defpackage.rq0 r8) {
        /*
            t41 r0 = r7.d0()
            int r0 = r0.ordinal()
            if (r0 == 0) goto L81
            r1 = 3
            r2 = 0
            r3 = 2
            r4 = 1
            if (r0 == r4) goto L35
            if (r0 == r3) goto L81
            if (r0 != r1) goto L31
            boolean r0 = W(r7, r8)
            if (r0 != 0) goto L77
            r41 r0 = r7.b0()
            boolean r0 = r0.a
            if (r0 == 0) goto L2d
            java.lang.Object r7 = r8.invoke(r7)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            goto L2e
        L2d:
            r7 = r2
        L2e:
            if (r7 == 0) goto L76
            goto L77
        L31:
            defpackage.ki4.a()
            return r2
        L35:
            v41 r0 = defpackage.nl1.u(r7)
            java.lang.String r5 = "ActiveParent must have a focusedChild"
            if (r0 == 0) goto L7d
            t41 r6 = r0.d0()
            int r6 = r6.ordinal()
            if (r6 == 0) goto L78
            if (r6 == r4) goto L55
            if (r6 == r3) goto L78
            if (r6 == r1) goto L51
            defpackage.ki4.a()
            return r2
        L51:
            defpackage.xw.p(r5)
            return r2
        L55:
            boolean r1 = i(r0, r8)
            if (r1 != 0) goto L77
            boolean r7 = z(r7, r0, r3, r8)
            if (r7 != 0) goto L77
            r41 r7 = r0.b0()
            boolean r7 = r7.a
            if (r7 == 0) goto L76
            java.lang.Object r7 = r8.invoke(r0)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L76
            goto L77
        L76:
            return r2
        L77:
            return r4
        L78:
            boolean r7 = z(r7, r0, r3, r8)
            return r7
        L7d:
            defpackage.xw.p(r5)
            return r2
        L81:
            boolean r7 = W(r7, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg0.i(v41, rq0):boolean");
    }

    public static c45 i0(a35 a35Var, k24 k24Var, ArrayList arrayList, boolean z) {
        c45 c45VarF;
        q74.i0("reduce", 1, arrayList);
        q74.j0("reduce", 2, arrayList);
        c45 c45VarU = ((ps3) k24Var.c).u(k24Var, (c45) arrayList.get(0));
        if (!(c45VarU instanceof p35)) {
            xw.l("Callback should be a method");
            return null;
        }
        if (arrayList.size() == 2) {
            c45VarF = ((ps3) k24Var.c).u(k24Var, (c45) arrayList.get(1));
            if (c45VarF instanceof i35) {
                xw.l("Failed to parse initial value");
                return null;
            }
        } else {
            if (a35Var.t() == 0) {
                xw.p("Empty array with no initial value error");
                return null;
            }
            c45VarF = null;
        }
        p35 p35Var = (p35) c45VarU;
        int iT = a35Var.t();
        int i2 = z ? 0 : iT - 1;
        int i3 = z ? iT - 1 : 0;
        int i4 = true == z ? 1 : -1;
        if (c45VarF == null) {
            c45VarF = a35Var.u(i2);
            i2 += i4;
        }
        while ((i3 - i2) * i4 >= 0) {
            if (a35Var.w(i2)) {
                c45VarF = p35Var.f(k24Var, Arrays.asList(c45VarF, a35Var.u(i2), new m35(Double.valueOf(i2)), a35Var));
                if (c45VarF instanceof i35) {
                    xw.p("Reduce operation failed");
                    return null;
                }
                i2 += i4;
            } else {
                i2 += i4;
            }
        }
        return c45VarF;
    }

    public static final void j(TextView textView) {
        textView.getClass();
        WeakHashMap weakHashMap = ey2.b;
        if (weakHashMap.containsKey(textView)) {
            Object obj = weakHashMap.get(textView);
            if (obj == null) {
                um1.v();
                throw null;
            }
            obj.getClass();
            ArrayList arrayList = new ArrayList((List) obj);
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                ((Animator) obj2).cancel();
            }
            ey2.b.remove(textView);
        }
    }

    public static a35 j0(a35 a35Var, k24 k24Var, a45 a45Var, Boolean bool, Boolean bool2) {
        a35 a35Var2 = new a35();
        Iterator itS = a35Var.s();
        while (itS.hasNext()) {
            int iIntValue = ((Integer) itS.next()).intValue();
            if (a35Var.w(iIntValue)) {
                c45 c45VarF = a45Var.f(k24Var, Arrays.asList(a35Var.u(iIntValue), new m35(Double.valueOf(iIntValue)), a35Var));
                if (c45VarF.a().equals(bool)) {
                    break;
                }
                if (bool2 == null || c45VarF.a().equals(bool2)) {
                    a35Var2.v(iIntValue, c45VarF);
                }
            }
        }
        return a35Var2;
    }

    public static Type k(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new ed1(k(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new fd1(parameterizedType.getOwnerType(), (Class) parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new ed1(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new gd1(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    public static final ng3 l(ng3 ng3Var, m51 m51Var) {
        ng3Var.getClass();
        m51Var.getClass();
        if (!um1.d(ng3Var.e(), qg3.g)) {
            return ng3Var.isInline() ? l(ng3Var.i(0), m51Var) : ng3Var;
        }
        ll0.u(ng3Var);
        return ng3Var;
    }

    public static void m(String str) {
        if (str.length() <= 0) {
            xw.l("name is empty");
            return;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if ('!' > cCharAt || cCharAt >= 127) {
                xw.o(k74.g("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i2), str));
                return;
            }
        }
    }

    public static void n(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            xw.l("Primitive type is not allowed");
        }
    }

    public static void o(String str, String str2) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                xw.o(k74.g("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i2), str2).concat(k74.o(str2) ? "" : ": ".concat(str)));
                return;
            }
        }
    }

    public static float[] p() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static rw2 q(k8 k8Var) {
        gj2 gj2Var = k8Var.p;
        byte[] bArrB = ((my) gj2Var.a).b();
        sw2 sw2Var = new sw2();
        t74.a(bArrB.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArrB, "AES");
        if (!s82.f(1)) {
            ki4.s("Can not use AES-CMAC in FIPS-mode.");
            throw null;
        }
        Cipher cipher = (Cipher) sw2.a.get();
        cipher.init(1, secretKeySpec);
        t83.j(t83.j(cipher.doFinal(new byte[16])));
        try {
            Provider providerI = nl1.I();
            if (providerI == null) {
                throw new GeneralSecurityException("Conscrypt not available");
            }
            Mac.getInstance("AESCMAC", providerI);
            return new u11(sw2Var, new m51(((my) gj2Var.a).b(), providerI));
        } catch (GeneralSecurityException unused) {
            return sw2Var;
        }
    }

    public static final wc2 s() {
        jo2 jo2Var = mo3.b;
        wc2 wc2Var = (wc2) jo2Var.get();
        if (wc2Var != null) {
            return wc2Var;
        }
        wc2 wc2Var2 = new wc2(new p90[0]);
        jo2Var.C(wc2Var2);
        return wc2Var2;
    }

    public static void t(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            c80 c80Var = (c80) obj;
            qj0 qj0Var = new qj0(c80Var);
            for (kz2 kz2Var : c80Var.b) {
                boolean z = c80Var.e == 0;
                rj0 rj0Var = new rj0(kz2Var, !z);
                if (!map.containsKey(rj0Var)) {
                    map.put(rj0Var, new HashSet());
                }
                Set set = (Set) map.get(rj0Var);
                if (!set.isEmpty() && z) {
                    m23.r(kz2Var, ".", "Multiple components provide ");
                    return;
                }
                set.add(qj0Var);
            }
        }
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            for (qj0 qj0Var2 : (Set) it.next()) {
                for (yn0 yn0Var : qj0Var2.a.c) {
                    if (yn0Var.c == 0) {
                        Set<qj0> set2 = (Set) map.get(new rj0(yn0Var.a, yn0Var.b == 2));
                        if (set2 != null) {
                            for (qj0 qj0Var3 : set2) {
                                qj0Var2.b.add(qj0Var3);
                                qj0Var3.c.add(qj0Var2);
                            }
                        }
                    }
                }
            }
        }
        HashSet<qj0> hashSet = new HashSet();
        Iterator it2 = map.values().iterator();
        while (it2.hasNext()) {
            hashSet.addAll((Set) it2.next());
        }
        HashSet hashSet2 = new HashSet();
        for (qj0 qj0Var4 : hashSet) {
            if (qj0Var4.c.isEmpty()) {
                hashSet2.add(qj0Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            qj0 qj0Var5 = (qj0) hashSet2.iterator().next();
            hashSet2.remove(qj0Var5);
            i2++;
            for (qj0 qj0Var6 : qj0Var5.b) {
                qj0Var6.c.remove(qj0Var5);
                if (qj0Var6.c.isEmpty()) {
                    hashSet2.add(qj0Var6);
                }
            }
        }
        if (i2 == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (qj0 qj0Var7 : hashSet) {
            if (!qj0Var7.c.isEmpty() && !qj0Var7.b.isEmpty()) {
                arrayList2.add(qj0Var7.a);
            }
        }
        throw new ao0("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }

    public static boolean u(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return Objects.equals(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return u(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return Objects.equals(typeVariable.getGenericDeclaration(), typeVariable2.getGenericDeclaration()) && typeVariable.getName().equals(typeVariable2.getName());
    }

    public static final void v(lb3 lb3Var, String str) throws Exception {
        lb3Var.getClass();
        rb3 rb3VarR = lb3Var.R(str);
        try {
            rb3VarR.N();
            rj2.k(rb3VarR, null);
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    public static Method w(Method[] methodArr, String str, Class... clsArr) throws NoSuchMethodException {
        Method method;
        int length = methodArr.length;
        boolean z = false;
        int i2 = 0;
        loop0: while (true) {
            if (i2 >= length) {
                method = null;
                break;
            }
            method = methodArr[i2];
            if (str.equals(method.getName()) || is3.K(method.getName(), str.concat("-"), z)) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                Class<?>[] clsArr2 = (Class[]) Arrays.copyOf(clsArr, clsArr.length);
                if (parameterTypes.length == clsArr2.length) {
                    ArrayList arrayList = new ArrayList(parameterTypes.length);
                    int length2 = parameterTypes.length;
                    boolean z2 = z;
                    ?? r12 = z2;
                    for (?? r11 = z2; r11 < length2; r11++) {
                        Class<?> cls = parameterTypes[r11];
                        int i3 = r12 + 1;
                        Class<?> cls2 = clsArr2[r12];
                        cls.getClass();
                        u30 u30VarA = x33.a(cls);
                        cls2.getClass();
                        arrayList.add(Boolean.valueOf(u30VarA.equals(x33.a(cls2)) || cls.isAssignableFrom(cls2)));
                        r12 = i3;
                    }
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList.get(i4);
                            i4++;
                            if (!((Boolean) obj).booleanValue()) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                continue;
            }
            i2++;
            z = false;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodException(str.concat(" not found"));
    }

    public static Method x(Class cls, String str, Object... objArr) {
        ArrayList arrayList = new ArrayList();
        int length = objArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            Class<?> cls2 = obj != null ? obj.getClass() : null;
            if (cls2 != null) {
                arrayList.add(cls2);
            }
            i2++;
        }
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        try {
            try {
                int length2 = clsArr.length;
                int iCeil = length2 == 0 ? 1 : (int) Math.ceil(((double) length2) / 10.0d);
                Class cls3 = Integer.TYPE;
                yl1 yl1VarQ = ll0.Q(0, iCeil);
                ArrayList arrayList2 = new ArrayList(m50.E(yl1VarQ, 10));
                Iterator it = yl1VarQ.iterator();
                while (((xl1) it).c) {
                    ((xl1) it).nextInt();
                    arrayList2.add(cls3);
                }
                Class[] clsArr2 = (Class[]) arrayList2.toArray(new Class[0]);
                Method[] declaredMethods = cls.getDeclaredMethods();
                eg egVar = new eg();
                ArrayList arrayList3 = egVar.a;
                egVar.a(clsArr);
                arrayList3.add(q90.class);
                egVar.a(clsArr2);
                return w(declaredMethods, str, (Class[]) arrayList3.toArray(new Class[arrayList3.size()]));
            } catch (ReflectiveOperationException unused) {
                return null;
            }
        } catch (ReflectiveOperationException unused2) {
            for (Method method : cls.getDeclaredMethods()) {
                if (!um1.d(method.getName(), str)) {
                    if (!is3.K(method.getName(), str + '-', false)) {
                    }
                }
                return method;
            }
            return null;
        }
    }

    public static final boolean y(v41 v41Var, rq0 rq0Var) {
        int iOrdinal = v41Var.d0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                v41 v41VarU = nl1.u(v41Var);
                if (v41VarU != null) {
                    return y(v41VarU, rq0Var) || z(v41Var, v41VarU, 1, rq0Var);
                }
                xw.p("ActiveParent must have a focusedChild");
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return v41Var.b0().a ? ((Boolean) rq0Var.invoke(v41Var)).booleanValue() : X(v41Var, rq0Var);
                }
                ki4.a();
                return false;
            }
        }
        return X(v41Var, rq0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x00fa, code lost:
    
        r13 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0195 A[EDGE_INSN: B:158:0x0195->B:127:0x0195 BREAK  A[LOOP:5: B:89:0x012a->B:163:0x012a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean z(defpackage.v41 r12, defpackage.v41 r13, int r14, defpackage.rq0 r15) {
        /*
            Method dump skipped, instruction units count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg0.z(v41, v41, int, rq0):boolean");
    }

    public abstract int V(byte[] bArr, int i2, int i3);

    public abstract String r(byte[] bArr, int i2, int i3);
}
