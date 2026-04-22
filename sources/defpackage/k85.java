package defpackage;

import ads_mobile_sdk.oq0;
import ads_mobile_sdk.su2;
import android.adservices.topics.EncryptedTopic;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import com.tombayley.volumepanel.R;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k85 {
    public static String a;
    public static final n9 b;
    public static final n9 c;
    public static final z51 d = new z51(23);
    public static final u11 e;
    public static final m51 f;
    public static final ii4 g;
    public static final wv4 h;
    public static final /* synthetic */ int i = 0;

    static {
        int i2 = 7;
        b = new n9("REMOVED_TASK", i2);
        c = new n9("CLOSED_EMPTY", i2);
        int i3 = 24;
        e = new u11(i3);
        f = new m51(i3);
        int i4 = 12;
        g = new ii4(i4);
        h = new wv4(i4);
    }

    public static boolean A(Context context, int i2, boolean z) {
        TypedValue typedValueZ = z(context, i2);
        return (typedValueZ == null || typedValueZ.type != 18) ? z : typedValueZ.data != 0;
    }

    public static int B(Context context) {
        TypedValue typedValueZ = z(context, R.attr.minTouchTargetSize);
        return (int) ((typedValueZ == null || typedValueZ.type != 5) ? context.getResources().getDimension(R.dimen.mtrl_min_touch_target_size) : typedValueZ.getDimension(context.getResources().getDisplayMetrics()));
    }

    public static TypedValue C(View view, int i2) {
        Context context = view.getContext();
        String canonicalName = view.getClass().getCanonicalName();
        TypedValue typedValueZ = z(context, i2);
        if (typedValueZ != null) {
            return typedValueZ;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", canonicalName, context.getResources().getResourceName(i2)));
    }

    public static final void D(q90 q90Var, e91 e91Var, Object obj) {
        if (q90Var.R || !um1.d(q90Var.E(), obj)) {
            q90Var.W(obj);
            q90Var.b(obj, e91Var);
        }
    }

    public static void E(Window window, boolean z) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            q3.f(window, z);
        } else {
            if (i2 >= 30) {
                q3.e(window, z);
                return;
            }
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    public static int F(int i2, float f2) {
        return x60.c(i2) > 0.2d ? x60.b(i2, f2, -16777216) : x60.b(i2, f2, -1);
    }

    public static synchronized String G(Context context) {
        String str;
        try {
            if (a == null) {
                ContentResolver contentResolver = context.getContentResolver();
                String string = contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id");
                if (string == null || yi1.z()) {
                    string = "emulator";
                }
                for (int i2 = 0; i2 < 3; i2++) {
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                        messageDigest.update(string.getBytes());
                        str = String.format("%032X", new BigInteger(1, messageDigest.digest()));
                        break;
                    } catch (ArithmeticException unused) {
                        str = "";
                    } catch (NoSuchAlgorithmException unused2) {
                    }
                }
                str = "";
                a = str;
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static void H(Bundle bundle, Object obj) {
        if (obj instanceof Double) {
            bundle.putDouble("value", ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            bundle.putLong("value", ((Long) obj).longValue());
        } else {
            bundle.putString("value", obj.toString());
        }
    }

    public static Object I(Bundle bundle, String str, Class cls, Object obj) {
        Object obj2 = bundle.get(str);
        if (obj2 == null) {
            return obj;
        }
        if (cls.isAssignableFrom(obj2.getClass())) {
            return obj2;
        }
        String canonicalName = cls.getCanonicalName();
        xw.p(pk4.p(pk4.t("Invalid conditional user property field type. '", str, "' expected [", canonicalName, "] but was ["), obj2.getClass().getCanonicalName(), "]"));
        return null;
    }

    public static final wn0 a(Context context) {
        float f2 = context.getResources().getConfiguration().fontScale;
        float f3 = context.getResources().getDisplayMetrics().density;
        x51 x51VarA = y51.a(f2);
        if (x51VarA == null) {
            x51VarA = new qw1(f2);
        }
        return new wn0(f3, f2, x51VarA);
    }

    public static int b(int i2, int i3, int i4, int i5) {
        return ((i2 + i3) - i4) + i5;
    }

    public static final void c(fq1 fq1Var, oq0 oq0Var, su2 su2Var) {
        fq1Var.u(Long.valueOf(es0.e(su2Var.a)), String.valueOf(oq0Var.getNumber()));
    }

    public static void d(int i2, Object[] objArr) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (objArr[i3] == null) {
                ki4.q(pk4.k(i3, "at index "));
                return;
            }
        }
    }

    public static ua1 e(GetTopicsResponse getTopicsResponse) {
        getTopicsResponse.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = getTopicsResponse.getTopics().iterator();
        while (it.hasNext()) {
            Topic topicK = wf.k(it.next());
            arrayList.add(new f14(topicK.getTopicId(), topicK.getTaxonomyVersion(), topicK.getModelVersion()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = getTopicsResponse.getEncryptedTopics().iterator();
        while (it2.hasNext()) {
            EncryptedTopic encryptedTopicA = va1.a(it2.next());
            byte[] encryptedTopic = encryptedTopicA.getEncryptedTopic();
            encryptedTopic.getClass();
            String keyIdentifier = encryptedTopicA.getKeyIdentifier();
            keyIdentifier.getClass();
            byte[] encapsulatedKey = encryptedTopicA.getEncapsulatedKey();
            encapsulatedKey.getClass();
            arrayList2.add(new mw0(encryptedTopic, keyIdentifier, encapsulatedKey));
        }
        return new ua1(arrayList, arrayList2);
    }

    public static final hc3 f(pb2 pb2Var) {
        LinkedHashMap linkedHashMap = pb2Var.a;
        qc3 qc3Var = (qc3) linkedHashMap.get(d);
        Bundle bundle = null;
        if (qc3Var == null) {
            xw.l("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        za4 za4Var = (za4) linkedHashMap.get(e);
        if (za4Var == null) {
            xw.l("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle2 = (Bundle) linkedHashMap.get(f);
        String str = (String) linkedHashMap.get(dk0.d);
        if (str == null) {
            xw.l("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        nc3 nc3VarB = qc3Var.getSavedStateRegistry().b();
        kc3 kc3Var = nc3VarB instanceof kc3 ? (kc3) nc3VarB : null;
        if (kc3Var == null) {
            xw.p("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap2 = p(za4Var).b;
        hc3 hc3Var = (hc3) linkedHashMap2.get(str);
        if (hc3Var != null) {
            return hc3Var;
        }
        kc3Var.b();
        Bundle bundle3 = kc3Var.c;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = a74.f((gm2[]) Arrays.copyOf(new gm2[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                kc3Var.c = null;
            }
            bundle = bundle4;
        }
        hc3 hc3VarL = jw.l(bundle, bundle2);
        linkedHashMap2.put(str, hc3VarL);
        return hc3VarL;
    }

    public static final void g(qc3 qc3Var) {
        sv1 sv1Var = ((dw1) qc3Var.getLifecycle()).d;
        if (sv1Var != sv1.b && sv1Var != sv1.c) {
            xw.l("Failed requirement.");
        } else if (qc3Var.getSavedStateRegistry().b() == null) {
            kc3 kc3Var = new kc3(qc3Var.getSavedStateRegistry(), (za4) qc3Var);
            qc3Var.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", kc3Var);
            qc3Var.getLifecycle().a(new e23(6, kc3Var));
        }
    }

    public static String h(ky kyVar) {
        StringBuilder sb = new StringBuilder(kyVar.size());
        for (int i2 = 0; i2 < kyVar.size(); i2++) {
            byte b2 = kyVar.b(i2);
            if (b2 == 34) {
                sb.append("\\\"");
            } else if (b2 == 39) {
                sb.append("\\'");
            } else if (b2 != 92) {
                switch (b2) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (b2 < 32 || b2 > 126) {
                            sb.append('\\');
                            sb.append((char) (((b2 >>> 6) & 3) + 48));
                            sb.append((char) (((b2 >>> 3) & 7) + 48));
                            sb.append((char) ((b2 & 7) + 48));
                        } else {
                            sb.append((char) b2);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static String j(String str, jc4 jc4Var) {
        jc4Var.getClass();
        String string = jc4Var.c.getString("sku_cache_price_".concat(str), "");
        return string == null ? "" : string;
    }

    public static ArrayList k(Context context) {
        return ei4.e(Integer.valueOf(context.getColor(R.color.rgb_color_red)), Integer.valueOf(context.getColor(R.color.rgb_color_yellow)), Integer.valueOf(context.getColor(R.color.rgb_color_green)), Integer.valueOf(context.getColor(R.color.rgb_color_cyan)), Integer.valueOf(context.getColor(R.color.rgb_color_blue)), Integer.valueOf(context.getColor(R.color.rgb_color_magenta)));
    }

    public static int l(int i2) {
        return x60.c(i2) > 0.4d ? -16777216 : -1;
    }

    public static long m(Context context) {
        int integer = context.getResources().getInteger(R.integer.default_rgb_anim_speed);
        return ((long) ((context.getResources().getInteger(R.integer.rgb_anim_speed_max) + context.getResources().getInteger(R.integer.rgb_anim_speed_min)) - s82.m(context, 0).getInt(context.getString(R.string.key_rgb_anim_speed), integer))) * 300;
    }

    public static float n(Context context) {
        return d55.o(context, Integer.valueOf(s82.m(context, 0).getInt(context.getString(R.string.key_rgb_border_thickness), context.getResources().getInteger(R.integer.default_rgb_border_thickness))));
    }

    public static ArrayList o(Context context) {
        SharedPreferences sharedPreferencesM = s82.m(context, 0);
        String string = context.getString(R.string.key_rgb_colors);
        string.getClass();
        return um1.o(sharedPreferencesM, string, k(context));
    }

    public static final lc3 p(za4 za4Var) {
        jc3 jc3Var = new jc3();
        dg0 dg0VarC = za4Var instanceof xd1 ? ((xd1) za4Var).c() : cg0.b;
        dg0VarC.getClass();
        ya4 viewModelStore = za4Var.getViewModelStore();
        viewModelStore.getClass();
        return (lc3) new k24(viewModelStore, jc3Var, dg0VarC).b(x33.a(lc3.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static int q(int i2, float f2) {
        return Build.VERSION.SDK_INT >= 26 ? Color.argb(f2, Color.red(i2) / 255.0f, Color.green(i2) / 255.0f, Color.blue(i2) / 255.0f) : Color.argb((int) (f2 * 255.0f), Color.red(i2), Color.green(i2), Color.blue(i2));
    }

    public static final void r(q90 q90Var, Integer num, e91 e91Var) {
        if (q90Var.R) {
            q90Var.b(num, e91Var);
        }
    }

    public static final boolean s(float[] fArr, float[] fArr2) {
        if (fArr.length < 16 || fArr2.length < 16) {
            return false;
        }
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        float f11 = fArr[9];
        float f12 = fArr[10];
        float f13 = fArr[11];
        float f14 = fArr[12];
        float f15 = fArr[13];
        float f16 = fArr[14];
        float f17 = fArr[15];
        float f18 = (f2 * f7) - (f3 * f6);
        float f19 = (f2 * f8) - (f4 * f6);
        float f20 = (f2 * f9) - (f5 * f6);
        float f21 = (f3 * f8) - (f4 * f7);
        float f22 = (f3 * f9) - (f5 * f7);
        float f23 = (f4 * f9) - (f5 * f8);
        float f24 = (f10 * f15) - (f11 * f14);
        float f25 = (f10 * f16) - (f12 * f14);
        float f26 = (f10 * f17) - (f13 * f14);
        float f27 = (f11 * f16) - (f12 * f15);
        float f28 = (f11 * f17) - (f13 * f15);
        float f29 = (f12 * f17) - (f13 * f16);
        float f30 = (f23 * f24) + (((f21 * f26) + ((f20 * f27) + ((f18 * f29) - (f19 * f28)))) - (f22 * f25));
        if (f30 != 0.0f) {
            float f31 = 1.0f / f30;
            fArr2[0] = ((f9 * f27) + ((f7 * f29) - (f8 * f28))) * f31;
            fArr2[1] = (((f4 * f28) + ((-f3) * f29)) - (f5 * f27)) * f31;
            fArr2[2] = ((f17 * f21) + ((f15 * f23) - (f16 * f22))) * f31;
            fArr2[3] = (((f12 * f22) + ((-f11) * f23)) - (f13 * f21)) * f31;
            float f32 = -f6;
            fArr2[4] = (((f8 * f26) + (f32 * f29)) - (f9 * f25)) * f31;
            fArr2[5] = ((f5 * f25) + ((f29 * f2) - (f4 * f26))) * f31;
            float f33 = -f14;
            fArr2[6] = (((f16 * f20) + (f33 * f23)) - (f17 * f19)) * f31;
            fArr2[7] = ((f13 * f19) + ((f23 * f10) - (f12 * f20))) * f31;
            fArr2[8] = ((f9 * f24) + ((f6 * f28) - (f7 * f26))) * f31;
            fArr2[9] = (((f26 * f3) + ((-f2) * f28)) - (f5 * f24)) * f31;
            fArr2[10] = ((f17 * f18) + ((f14 * f22) - (f15 * f20))) * f31;
            fArr2[11] = (((f20 * f11) + ((-f10) * f22)) - (f13 * f18)) * f31;
            fArr2[12] = (((f7 * f25) + (f32 * f27)) - (f8 * f24)) * f31;
            fArr2[13] = ((f4 * f24) + ((f2 * f27) - (f3 * f25))) * f31;
            fArr2[14] = (((f15 * f19) + (f33 * f21)) - (f16 * f18)) * f31;
            fArr2[15] = ((f12 * f18) + ((f10 * f21) - (f11 * f19))) * f31;
        }
        return !(f30 == 0.0f);
    }

    public static boolean t(EditText editText) {
        return editText.getInputType() != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:238:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0173 A[PHI: r6 r20 r21 r22 r23 r24 r25 r26 r27 r28 r29
      0x0173: PHI (r6v6 ee) = (r6v5 ee), (r6v7 ee) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r20v6 boolean) = (r20v5 boolean), (r20v7 boolean) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r21v5 r04) = (r21v4 r04), (r21v6 r04) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r22v9 ah) = (r22v8 ah), (r22v10 ah) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r23v15 ke) = (r23v14 ke), (r23v16 ke) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r24v6 yd0) = (r24v5 yd0), (r24v7 yd0) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r25v6 java.lang.Boolean) = (r25v5 java.lang.Boolean), (r25v7 java.lang.Boolean) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r26v6 i83) = (r26v5 i83), (r26v7 i83) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r27v6 boolean) = (r27v5 boolean), (r27v7 boolean) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r28v6 boolean) = (r28v5 boolean), (r28v7 boolean) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r29v6 java.lang.Integer) = (r29v5 java.lang.Integer), (r29v7 java.lang.Integer) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void x(android.view.ViewStructure r38, defpackage.du1 r39, android.view.autofill.AutofillId r40, java.lang.String r41, defpackage.h23 r42) {
        /*
            Method dump skipped, instruction units count: 1013
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k85.x(android.view.ViewStructure, du1, android.view.autofill.AutofillId, java.lang.String, h23):void");
    }

    public static final void y(q90 q90Var, q81 q81Var) {
        q90Var.b(y44.a, new r90(6, q81Var));
    }

    public static TypedValue z(Context context, int i2) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i2, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public abstract long i();

    public abstract void u(ng0 ng0Var);

    public abstract void v(long j, mg0 mg0Var, ru ruVar);

    public abstract void w(long j, pg0 pg0Var);
}
