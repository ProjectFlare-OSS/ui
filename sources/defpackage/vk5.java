package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowManager;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.R;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vk5 {
    public static UserManager a = null;
    public static volatile boolean b = false;
    public static final m51 c = new m51(25);
    public static final ii4 d = new ii4(15);
    public static final z14 e = new z14(10);
    public static int f = 2;

    public static final void A(View view, WindowManager windowManager) {
        windowManager.getClass();
        if (view == null) {
            Log.e("WindowUtil", "Trying to remove null view from window");
        } else if (v(view)) {
            windowManager.removeView(view);
        } else {
            Log.e("WindowUtil", "Trying to update view not attached to window");
        }
    }

    public static void B(zn3 zn3Var, zn3 zn3Var2, q81 q81Var) {
        if (zn3Var != zn3Var2) {
            zn3Var2.getClass();
            zn3.q(zn3Var);
            zn3Var2.c();
        } else if (zn3Var instanceof o24) {
            ((o24) zn3Var).r = q81Var;
        } else if (zn3Var instanceof p24) {
            ((p24) zn3Var).h = q81Var;
        } else {
            zz0.r(zn3Var, "Non-transparent snapshot was reused: ");
        }
    }

    public static void C(View view, j52 j52Var) {
        qu0 qu0Var = j52Var.b.b;
        if (qu0Var == null || !qu0Var.a) {
            return;
        }
        float elevation = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            elevation += ((View) parent).getElevation();
        }
        h52 h52Var = j52Var.b;
        if (h52Var.m != elevation) {
            h52Var.m = elevation;
            j52Var.D();
        }
    }

    public static String D(int i) {
        switch (i) {
            case 0:
                return "NOT_STARTED";
            case 1:
                return "STARTED";
            case 2:
                return "REDIRECT_RECEIVED";
            case 3:
                return "AWAITING_FOLLOW_REDIRECT";
            case 4:
                return "AWAITING_READ";
            case 5:
                return "READING";
            case 6:
                return "ERROR";
            case 7:
                return "COMPLETE";
            case 8:
                return "CANCELLED";
            default:
                xw.l(pk4.k(i, "Unknown state "));
                return null;
        }
    }

    public static final void E(View view, WindowManager.LayoutParams layoutParams, WindowManager windowManager) {
        layoutParams.getClass();
        windowManager.getClass();
        if (view == null) {
            Log.e("WindowUtil", "Trying to update null view in window");
        } else if (v(view)) {
            windowManager.updateViewLayout(view, layoutParams);
        } else {
            Log.e("WindowUtil", "Trying to update view not attached to window");
        }
    }

    public static final void F(List list, List list2) {
        if (list2 == null) {
            if (list.size() >= 2) {
                return;
            }
            xw.l("colors must have length of at least 2 if colorStops is omitted.");
        } else {
            if (list.size() == list2.size()) {
                return;
            }
            xw.l("colors and colorStops arguments must have equal length.");
        }
    }

    public static String G(Context context, String str) {
        n95.j(context);
        Resources resources = context.getResources();
        if (TextUtils.isEmpty(str)) {
            str = ei4.D(context);
        }
        int identifier = resources.getIdentifier("google_app_id", "string", str);
        if (identifier == 0) {
            return null;
        }
        try {
            return resources.getString(identifier);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    public static String H(String str, String[] strArr, String[] strArr2) {
        int iMin = Math.min(strArr.length, strArr2.length);
        for (int i = 0; i < iMin; i++) {
            String str2 = strArr[i];
            if ((str == null && str2 == null) || (str != null && str.equals(str2))) {
                return strArr2[i];
            }
        }
        return null;
    }

    public static final void a(x92 x92Var, final float f2, k01 k01Var, final q81 q81Var, q90 q90Var, final int i) {
        boolean z;
        k01 k01Var2;
        x92 x92Var2;
        Object o01Var;
        mq2 mq2Var;
        xp2 xp2Var;
        x13 x13VarR;
        q90Var.O(1245138548);
        Object objW = q90Var.w();
        int i2 = 1;
        if ((objW instanceof Float) && f2 == ((Number) objW).floatValue()) {
            z = false;
        } else {
            q90Var.X(Float.valueOf(f2));
            z = true;
        }
        int i3 = i | (z ? 32 : 16) | (q90Var.c(k01Var) ? 256 : UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
        if (q90Var.G(i3 & 1, (i3 & 147) != 146)) {
            q90Var.K(-127, null, 0, null);
            if ((i & 1) != 0) {
                if (!((q90Var.t() && !q90Var.w && ((x13VarR = q90Var.r()) == null || (x13VarR.b & 4) == 0)) ? false : true)) {
                    q90Var.J();
                }
            }
            q90Var.l(false);
            x13 x13VarR2 = q90Var.r();
            if (x13VarR2 != null) {
                int i4 = x13VarR2.b;
                if ((i4 & 1) != 0) {
                    x13VarR2.b = i4 | 2;
                }
            }
            Object objE = q90Var.E();
            Object obj = l90.a;
            if (objE == obj) {
                Object xp2Var2 = new xp2(ll0.n(f2, 0.0f, 1.0f));
                q90Var.W(xp2Var2);
                objE = xp2Var2;
            }
            xp2 xp2Var3 = (xp2) objE;
            int i5 = (i3 & 896) ^ 384;
            boolean z2 = (i5 > 256 && q90Var.c(k01Var)) || (i3 & 384) == 256;
            Object objE2 = q90Var.E();
            if (z2 || objE2 == obj) {
                objE2 = new mq2(k01Var);
                q90Var.W(objE2);
            }
            mq2 mq2Var2 = (mq2) objE2;
            Object objE3 = q90Var.E();
            if (objE3 == obj) {
                objE3 = new xp2(0.0f);
                q90Var.W(objE3);
            }
            xp2 xp2Var4 = (xp2) objE3;
            Object objE4 = q90Var.E();
            if (objE4 == obj) {
                Object xp2Var5 = new xp2(xp2Var3.h());
                q90Var.W(xp2Var5);
                objE4 = xp2Var5;
            }
            xp2 xp2Var6 = (xp2) objE4;
            Object objE5 = q90Var.E();
            if (objE5 == obj) {
                objE5 = sg0.L(Boolean.TRUE);
                q90Var.W(objE5);
            }
            sc2 sc2Var = (sc2) objE5;
            boolean z3 = (i5 > 256 && q90Var.c(k01Var)) || (i3 & 384) == 256;
            Object objE6 = q90Var.E();
            if (z3 || objE6 == obj) {
                objE6 = new q01(k01Var);
                q90Var.W(objE6);
            }
            Object obj2 = (q01) objE6;
            Float fValueOf = Float.valueOf(f2);
            boolean z4 = (i3 & 112) == 32;
            Object objE7 = q90Var.E();
            if (z4 || objE7 == obj) {
                objE7 = new n01(f2, xp2Var3, null);
                q90Var.W(objE7);
            }
            d55.b(q90Var, (e91) objE7, fValueOf);
            Object obj3 = (bw1) q90Var.f(jz1.a);
            boolean zD = q90Var.d(obj3);
            Object objE8 = q90Var.E();
            if (zD || objE8 == obj) {
                objE8 = new i(i2, obj3, sc2Var);
                q90Var.W(objE8);
            }
            d55.a(obj3, (q81) objE8, q90Var);
            Object obj4 = (Boolean) sc2Var.getValue();
            obj4.getClass();
            boolean zC = ((i5 > 256 && q90Var.c(k01Var)) || (i3 & 384) == 256) | q90Var.c(mq2Var2);
            Object objE9 = q90Var.E();
            if (zC || objE9 == obj) {
                k01Var2 = k01Var;
                mq2Var = mq2Var2;
                o01Var = new o01(k01Var2, mq2Var, sc2Var, xp2Var4, xp2Var3, xp2Var6, null);
                xp2Var = xp2Var3;
                q90Var.W(o01Var);
            } else {
                k01Var2 = k01Var;
                o01Var = objE9;
                xp2Var = xp2Var3;
                mq2Var = mq2Var2;
            }
            e91 e91Var = (e91) o01Var;
            ye0 ye0Var = q90Var.Q;
            boolean zC2 = q90Var.c(k01Var2) | q90Var.c(obj4);
            Object objE10 = q90Var.E();
            if (zC2 || objE10 == obj) {
                objE10 = new ot1(ye0Var, e91Var);
                q90Var.W(objE10);
            }
            x92Var2 = x92Var;
            x92 x92VarG = a74.G(x92Var2, k01Var2.a);
            float f3 = k01Var2.b;
            x92 x92VarC = x92VarG.c(new fm3(0.0f, f3, 0.0f, f3, 5));
            u52 u52VarC = pw.c(tx.c, false);
            int iHashCode = Long.hashCode(q90Var.S);
            zr2 zr2VarH = q90Var.h();
            x92 x92VarV = jw.v(q90Var, x92VarC);
            i90.a.getClass();
            o81 o81Var = h90.b;
            q90Var.P();
            if (q90Var.R) {
                q90Var.g(o81Var);
            } else {
                q90Var.Z();
            }
            k85.D(q90Var, h90.e, u52VarC);
            k85.D(q90Var, h90.d, zr2VarH);
            k85.r(q90Var, Integer.valueOf(iHashCode), h90.f);
            k85.y(q90Var, h90.g);
            k85.D(q90Var, h90.c, x92VarV);
            e01 e01Var = a74.c;
            boolean zD2 = q90Var.d(obj2) | q90Var.c(mq2Var);
            Object objE11 = q90Var.E();
            if (zD2 || objE11 == obj) {
                Object dj0Var = new dj0(obj2, mq2Var, xp2Var, xp2Var4, 2);
                q90Var.W(dj0Var);
                objE11 = dj0Var;
            }
            ow.a(e01Var, (q81) objE11, q90Var, 6);
            q90Var.l(true);
            boolean zC3 = q90Var.c(mq2Var);
            Object objE12 = q90Var.E();
            if (zC3 || objE12 == obj) {
                objE12 = new h(11, mq2Var);
                q90Var.W(objE12);
            }
            d55.a(y44.a, (q81) objE12, q90Var);
        } else {
            k01Var2 = k01Var;
            x92Var2 = x92Var;
            q90Var.J();
        }
        x13 x13VarM = q90Var.m();
        if (x13VarM != null) {
            final x92 x92Var3 = x92Var2;
            final k01 k01Var3 = k01Var2;
            x13VarM.d = new e91(f2, k01Var3, q81Var, i) { // from class: l01
                public final /* synthetic */ float b;
                public final /* synthetic */ k01 c;
                public final /* synthetic */ q81 d;

                @Override // defpackage.e91
                public final Object invoke(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    int iP = nl1.P(7);
                    vk5.a(this.a, this.b, this.c, this.d, (q90) obj5, iP);
                    return y44.a;
                }
            };
        }
    }

    public static final e93 b(float f2, float f3, float f4, float f5, long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2)));
        return new e93(f2, f3, f4, f5, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits);
    }

    public static String c(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility == 8) {
            return "viewGone";
        }
        if (visibility == 4) {
            return "viewInvisible";
        }
        if (visibility != 0) {
            return "viewNotVisible";
        }
        if (view.getAlpha() == 0.0f) {
            return "viewAlphaZero";
        }
        return null;
    }

    public static final void d(View view, WindowManager.LayoutParams layoutParams, WindowManager windowManager) {
        layoutParams.getClass();
        windowManager.getClass();
        if (view == null) {
            Log.e("WindowUtil", "Trying to add null view to window");
        } else if (v(view)) {
            Log.e("WindowUtil", "Trying to add view already attached to window");
        } else {
            windowManager.addView(view, layoutParams);
        }
    }

    public static void e(Object obj, String str) {
        if (obj != null) {
            return;
        }
        ki4.q(str);
    }

    public static int f(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static final int g(List list) {
        int i = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            return 0;
        }
        int size = list.size() - 1;
        for (int i2 = 1; i2 < size; i2++) {
            if (s50.d(((s50) list.get(i2)).a) == 0.0f) {
                i++;
            }
        }
        return i;
    }

    public static Handler h(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return be0.b(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e2) {
            e = e2;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e3) {
            e = e3;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e4) {
            e = e4;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e5) {
            Throwable cause = e5.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            zz0.m(cause);
            return null;
        }
    }

    public static rj2 i(int i) {
        return i != 0 ? i != 1 ? new j93() : new nj0() : new j93();
    }

    public static ji0 j(Context context) {
        context.getClass();
        Resources resources = context.getResources();
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(R.array.default_custom_style_gradient_accent_colors);
        typedArrayObtainTypedArray.getClass();
        int[] iArr = new int[typedArrayObtainTypedArray.length()];
        int length = typedArrayObtainTypedArray.length();
        for (int i = 0; i < length; i++) {
            iArr[i] = typedArrayObtainTypedArray.getColor(i, 0);
        }
        typedArrayObtainTypedArray.recycle();
        String str = bi0.b;
        int integer = resources.getInteger(R.integer.default_custom_style_slider_length);
        int integer2 = resources.getInteger(R.integer.default_custom_style_slider_thickness);
        String string = context.getString(R.string.default_custom_style_slider_type);
        int integer3 = resources.getInteger(R.integer.default_custom_style_slider_corner_radius);
        String string2 = context.getString(R.string.default_custom_style_accent_color_type);
        int color = context.getColor(R.color.default_custom_style_primary_accent_color);
        String string3 = context.getString(R.string.default_custom_style_accent_gradient_type);
        long integer4 = resources.getInteger(R.integer.default_custom_style_accent_gradient_speed);
        String string4 = resources.getString(R.string.default_custom_style_slider_direction);
        int color2 = context.getColor(R.color.default_custom_style_thumb_color);
        boolean z = resources.getBoolean(R.bool.default_custom_style_slider_jump_to_touch);
        float integer5 = resources.getInteger(R.integer.default_custom_style_slider_wave_velocity);
        int integer6 = resources.getInteger(R.integer.default_custom_style_slider_wave_height);
        int integer7 = resources.getInteger(R.integer.default_custom_style_slider_wave_number);
        boolean z2 = resources.getBoolean(R.bool.default_custom_style_slider_wave_particles);
        boolean z3 = resources.getBoolean(R.bool.default_custom_style_slider_fire_particles);
        String string5 = context.getString(R.string.value_custom_style_wrapper_item_icon);
        string5.getClass();
        String string6 = context.getString(R.string.default_custom_style_expand_btn_position);
        boolean z4 = resources.getBoolean(R.bool.default_custom_style_accent_icons);
        String string7 = context.getString(R.string.default_custom_style_panel_position);
        return new ji0(157, integer, integer2, string, integer3, string2, color, iArr, string3, integer4, string4, 0, 0, color2, 0, 1.4f, 1.0f, 1.0f, Boolean.valueOf(z), integer5, integer6, integer7, Boolean.valueOf(z2), Boolean.valueOf(z3), resources.getInteger(R.integer.default_custom_style_wrapper_thickness), resources.getInteger(R.integer.default_custom_style_wrapper_spacing), new String[0], new String[0], new String[0], new String[]{string5}, new String[0], string6, z4, resources.getInteger(R.integer.default_custom_style_panel_corner_radius), string7, "vertical", context.getColor(R.color.default_custom_style_panel_background_color), context.getString(R.string.default_custom_style_wrappers_layout_type), bi0.a, 2, 2000, true, "slide_fade", str, str, str, str, str, str, str, str, str);
    }

    public static zn3 k() {
        return (zn3) fo3.b.get();
    }

    public static Set l() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static ArrayList m(Class cls) {
        ArrayList arrayList = new ArrayList();
        Field[] declaredFields = ji0.class.getDeclaredFields();
        declaredFields.getClass();
        for (Field field : declaredFields) {
            if (field.isAnnotationPresent(cls)) {
                Annotation annotation = field.getAnnotation(wg3.class);
                annotation.getClass();
                arrayList.add(((wg3) annotation).value());
            }
        }
        return arrayList;
    }

    public static final er1 q(er1 er1Var) {
        er1Var.getClass();
        return er1Var.d().c() ? er1Var : new qg2(er1Var);
    }

    public static boolean t(byte b2) {
        return b2 > -65;
    }

    public static final boolean u(e93 e93Var) {
        long j = e93Var.e;
        return (j >>> 32) == (4294967295L & j) && j == e93Var.f && j == e93Var.g && j == e93Var.h;
    }

    public static final boolean v(View view) {
        view.getClass();
        return view.getParent() != null;
    }

    public static final int[] w(int i, List list) {
        int i2;
        int i3 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            int size = list.size();
            int[] iArr = new int[size];
            while (i3 < size) {
                iArr[i3] = wx4.M(((s50) list.get(i3)).a);
                i3++;
            }
            return iArr;
        }
        int[] iArr2 = new int[list.size() + i];
        int size2 = list.size() - 1;
        int size3 = list.size();
        int i4 = 0;
        while (i3 < size3) {
            long j = ((s50) list.get(i3)).a;
            if (s50.d(j) == 0.0f) {
                if (i3 == 0) {
                    i2 = i4 + 1;
                    iArr2[i4] = wx4.M(s50.b(((s50) list.get(1)).a, 0.0f));
                } else if (i3 == size2) {
                    i2 = i4 + 1;
                    iArr2[i4] = wx4.M(s50.b(((s50) list.get(i3 - 1)).a, 0.0f));
                } else {
                    int i5 = i4 + 1;
                    iArr2[i4] = wx4.M(s50.b(((s50) list.get(i3 - 1)).a, 0.0f));
                    i4 += 2;
                    iArr2[i5] = wx4.M(s50.b(((s50) list.get(i3 + 1)).a, 0.0f));
                }
                i4 = i2;
            } else {
                iArr2[i4] = wx4.M(j);
                i4++;
            }
            i3++;
        }
        return iArr2;
    }

    public static final float[] x(List list, List list2, int i) {
        int i2 = 0;
        if (i == 0) {
            if (list == null) {
                return null;
            }
            List list3 = list;
            float[] fArr = new float[list3.size()];
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                fArr[i2] = ((Number) it.next()).floatValue();
                i2++;
            }
            return fArr;
        }
        float[] fArr2 = new float[list2.size() + i];
        fArr2[0] = list != null ? ((Number) list.get(0)).floatValue() : 0.0f;
        int size = list2.size() - 1;
        int i3 = 1;
        for (int i4 = 1; i4 < size; i4++) {
            long j = ((s50) list2.get(i4)).a;
            float fFloatValue = list != null ? ((Number) list.get(i4)).floatValue() : i4 / (list2.size() - 1);
            int i5 = i3 + 1;
            fArr2[i3] = fFloatValue;
            if (s50.d(j) == 0.0f) {
                i3 += 2;
                fArr2[i5] = fFloatValue;
            } else {
                i3 = i5;
            }
        }
        fArr2[i3] = list != null ? ((Number) list.get(list2.size() - 1)).floatValue() : 1.0f;
        return fArr2;
    }

    public static Object y(fo0 fo0Var, o81 o81Var) {
        zn3 o24Var;
        zn3 zn3Var = (zn3) fo3.b.get();
        if (zn3Var instanceof o24) {
            o24 o24Var2 = (o24) zn3Var;
            if (o24Var2.t == cf1.r()) {
                q81 q81Var = o24Var2.r;
                q81 q81Var2 = o24Var2.s;
                try {
                    ((o24) zn3Var).r = fo3.k(fo0Var, q81Var, true);
                    ((o24) zn3Var).s = q81Var2;
                    return o81Var.invoke();
                } finally {
                    o24Var2.r = q81Var;
                    o24Var2.s = q81Var2;
                }
            }
        }
        if (zn3Var == null || (zn3Var instanceof rc2)) {
            o24Var = new o24(zn3Var instanceof rc2 ? (rc2) zn3Var : null, fo0Var, null, true, false);
        } else {
            o24Var = zn3Var.u(fo0Var);
        }
        try {
            zn3 zn3VarJ = o24Var.j();
            try {
                Object objInvoke = o81Var.invoke();
                zn3.q(zn3VarJ);
                o24Var.c();
                return objInvoke;
            } catch (Throwable th) {
                zn3.q(zn3VarJ);
                throw th;
            }
        } catch (Throwable th2) {
            o24Var.c();
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void z(w92 w92Var, o81 o81Var) {
        eh2 eh2Var = w92Var.h;
        if (eh2Var == null) {
            eh2Var = new eh2((dh2) w92Var);
            w92Var.h = eh2Var;
        }
        vl2 snapshotObserver = jg0.y(w92Var).getSnapshotObserver();
        snapshotObserver.a.f(eh2Var, yc.x, o81Var);
    }

    public abstract float n(int i);

    public abstract int o(int i);

    public abstract float p(int i);

    public abstract float r(int i, boolean z);

    public abstract float s(int i, boolean z);
}
