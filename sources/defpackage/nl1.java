package defpackage;

import ads_mobile_sdk.cf1;
import ads_mobile_sdk.h61;
import ads_mobile_sdk.ip0;
import ads_mobile_sdk.jp0;
import ads_mobile_sdk.kp0;
import ads_mobile_sdk.lp0;
import ads_mobile_sdk.mp0;
import ads_mobile_sdk.np0;
import ads_mobile_sdk.nx0;
import ads_mobile_sdk.pn;
import ads_mobile_sdk.pp0;
import ads_mobile_sdk.qp0;
import ads_mobile_sdk.ro0;
import ads_mobile_sdk.rp0;
import ads_mobile_sdk.th0;
import android.animation.TimeInterpolator;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.net.Uri;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.TransparentActivity;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nl1 {
    public static Context a;
    public static Boolean b;
    public static final String[] c = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};
    public static final boolean[] d = new boolean[3];
    public static final e8 e = new e8(14);
    public static final vw2 f = new vw2(oh4.class, t7.class, new tk3(20));
    public static final wv4 g = new wv4(0);

    public static final void A(vt1 vt1Var) {
        jg0.x(vt1Var).z();
    }

    public static final boolean B(v41 v41Var) {
        du1 du1Var;
        yf2 yf2Var;
        du1 du1Var2;
        yf2 yf2Var2 = v41Var.i;
        return (yf2Var2 == null || (du1Var = yf2Var2.o) == null || !du1Var.D() || (yf2Var = v41Var.i) == null || (du1Var2 = yf2Var.o) == null || !du1Var2.C()) ? false : true;
    }

    public static final boolean C(long j) {
        return (j & 2) != 0;
    }

    public static final boolean D(long j) {
        return (j & 1) != 0;
    }

    public static synchronized boolean E(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = a;
        if (context2 != null && (bool = b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        b = null;
        if (z34.B()) {
            b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                b = Boolean.FALSE;
            }
        }
        a = applicationContext;
        return b.booleanValue();
    }

    public static boolean F(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long G(int r13, java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nl1.G(int, java.lang.String):long");
    }

    public static final Object H(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static Provider I() {
        for (int i = 0; i < 3; i++) {
            Provider provider = Security.getProvider(c[i]);
            if (provider != null) {
                return provider;
            }
        }
        return null;
    }

    public static int J(Context context, int i, int i2) {
        TypedValue typedValueZ = k85.z(context, i);
        return (typedValueZ == null || typedValueZ.type != 16) ? i2 : typedValueZ.data;
    }

    public static TimeInterpolator K(Context context, int i, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            xw.l("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
            return null;
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!F(strValueOf, "cubic-bezier") && !F(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (F(strValueOf, "cubic-bezier")) {
            String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
            if (strArrSplit.length == 4) {
                return new PathInterpolator(w(0, strArrSplit), w(1, strArrSplit), w(2, strArrSplit), w(3, strArrSplit));
            }
            zz0.n(strArrSplit.length, "Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: ");
            return null;
        }
        if (!F(strValueOf, "path")) {
            xw.l("Invalid motion easing type: ".concat(strValueOf));
            return null;
        }
        String strSubstring = strValueOf.substring(5, strValueOf.length() - 1);
        Path path = new Path();
        try {
            br2.b(yi1.l(strSubstring), path);
            return new PathInterpolator(path);
        } catch (RuntimeException e2) {
            ki4.m("Error in parsing ".concat(strSubstring), e2);
            return null;
        }
    }

    public static xp3 L(Context context) {
        TypedValue typedValueZ = k85.z(context, R.attr.motionSpringFastSpatial);
        int[] iArr = zz2.x;
        TypedArray typedArrayObtainStyledAttributes = typedValueZ == null ? context.obtainStyledAttributes(null, iArr, 0, R.style.Motion_Material3_Spring_Standard_Fast_Spatial) : context.obtainStyledAttributes(typedValueZ.resourceId, iArr);
        xp3 xp3Var = new xp3();
        try {
            float f2 = typedArrayObtainStyledAttributes.getFloat(1, Float.MIN_VALUE);
            if (f2 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have stiffness value.");
            }
            float f3 = typedArrayObtainStyledAttributes.getFloat(0, Float.MIN_VALUE);
            if (f3 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have a damping value.");
            }
            xp3Var.b(f2);
            xp3Var.a(f3);
            return xp3Var;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static final void M(ag agVar, int i) {
        Object next;
        Iterator<T> it = agVar.getLayoutNodeToHolder().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((du1) ((Map.Entry) next).getKey()).c == i) {
                    break;
                }
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null || entry.getValue() == null) {
            return;
        }
        ki4.p();
    }

    public static void N(Context context) {
        context.getClass();
        Intent intentPutExtra = new Intent(context, (Class<?>) TransparentActivity.class).putExtra("extra_type", 1);
        intentPutExtra.getClass();
        intentPutExtra.addFlags(268435456);
        try {
            context.startActivity(intentPutExtra);
        } catch (ActivityNotFoundException e2) {
            Log.e("VolumeStyles", "", e2);
            FirebaseCrashlytics.getInstance().recordException(e2);
            q04.b(context, R.string.error_message, 0).show();
        } catch (SecurityException e3) {
            Log.e("VolumeStyles", "", e3);
            FirebaseCrashlytics.getInstance().recordException(e3);
            q04.b(context, R.string.error_message, 0).show();
        }
    }

    public static void O(Context context) {
        Intent intentPutExtra = new Intent(context, (Class<?>) TransparentActivity.class).putExtra("extra_type", 2);
        intentPutExtra.getClass();
        intentPutExtra.addFlags(268435456);
        try {
            context.startActivity(intentPutExtra);
        } catch (ActivityNotFoundException e2) {
            Log.e("VolumeStyles", "", e2);
            FirebaseCrashlytics.getInstance().recordException(e2);
            q04.b(context, R.string.error_message, 0).show();
        } catch (SecurityException e3) {
            Log.e("VolumeStyles", "", e3);
            FirebaseCrashlytics.getInstance().recordException(e3);
            q04.b(context, R.string.error_message, 0).show();
        }
    }

    public static final int P(int i) {
        int i2 = 306783378 & i;
        int i3 = 613566756 & i;
        return (i & (-920350135)) | (i3 >> 1) | i2 | ((i2 << 1) & i3);
    }

    public static void Q(int i, int i2) {
        String strZ;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strZ = um1.z("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    xw.l(pk4.k(i2, "negative size: "));
                    return;
                }
                strZ = um1.z("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strZ);
        }
    }

    public static void R(int i, int i2) {
        if (i < 0 || i > i2) {
            ki4.o(T(i, "index", i2));
        }
    }

    public static void S(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? T(i, "start index", i3) : (i2 < 0 || i2 > i3) ? T(i2, "end index", i3) : um1.z("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static String T(int i, String str, int i2) {
        if (i < 0) {
            return um1.z("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return um1.z("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        xw.l(pk4.k(i2, "negative size: "));
        return null;
    }

    public static lx a(int i, int i2, gx gxVar) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        int i3 = i2 & 2;
        gx gxVar2 = gx.a;
        if (i3 != 0) {
            gxVar = gxVar2;
        }
        if (i == -2) {
            if (gxVar != gxVar2) {
                return new ib0(1, gxVar);
            }
            j10.ho.getClass();
            return new lx(i10.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? gxVar == gxVar2 ? new lx(i) : new ib0(i, gxVar) : new lx(Integer.MAX_VALUE) : gxVar == gxVar2 ? new lx(0) : new ib0(1, gxVar);
        }
        if (gxVar == gxVar2) {
            return new ib0(1, gx.b);
        }
        xw.l("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }

    public static final pn b(String str) {
        os4 os4VarO = pn.o();
        os4VarO.getClass();
        List listD0 = str != null ? bs3.d0(str, 6, new String[]{"."}) : cw0.a;
        if (listD0.size() == 3) {
            Long lM = is3.M((String) listD0.get(0));
            long jLongValue = lM != null ? lM.longValue() : 0L;
            os4VarO.b();
            pn pnVar = (pn) os4VarO.b;
            pnVar.bitField0_ |= 1;
            pnVar.major_ = jLongValue;
            Long lM2 = is3.M((String) listD0.get(1));
            long jLongValue2 = lM2 != null ? lM2.longValue() : 0L;
            os4VarO.b();
            pn pnVar2 = (pn) os4VarO.b;
            pnVar2.bitField0_ |= 2;
            pnVar2.minor_ = jLongValue2;
            Long lM3 = is3.M((String) listD0.get(2));
            long jLongValue3 = lM3 != null ? lM3.longValue() : 0L;
            os4VarO.b();
            pn pnVar3 = (pn) os4VarO.b;
            pnVar3.bitField0_ |= 4;
            pnVar3.micro_ = jLongValue3;
        }
        ro0 ro0VarA = os4VarO.a();
        ro0VarA.getClass();
        return (pn) ro0VarA;
    }

    public static Boolean c(xp1 xp1Var, boolean z) {
        boolean z2;
        boolean z3 = xp1Var instanceof iq1;
        if (z3 && (xp1Var.p().a instanceof Boolean)) {
            return Boolean.valueOf(xp1Var.b() == z);
        }
        if (z3 && (xp1Var.p().a instanceof Number)) {
            return Boolean.valueOf(z == ((xp1Var.p().r().longValue() > 0L ? 1 : (xp1Var.p().r().longValue() == 0L ? 0 : -1)) > 0));
        }
        String strS = (z3 && (xp1Var.p().a instanceof String)) ? xp1Var.s() : xp1Var.toString();
        strS.getClass();
        String lowerCase = strS.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (ei4.s("1", "t", "true").contains(lowerCase)) {
            z2 = true;
        } else {
            if (!ei4.s("0", "f", "false").contains(lowerCase)) {
                return null;
            }
            z2 = false;
        }
        return Boolean.valueOf(z == z2);
    }

    public static String d(double d2, nx0 nx0Var) {
        Object objValueOf;
        double dY = d2 * (nx0Var.H() ? nx0Var.y() : 1.0d);
        if (nx0Var.I()) {
            iA = nx0Var.A() >= 0 ? nx0Var.A() : 5;
            objValueOf = Double.valueOf(((long) (dY * r2)) / Math.pow(10.0d, nx0Var.A()));
        } else {
            objValueOf = nx0Var.D() ? Long.valueOf(((long) (dY / ((double) nx0Var.p()))) * ((long) nx0Var.p())) : dY == Math.floor(dY) ? Long.valueOf(n52.B(dY)) : Double.valueOf(dY);
        }
        String str = ((objValueOf instanceof Double) || (objValueOf instanceof Float)) ? String.format(Locale.US, pk4.l(iA, "%.", "f"), Arrays.copyOf(new Object[]{objValueOf}, 1)) : String.format(Locale.US, "%d", Arrays.copyOf(new Object[]{objValueOf}, 1));
        if (!bs3.N(str, ".", false)) {
            return str;
        }
        Pattern patternCompile = Pattern.compile("0*$");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(str).replaceAll("");
        strReplaceAll.getClass();
        Pattern patternCompile2 = Pattern.compile("\\.$");
        patternCompile2.getClass();
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("");
        strReplaceAll2.getClass();
        return strReplaceAll2;
    }

    public static String e(ip0 ip0Var) {
        ip0Var.getClass();
        if (ip0Var.a() == h61.INTERNAL_ERROR) {
            return th0.b.a();
        }
        if (ip0Var instanceof qp0) {
            qp0 qp0Var = (qp0) ip0Var;
            return "WebView HTTP error " + qp0Var.d() + ": " + qp0Var.c() + " on url: " + qp0Var.e();
        }
        if (ip0Var instanceof rp0) {
            return th0.e.a();
        }
        if (ip0Var instanceof mp0) {
            return ((mp0) ip0Var).c();
        }
        if (ip0Var instanceof jp0) {
            jp0 jp0Var = (jp0) ip0Var;
            String strD = jp0Var.d();
            return strD == null ? jp0Var.c().toString() : strD;
        }
        if (ip0Var instanceof lp0) {
            return ((lp0) ip0Var).c().toString();
        }
        if (ip0Var instanceof kp0) {
            return ip0Var.toString();
        }
        if (ip0Var instanceof np0) {
            return ((np0) ip0Var).c();
        }
        if (ip0Var instanceof pp0) {
            return ((pp0) ip0Var).c();
        }
        ki4.a();
        return null;
    }

    public static final void f(Uri.Builder builder, String str, String str2) {
        if (str2 != null) {
            if ((str2.length() > 0 ? str2 : null) != null) {
                builder.appendQueryParameter(str, str2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean g(xp1 xp1Var, cf1 cf1Var) {
        if (cf1Var.B()) {
            String strU = cf1Var.u();
            strU.getClass();
            boolean z = xp1Var instanceof iq1;
            String strS = (z && (xp1Var.p().a instanceof String)) ? xp1Var.s() : (z && (xp1Var.p().a instanceof Boolean)) ? xp1Var.b() ? "1" : "0" : xp1Var.toString();
            Pattern patternCompile = Pattern.compile(strU);
            patternCompile.getClass();
            strS.getClass();
            return patternCompile.matcher(strS).matches();
        }
        if (cf1Var.x()) {
            Boolean boolC = c(xp1Var, cf1Var.p());
            if (boolC != null) {
                return boolC.booleanValue();
            }
        } else if (cf1Var.A()) {
            boolean z2 = xp1Var instanceof iq1;
            if (z2 && (xp1Var.p().a instanceof Number)) {
                return i(cf1Var, xp1Var.r().doubleValue());
            }
            if (z2 && (xp1Var.p().a instanceof Number)) {
                return i(cf1Var, xp1Var.b() ? 1.0d : 0.0d);
            }
            String strS2 = (z2 && (xp1Var.p().a instanceof String)) ? xp1Var.s() : xp1Var.toString();
            strS2.getClass();
            String lowerCase = strS2.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Double dE = hs3.E(lowerCase);
            if (dE != null) {
                return i(cf1Var, dE.doubleValue());
            }
        } else {
            if (!cf1Var.v()) {
                return true;
            }
            cf1 cf1VarO = cf1Var.o();
            cf1VarO.getClass();
            if (xp1Var instanceof pp1) {
                pp1 pp1VarK = xp1Var.k();
                if (!(pp1VarK instanceof Collection) || !((Collection) pp1VarK).isEmpty()) {
                    ArrayList arrayList = pp1VarK.a;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        xp1 xp1Var2 = (xp1) obj;
                        if (cf1VarO.t().isEmpty()) {
                            xp1Var2.getClass();
                            if (g(xp1Var2, cf1VarO)) {
                                return true;
                            }
                        } else {
                            xp1Var2.getClass();
                            if ((xp1Var2 instanceof fq1) && h(xp1Var2.o(), cf1VarO)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean h(fq1 fq1Var, cf1 cf1Var) {
        if (cf1Var.t().isEmpty()) {
            return false;
        }
        sr4 sr4VarT = cf1Var.t();
        sr4VarT.getClass();
        xp1 xp1VarK = k(fq1Var, sr4VarT);
        if (xp1VarK == null) {
            return false;
        }
        return g(xp1VarK, cf1Var);
    }

    public static boolean i(cf1 cf1Var, double d2) {
        boolean zR = cf1Var.r();
        double dS = cf1Var.s();
        if (cf1Var.y()) {
            return zR ? d2 >= dS : d2 > dS;
        }
        if (cf1Var.z()) {
            return zR ? d2 <= dS : d2 < dS;
        }
        if (cf1Var.w()) {
            return (((long) d2) & ((long) dS)) > 0;
        }
        return dS == d2;
    }

    public static xp1 k(fq1 fq1Var, sr4 sr4Var) {
        Iterator it = sr4Var.iterator();
        xp1 xp1VarA = null;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (xp1VarA != null && !(xp1VarA instanceof fq1)) {
                return null;
            }
            if (xp1VarA == null || (xp1VarA = xp1VarA.o().A(str)) == null) {
                xp1VarA = fq1Var.A(str);
            }
        }
        return xp1VarA;
    }

    public static void l(bd0 bd0Var, zw1 zw1Var, ad0 ad0Var) {
        ad0Var.o = -1;
        ic0 ic0Var = ad0Var.L;
        int[] iArr = ad0Var.o0;
        ic0 ic0Var2 = ad0Var.K;
        ic0 ic0Var3 = ad0Var.I;
        ic0 ic0Var4 = ad0Var.J;
        ic0 ic0Var5 = ad0Var.H;
        ad0Var.p = -1;
        int[] iArr2 = bd0Var.o0;
        if (iArr2[0] != 2 && iArr[0] == 4) {
            int i = ic0Var5.g;
            int iO = bd0Var.o() - ic0Var4.g;
            ic0Var5.i = zw1Var.k(ic0Var5);
            ic0Var4.i = zw1Var.k(ic0Var4);
            zw1Var.d(ic0Var5.i, i);
            zw1Var.d(ic0Var4.i, iO);
            ad0Var.o = 2;
            ad0Var.X = i;
            int i2 = iO - i;
            ad0Var.T = i2;
            int i3 = ad0Var.a0;
            if (i2 < i3) {
                ad0Var.T = i3;
            }
        }
        if (iArr2[1] == 2 || iArr[1] != 4) {
            return;
        }
        int i4 = ic0Var3.g;
        int i5 = bd0Var.i() - ic0Var2.g;
        ic0Var3.i = zw1Var.k(ic0Var3);
        ic0Var2.i = zw1Var.k(ic0Var2);
        zw1Var.d(ic0Var3.i, i4);
        zw1Var.d(ic0Var2.i, i5);
        if (ad0Var.Z > 0 || ad0Var.f0 == 8) {
            xo3 xo3VarK = zw1Var.k(ic0Var);
            ic0Var.i = xo3VarK;
            zw1Var.d(xo3VarK, ad0Var.Z + i4);
        }
        ad0Var.p = 2;
        ad0Var.Y = i4;
        int i6 = i5 - i4;
        ad0Var.U = i6;
        int i7 = ad0Var.b0;
        if (i6 < i7) {
            ad0Var.U = i7;
        }
    }

    public static final int m(long j, long j2) {
        boolean zD = D(j);
        if (zD != D(j2)) {
            return zD ? -1 : 1;
        }
        return (Math.min(v(j), v(j2)) >= 0.0f && C(j) != C(j2)) ? C(j) ? -1 : 1 : (int) Math.signum(v(j) - v(j2));
    }

    public static final void n(int i, int i2) {
        if (i <= i2) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i + ") is greater than size (" + i2 + ").");
    }

    public static String o(xp1 xp1Var, nx0 nx0Var) {
        CharSequence charSequenceSubSequence = "";
        if (xp1Var instanceof fq1) {
            fq1 fq1VarO = xp1Var.o();
            int iX = nx0Var.G() ? nx0Var.x() : -1;
            Set setKeySet = fq1VarO.a.keySet();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((hx1) setKeySet).iterator();
            while (((gx1) it).hasNext()) {
                String str = (String) ((gx1) it).c().f;
                xp1 xp1VarA = fq1VarO.A(str);
                xp1VarA.getClass();
                String strO = o(xp1VarA, nx0Var);
                String strY = (nx0Var.r() <= 0 || strO.length() <= nx0Var.r()) ? s82.y(str, nx0Var.v(), strO) : null;
                if (strY != null) {
                    arrayList.add(strY);
                }
            }
            String strU = nx0Var.u();
            strU.getClass();
            String strT = l50.T(arrayList, strU, null, null, iX, null, 38);
            int length = strT.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (strT.charAt(length) != nx0Var.o().charAt(0)) {
                        charSequenceSubSequence = strT.subSequence(0, length + 1);
                        break;
                    }
                    if (i < 0) {
                        break;
                    }
                    length = i;
                }
            }
            return charSequenceSubSequence.toString();
        }
        if (!(xp1Var instanceof pp1)) {
            boolean z = xp1Var instanceof iq1;
            if (!z || !(xp1Var.p().a instanceof String)) {
                return (z && (xp1Var.p().a instanceof Boolean)) ? xp1Var.p().b() ? "1" : "0" : xp1Var.toString();
            }
            String strS = xp1Var.s();
            strS.getClass();
            return strS;
        }
        pp1 pp1VarK = xp1Var.k();
        int iX2 = nx0Var.G() ? nx0Var.x() : -1;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = pp1VarK.a;
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList3.get(i2);
            i2++;
            xp1 xp1Var2 = (xp1) obj;
            xp1Var2.getClass();
            String strO2 = o(xp1Var2, nx0Var);
            if (nx0Var.r() > 0 && strO2.length() > nx0Var.r()) {
                strO2 = null;
            }
            if (strO2 != null) {
                arrayList2.add(strO2);
            }
        }
        String strO3 = nx0Var.o();
        strO3.getClass();
        String strT2 = l50.T(arrayList2, strO3, null, null, iX2, null, 38);
        int length2 = strT2.length() - 1;
        if (length2 >= 0) {
            while (true) {
                int i3 = length2 - 1;
                if (strT2.charAt(length2) != nx0Var.o().charAt(0)) {
                    charSequenceSubSequence = strT2.subSequence(0, length2 + 1);
                    break;
                }
                if (i3 < 0) {
                    break;
                }
                length2 = i3;
            }
        }
        return charSequenceSubSequence.toString();
    }

    public static int p(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final boolean q(int i, int i2) {
        return (i & i2) == i2;
    }

    public static final v41 r(v41 v41Var) {
        v41 v41VarL = ((xa0) jg0.y(v41Var).getFocusOwner()).l();
        if (v41VarL == null || !v41VarL.o) {
            return null;
        }
        return v41VarL;
    }

    public static final me3 s(int i, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((me3) arrayList.get(i2)).b == i) {
                return (me3) arrayList.get(i2);
            }
        }
        return null;
    }

    public static final f23 t(v41 v41Var) {
        yf2 yf2Var;
        if (v41Var.o && (yf2Var = v41Var.i) != null) {
            tt1 tt1VarT = ll0.t(yf2Var);
            if (!tt1VarT.g()) {
                tt1VarT = null;
            }
            if (tt1VarT != null) {
                f23 f23Var = v41Var.b0().l;
                return f23Var != ju0.j ? f23Var.d(tt1VarT.E(jg0.w(v41Var), 0L)) : tt1VarT.H(jg0.w(v41Var), false);
            }
        }
        return f23.e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006b, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0026, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.v41 u(defpackage.v41 r8) {
        /*
            w92 r0 = r8.b
            boolean r0 = r0.o
            r1 = 0
            if (r0 != 0) goto L9
            goto La6
        L9:
            if (r0 != 0) goto L10
            java.lang.String r0 = "visitChildren called on an unattached node"
            defpackage.mk1.b(r0)
        L10:
            wc2 r0 = new wc2
            r2 = 16
            w92[] r3 = new defpackage.w92[r2]
            r0.<init>(r3)
            w92 r8 = r8.b
            w92 r3 = r8.g
            if (r3 != 0) goto L23
            defpackage.jg0.e(r0, r8)
            goto L26
        L23:
            r0.b(r3)
        L26:
            int r8 = r0.c
            if (r8 == 0) goto La6
            int r8 = r8 + (-1)
            java.lang.Object r8 = r0.l(r8)
            w92 r8 = (defpackage.w92) r8
            int r3 = r8.e
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 != 0) goto L3c
            defpackage.jg0.e(r0, r8)
            goto L26
        L3c:
            if (r8 == 0) goto L26
            int r3 = r8.d
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto La3
            r3 = r1
        L45:
            if (r8 == 0) goto L26
            boolean r4 = r8 instanceof defpackage.v41
            r5 = 1
            if (r4 == 0) goto L6c
            v41 r8 = (defpackage.v41) r8
            w92 r4 = r8.b
            boolean r4 = r4.o
            if (r4 == 0) goto L9e
            t41 r4 = r8.d0()
            int r4 = r4.ordinal()
            if (r4 == 0) goto L6b
            if (r4 == r5) goto L6b
            r5 = 2
            if (r4 == r5) goto L6b
            r8 = 3
            if (r4 != r8) goto L67
            goto L9e
        L67:
            defpackage.ki4.a()
            return r1
        L6b:
            return r8
        L6c:
            int r4 = r8.d
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L9e
            boolean r4 = r8 instanceof defpackage.hn0
            if (r4 == 0) goto L9e
            r4 = 0
            r6 = r1
        L78:
            if (r6 == 0) goto L9b
            int r7 = r6.d
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L98
            int r4 = r4 + 1
            if (r4 != r5) goto L86
            r8 = r6
            goto L98
        L86:
            if (r3 != 0) goto L8f
            wc2 r3 = new wc2
            w92[] r7 = new defpackage.w92[r2]
            r3.<init>(r7)
        L8f:
            if (r8 == 0) goto L95
            r3.b(r8)
            r8 = r1
        L95:
            r3.b(r6)
        L98:
            w92 r6 = r6.g
            goto L78
        L9b:
            if (r4 != r5) goto L9e
            goto L45
        L9e:
            w92 r8 = defpackage.jg0.g(r3)
            goto L45
        La3:
            w92 r8 = r8.g
            goto L3c
        La6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nl1.u(v41):v41");
    }

    public static final float v(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static float w(int i, String[] strArr) {
        float f2 = Float.parseFloat(strArr[i]);
        if (f2 >= 0.0f && f2 <= 1.0f) {
            return f2;
        }
        tk3.l("Motion easing control point value must be between 0 and 1; instead got: ", f2);
        return 0.0f;
    }

    public static final ViewParent x(View view) {
        view.getClass();
        ViewParent parent = view.getParent();
        if (parent != null) {
            return parent;
        }
        Object tag = view.getTag(R.id.view_tree_disjoint_parent);
        if (tag instanceof ViewParent) {
            return (ViewParent) tag;
        }
        return null;
    }

    public static ut3 y(Context context) {
        context.getClass();
        ut3 ut3Var = xt3.a;
        int i = 0;
        String string = s82.m(context, 0).getString("slider_style", xt3.y(xt3.a, "slider_style"));
        string.getClass();
        ArrayList arrayListA = xt3.a();
        int size = arrayListA.size();
        while (i < size) {
            Object obj = arrayListA.get(i);
            i++;
            ut3 ut3Var2 = (ut3) obj;
            ut3 ut3Var3 = xt3.a;
            if (string.equals(xt3.y(ut3Var2, "slider_style"))) {
                return ut3Var2;
            }
        }
        Exception exc = new Exception("Saved style does not exist: ".concat(string));
        nm4.n("VolumeStyles", "", exc, exc);
        return xt3.a;
    }

    public static final ny3 z(kf3 kf3Var) {
        q81 q81Var;
        ArrayList arrayList = new ArrayList();
        Object objG = kf3Var.a.g(jf3.a);
        if (objG == null) {
            objG = null;
        }
        a3 a3Var = (a3) objG;
        if (a3Var == null || (q81Var = (q81) a3Var.b) == null || !((Boolean) q81Var.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (ny3) arrayList.get(0);
    }

    public abstract k73 j();
}
