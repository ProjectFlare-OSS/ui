package defpackage;

import ads_mobile_sdk.lv1;
import ads_mobile_sdk.mv1;
import ads_mobile_sdk.mz0;
import ads_mobile_sdk.xc1;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.permissions.PermissionActivity;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import java.io.Closeable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class t83 {
    public static final ps a = new ps();
    public static final ng3[] b = new ng3[0];
    public static final ii4 c;
    public static final wv4 d;
    public static p14 e;

    static {
        int i = 4;
        c = new ii4(i);
        d = new wv4(i);
    }

    public static int A(int i) {
        RoundingMode roundingMode = RoundingMode.UNNECESSARY;
        if (i <= 0) {
            xw.l(pk4.l(i, "x (", ") must be > 0"));
            return 0;
        }
        switch (tl1.a[roundingMode.ordinal()]) {
            case 1:
                if (!((i > 0) & (((i + (-1)) & i) == 0))) {
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                }
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i);
                return (31 - iNumberOfLeadingZeros) + ((~(~(((-1257966797) >>> iNumberOfLeadingZeros) - i))) >>> 31);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    public static TypedArray B(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static final void C(LayoutTransition layoutTransition) {
        layoutTransition.setStartDelay(4, 0L);
        layoutTransition.setStartDelay(2, 0L);
        layoutTransition.setStartDelay(3, 0L);
        layoutTransition.setStartDelay(0, 0L);
        layoutTransition.setStartDelay(1, 0L);
    }

    public static final void D(CardView cardView, int i, float f) {
        cardView.getClass();
        cardView.setCardBackgroundColor(i);
        if (Color.alpha(i) < 235) {
            f = 0.0f;
        }
        cardView.setCardElevation(f);
    }

    public static void E(View view, int i) {
        view.getClass();
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
    }

    public static void F(int i, oc0 oc0Var, ad0 ad0Var, boolean z) {
        float f = ad0Var.c0;
        ic0 ic0Var = ad0Var.H;
        int iC = ic0Var.f.c();
        ic0 ic0Var2 = ad0Var.J;
        int iC2 = ic0Var2.f.c();
        int iD = ic0Var.d() + iC;
        int iD2 = iC2 - ic0Var2.d();
        if (iC == iC2) {
            f = 0.5f;
        } else {
            iC = iD;
            iC2 = iD2;
        }
        int iO = ad0Var.o();
        int i2 = (iC2 - iC) - iO;
        if (iC > iC2) {
            i2 = (iC - iC2) - iO;
        }
        int i3 = ((int) (i2 > 0 ? (f * i2) + 0.5f : f * i2)) + iC;
        int i4 = i3 + iO;
        if (iC > iC2) {
            i4 = i3 - iO;
        }
        ad0Var.F(i3, i4);
        u(i + 1, oc0Var, ad0Var, z);
    }

    public static void G(int i, ad0 ad0Var, oc0 oc0Var, ad0 ad0Var2, boolean z) {
        float f = ad0Var2.c0;
        ic0 ic0Var = ad0Var2.H;
        int iD = ic0Var.d() + ic0Var.f.c();
        ic0 ic0Var2 = ad0Var2.J;
        int iC = ic0Var2.f.c() - ic0Var2.d();
        if (iC >= iD) {
            int iO = ad0Var2.o();
            if (ad0Var2.f0 != 8) {
                int i2 = ad0Var2.r;
                if (i2 == 2) {
                    iO = (int) (ad0Var2.c0 * 0.5f * (ad0Var instanceof bd0 ? ad0Var.o() : ad0Var.S.o()));
                } else if (i2 == 0) {
                    iO = iC - iD;
                }
                iO = Math.max(ad0Var2.u, iO);
                int i3 = ad0Var2.v;
                if (i3 > 0) {
                    iO = Math.min(i3, iO);
                }
            }
            int i4 = iD + ((int) ((f * ((iC - iD) - iO)) + 0.5f));
            ad0Var2.F(i4, iO + i4);
            u(i + 1, oc0Var, ad0Var2, z);
        }
    }

    public static void H(int i, oc0 oc0Var, ad0 ad0Var) {
        float f = ad0Var.d0;
        ic0 ic0Var = ad0Var.I;
        int iC = ic0Var.f.c();
        ic0 ic0Var2 = ad0Var.K;
        int iC2 = ic0Var2.f.c();
        int iD = ic0Var.d() + iC;
        int iD2 = iC2 - ic0Var2.d();
        if (iC == iC2) {
            f = 0.5f;
        } else {
            iC = iD;
            iC2 = iD2;
        }
        int i2 = ad0Var.i();
        int i3 = (iC2 - iC) - i2;
        if (iC > iC2) {
            i3 = (iC - iC2) - i2;
        }
        int i4 = (int) (i3 > 0 ? (f * i3) + 0.5f : f * i3);
        int i5 = iC + i4;
        int i6 = i5 + i2;
        if (iC > iC2) {
            i5 = iC - i4;
            i6 = i5 - i2;
        }
        ad0Var.G(i5, i6);
        P(i + 1, oc0Var, ad0Var);
    }

    public static void I(int i, ad0 ad0Var, oc0 oc0Var, ad0 ad0Var2) {
        float f = ad0Var2.d0;
        ic0 ic0Var = ad0Var2.I;
        int iD = ic0Var.d() + ic0Var.f.c();
        ic0 ic0Var2 = ad0Var2.K;
        int iC = ic0Var2.f.c() - ic0Var2.d();
        if (iC >= iD) {
            int i2 = ad0Var2.i();
            if (ad0Var2.f0 != 8) {
                int i3 = ad0Var2.s;
                if (i3 == 2) {
                    i2 = (int) (f * 0.5f * (ad0Var instanceof bd0 ? ad0Var.i() : ad0Var.S.i()));
                } else if (i3 == 0) {
                    i2 = iC - iD;
                }
                i2 = Math.max(ad0Var2.x, i2);
                int i4 = ad0Var2.y;
                if (i4 > 0) {
                    i2 = Math.min(i4, i2);
                }
            }
            int i5 = iD + ((int) ((f * ((iC - iD) - i2)) + 0.5f));
            ad0Var2.G(i5, i2 + i5);
            P(i + 1, oc0Var, ad0Var2);
        }
    }

    public static boolean J(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences.getClass();
        sharedPreferences.edit().putBoolean("start_on_boot", true).apply();
        MyAccessibilityService myAccessibilityService = MyAccessibilityService.z;
        if (myAccessibilityService == null) {
            return false;
        }
        myAccessibilityService.f();
        return true;
    }

    public static void K(tq tqVar) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (n95.u(tqVar).contains(o44.g) && !rj2.B(tqVar)) {
            arrayList.add(vr2.d);
        }
        ut3 ut3Var = xt3.a;
        boolean z2 = false;
        if (wt3.a[nl1.y(tqVar).ordinal()] == 1) {
            SharedPreferences sharedPreferences = tqVar.getSharedPreferences(lv2.b(tqVar), 0);
            sharedPreferences.getClass();
            z = sharedPreferences.getBoolean(tqVar.getString(R.string.key_one_ui_3_blur_panel), tqVar.getResources().getBoolean(R.bool.default_one_ui_3_blur_panel));
        } else {
            z = false;
        }
        if (z) {
            if (!(q7.h != null)) {
                z2 = true;
            }
        }
        if (z2) {
            arrayList.add(vr2.e);
        }
        if (!rj2.x(tqVar)) {
            arrayList.add(vr2.a);
        }
        if (arrayList.size() != 0) {
            int i = tq.B;
            Intent intentPutExtra = new Intent(tqVar, (Class<?>) PermissionActivity.class).putExtra("extra_permissions", arrayList);
            intentPutExtra.getClass();
            z34.P(tqVar, intentPutExtra, 1, 2);
            return;
        }
        if (J(tqVar)) {
            return;
        }
        f52 f52Var = new f52(tqVar);
        f52Var.e(tqVar.getString(R.string.accessibility_service_failed));
        f52Var.b(tqVar.getString(R.string.accessibility_service_failed_desc));
        f52Var.d = true;
        f52Var.d(tqVar.getString(android.R.string.ok), R.drawable.ic_check, new g7(18, tqVar));
        f52Var.c(tqVar.getString(android.R.string.cancel), R.drawable.ic_close, new ms1(19));
        f52Var.a().v();
    }

    public static boolean L(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences.getClass();
        sharedPreferences.edit().putBoolean("start_on_boot", false).apply();
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences2.getClass();
        sharedPreferences2.edit().putBoolean("should_service_be_running_accessibility", false).apply();
        MyAccessibilityService myAccessibilityService = MyAccessibilityService.z;
        if (myAccessibilityService == null) {
            return false;
        }
        myAccessibilityService.g();
        return true;
    }

    public static final long M(String str, long j, long j2, long j3) {
        String property;
        int i = nw3.a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        Long lM = is3.M(property);
        if (lM == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lM.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int N(int i, String str, int i2) {
        return (int) M(str, i, 1L, (i2 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    public static int O(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(android.R.style.Animation.Activity, new int[]{i});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static void P(int i, oc0 oc0Var, ad0 ad0Var) {
        boolean z;
        ic0 ic0Var;
        ic0 ic0Var2;
        ic0 ic0Var3;
        ic0 ic0Var4;
        if (ad0Var.n) {
            return;
        }
        if (!(ad0Var instanceof bd0) && ad0Var.x() && f(ad0Var)) {
            bd0.R(ad0Var, oc0Var, new ps());
        }
        ic0 ic0VarG = ad0Var.g(3);
        ic0 ic0VarG2 = ad0Var.g(5);
        int iC = ic0VarG.c();
        int iC2 = ic0VarG2.c();
        HashSet<ic0> hashSet = ic0VarG.a;
        if (hashSet != null && ic0VarG.c) {
            for (ic0 ic0Var5 : hashSet) {
                ad0 ad0Var2 = ic0Var5.d;
                int i2 = i + 1;
                boolean zF = f(ad0Var2);
                ic0 ic0Var6 = ad0Var2.I;
                ic0 ic0Var7 = ad0Var2.K;
                if (ad0Var2.x() && zF) {
                    bd0.R(ad0Var2, oc0Var, new ps());
                }
                boolean z2 = (ic0Var5 == ic0Var6 && (ic0Var4 = ic0Var7.f) != null && ic0Var4.c) || (ic0Var5 == ic0Var7 && (ic0Var3 = ic0Var6.f) != null && ic0Var3.c);
                int i3 = ad0Var2.o0[1];
                if (i3 != 3 || zF) {
                    if (!ad0Var2.x()) {
                        if (ic0Var5 == ic0Var6 && ic0Var7.f == null) {
                            int iD = ic0Var6.d() + iC;
                            ad0Var2.G(iD, ad0Var2.i() + iD);
                            P(i2, oc0Var, ad0Var2);
                        } else if (ic0Var5 == ic0Var7 && ic0Var6.f == null) {
                            int iD2 = iC - ic0Var7.d();
                            ad0Var2.G(iD2 - ad0Var2.i(), iD2);
                            P(i2, oc0Var, ad0Var2);
                        } else if (z2 && !ad0Var2.w()) {
                            H(i2, oc0Var, ad0Var2);
                        }
                    }
                } else if (i3 == 3 && ad0Var2.y >= 0 && ad0Var2.x >= 0 && (ad0Var2.f0 == 8 || (ad0Var2.s == 0 && ad0Var2.V == 0.0f))) {
                    if (!ad0Var2.w() && z2 && !ad0Var2.w()) {
                        I(i2, ad0Var, oc0Var, ad0Var2);
                    }
                }
            }
        }
        boolean z3 = true;
        z3 = true;
        z3 = true;
        if (ad0Var instanceof hd1) {
            return;
        }
        HashSet<ic0> hashSet2 = ic0VarG2.a;
        if (hashSet2 != null && ic0VarG2.c) {
            for (ic0 ic0Var8 : hashSet2) {
                ad0 ad0Var3 = ic0Var8.d;
                int i4 = i + 1;
                boolean zF2 = f(ad0Var3);
                ic0 ic0Var9 = ad0Var3.I;
                ic0 ic0Var10 = ad0Var3.K;
                if (ad0Var3.x() && zF2) {
                    bd0.R(ad0Var3, oc0Var, new ps());
                }
                boolean z4 = (ic0Var8 == ic0Var9 && (ic0Var2 = ic0Var10.f) != null && ic0Var2.c) || (ic0Var8 == ic0Var10 && (ic0Var = ic0Var9.f) != null && ic0Var.c);
                int i5 = ad0Var3.o0[1];
                if (i5 != 3 || zF2) {
                    if (!ad0Var3.x()) {
                        if (ic0Var8 == ic0Var9 && ic0Var10.f == null) {
                            int iD3 = ic0Var9.d() + iC2;
                            ad0Var3.G(iD3, ad0Var3.i() + iD3);
                            P(i4, oc0Var, ad0Var3);
                        } else if (ic0Var8 == ic0Var10 && ic0Var9.f == null) {
                            int iD4 = iC2 - ic0Var10.d();
                            ad0Var3.G(iD4 - ad0Var3.i(), iD4);
                            P(i4, oc0Var, ad0Var3);
                        } else if (z4 && !ad0Var3.w()) {
                            H(i4, oc0Var, ad0Var3);
                        }
                    }
                } else if (i5 == 3 && ad0Var3.y >= 0 && ad0Var3.x >= 0 && (ad0Var3.f0 == 8 || (ad0Var3.s == 0 && ad0Var3.V == 0.0f))) {
                    if (!ad0Var3.w() && z4 && !ad0Var3.w()) {
                        I(i4, ad0Var, oc0Var, ad0Var3);
                    }
                }
            }
        }
        ic0 ic0VarG3 = ad0Var.g(6);
        if (ic0VarG3.a != null && ic0VarG3.c) {
            int iC3 = ic0VarG3.c();
            for (ic0 ic0Var11 : ic0VarG3.a) {
                ad0 ad0Var4 = ic0Var11.d;
                int i6 = i + 1;
                boolean zF3 = f(ad0Var4);
                ic0 ic0Var12 = ad0Var4.L;
                if (ad0Var4.x() && zF3) {
                    bd0.R(ad0Var4, oc0Var, new ps());
                }
                if (ad0Var4.o0[z3 ? 1 : 0] != 3 || zF3) {
                    if (!ad0Var4.x()) {
                        if (ic0Var11 == ic0Var12) {
                            int iD5 = ic0Var11.d() + iC3;
                            if (ad0Var4.E) {
                                int i7 = iD5 - ad0Var4.Z;
                                int i8 = ad0Var4.U + i7;
                                ad0Var4.Y = i7;
                                ad0Var4.I.i(i7);
                                ad0Var4.K.i(i8);
                                ic0Var12.i(iD5);
                                z = z3 ? 1 : 0;
                                ad0Var4.l = z;
                            } else {
                                z = z3 ? 1 : 0;
                            }
                            P(i6, oc0Var, ad0Var4);
                        }
                        z3 = z;
                    }
                }
                z = z3 ? 1 : 0;
                z3 = z;
            }
        }
        ad0Var.n = z3;
    }

    public static mv1 a(fq1 fq1Var) {
        try {
            cq4 cq4Var = lv1.a;
            int iA = xc1.a(fq1Var, "impression_prerequisite", 0);
            cq4Var.getClass();
            lv1 lv1Var = iA != 0 ? iA != 1 ? iA != 2 ? lv1.UNDEFINED : lv1.NOTIFICATION_CLICK : lv1.CLICK : lv1.UNDEFINED;
            int iA2 = xc1.a(fq1Var, "click_prerequisite", 0);
            return new mv1(lv1Var, iA2 != 0 ? iA2 != 1 ? iA2 != 2 ? lv1.UNDEFINED : lv1.NOTIFICATION_CLICK : lv1.CLICK : lv1.UNDEFINED, xc1.a(fq1Var, "notification_flow_enabled", false));
        } catch (Exception e2) {
            List list = n95.a(e2, e2).s;
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getName();
            }
            list.add(message);
            return null;
        }
    }

    public static mz0 b(cw4 cw4Var, cw4 cw4Var2, boolean z) {
        cw4Var.getClass();
        return new mz0(cw4Var2, z);
    }

    public static fz c(an0 an0Var) {
        dz dzVar = new dz();
        dzVar.c = new o63();
        fz fzVar = new fz(dzVar);
        dzVar.b = fzVar;
        dzVar.a = nm4.class;
        try {
            an0Var.M(new xd(4, dzVar, an0Var));
            dzVar.a = "Deferred.asListenableFuture";
            return fzVar;
        } catch (Exception e2) {
            fzVar.b.l(e2);
            return fzVar;
        }
    }

    public static final Object d(List list, ge0 ge0Var) {
        if (list.isEmpty()) {
            return cw0.a;
        }
        ym0[] ym0VarArr = (ym0[]) list.toArray(new ym0[0]);
        lp lpVar = new lp(ym0VarArr);
        rz rzVar = new rz(1, y25.t(ge0Var));
        rzVar.t();
        int length = ym0VarArr.length;
        jp[] jpVarArr = new jp[length];
        for (int i = 0; i < length; i++) {
            ym0 ym0Var = ym0VarArr[i];
            ym0Var.start();
            jp jpVar = new jp(lpVar, rzVar);
            jpVar.f = vl5.y(ym0Var, true, jpVar);
            jpVarArr[i] = jpVar;
        }
        kp kpVar = new kp(jpVarArr);
        for (int i2 = 0; i2 < length; i2++) {
            jp jpVar2 = jpVarArr[i2];
            jpVar2.getClass();
            jp.h.set(jpVar2, kpVar);
        }
        if (rz.g.get(rzVar) instanceof gg2) {
            rzVar.w(kpVar);
        } else {
            kpVar.a();
        }
        return rzVar.s();
    }

    public static final Set e(ng3 ng3Var) {
        ng3Var.getClass();
        if (ng3Var instanceof ry) {
            return ((ry) ng3Var).b();
        }
        HashSet hashSet = new HashSet(ng3Var.f());
        int iF = ng3Var.f();
        for (int i = 0; i < iF; i++) {
            hashSet.add(ng3Var.g(i));
        }
        return hashSet;
    }

    public static boolean f(ad0 ad0Var) {
        int[] iArr = ad0Var.o0;
        int i = iArr[0];
        int i2 = iArr[1];
        ad0 ad0Var2 = ad0Var.S;
        bd0 bd0Var = ad0Var2 != null ? (bd0) ad0Var2 : null;
        if (bd0Var != null) {
            int i3 = bd0Var.o0[0];
        }
        if (bd0Var != null) {
            int i4 = bd0Var.o0[1];
        }
        boolean z = i == 1 || ad0Var.y() || i == 2 || (i == 3 && ad0Var.r == 0 && ad0Var.V == 0.0f && ad0Var.r(0)) || (i == 3 && ad0Var.r == 1 && ad0Var.s(0, ad0Var.o()));
        boolean z2 = i2 == 1 || ad0Var.z() || i2 == 2 || (i2 == 3 && ad0Var.s == 0 && ad0Var.V == 0.0f && ad0Var.r(1)) || (i2 == 3 && ad0Var.s == 1 && ad0Var.s(1, ad0Var.i()));
        return (ad0Var.V > 0.0f && (z || z2)) || (z && z2);
    }

    public static final void g(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                sg0.f(th, th2);
            }
        }
    }

    public static final ng3[] h(List list) {
        ng3[] ng3VarArr;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        return (list == null || (ng3VarArr = (ng3[]) list.toArray(new ng3[0])) == null) ? b : ng3VarArr;
    }

    public static c80 i(String str, String str2) {
        no noVar = new no(str, str2);
        b80 b80VarB = c80.b(no.class);
        b80VarB.e = 1;
        b80VarB.f = new a80(0, noVar);
        return b80VarB.b();
    }

    public static byte[] j(byte[] bArr) {
        if (bArr.length != 16) {
            xw.l("value must be a block.");
            return null;
        }
        byte[] bArr2 = new byte[16];
        for (int i = 0; i < 16; i++) {
            byte b2 = (byte) ((bArr[i] << 1) & 254);
            bArr2[i] = b2;
            if (i < 15) {
                bArr2[i] = (byte) (((byte) ((bArr[i + 1] >> 7) & 1)) | b2);
            }
        }
        bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & 135)) ^ bArr2[15]);
        return bArr2;
    }

    public static final void k(ViewGroup viewGroup) {
        viewGroup.getClass();
        LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
        if (layoutTransition != null) {
            layoutTransition.setAnimateParentHierarchy(false);
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                k(viewGroup2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        if (r0 > 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r4 > 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        if (r4 < 0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int l(int r4, int r5) {
        /*
            java.math.RoundingMode r0 = java.math.RoundingMode.CEILING
            r0.getClass()
            if (r5 == 0) goto L4c
            int r1 = r4 / r5
            int r2 = r5 * r1
            int r2 = r4 - r2
            if (r2 != 0) goto L10
            goto L43
        L10:
            r4 = r4 ^ r5
            int r4 = r4 >> 31
            r4 = r4 | 1
            int[] r3 = defpackage.tl1.a
            int r0 = r0.ordinal()
            r0 = r3[r0]
            switch(r0) {
                case 1: goto L41;
                case 2: goto L43;
                case 3: goto L3d;
                case 4: goto L3f;
                case 5: goto L3a;
                case 6: goto L26;
                case 7: goto L26;
                case 8: goto L26;
                default: goto L20;
            }
        L20:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            r4.<init>()
            throw r4
        L26:
            int r0 = java.lang.Math.abs(r2)
            int r5 = java.lang.Math.abs(r5)
            int r5 = r5 - r0
            int r0 = r0 - r5
            if (r0 != 0) goto L37
            java.math.RoundingMode r4 = java.math.RoundingMode.HALF_UP
            java.math.RoundingMode r4 = java.math.RoundingMode.HALF_EVEN
            goto L43
        L37:
            if (r0 <= 0) goto L43
            goto L3f
        L3a:
            if (r4 <= 0) goto L43
            goto L3f
        L3d:
            if (r4 >= 0) goto L43
        L3f:
            int r1 = r1 + r4
            return r1
        L41:
            if (r2 != 0) goto L44
        L43:
            return r1
        L44:
            java.lang.ArithmeticException r4 = new java.lang.ArithmeticException
            java.lang.String r5 = "mode was UNNECESSARY, but rounding was necessary"
            r4.<init>(r5)
            throw r4
        L4c:
            java.lang.ArithmeticException r4 = new java.lang.ArithmeticException
            java.lang.String r5 = "/ by zero"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t83.l(int, int):int");
    }

    public static c80 m(String str, zz0 zz0Var) {
        b80 b80VarB = c80.b(no.class);
        b80VarB.e = 1;
        b80VarB.a(yn0.b(Context.class));
        b80VarB.f = new h7(13, str, zz0Var);
        return b80VarB.b();
    }

    public static int o(Context context, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId != 0 ? i : i2;
    }

    public static ve q(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i) {
        ve veVarC;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 >= 28 && i2 <= 31) {
                return new ve((Shader) null, (ColorStateList) null, typedValue.data);
            }
            try {
                veVarC = ve.c(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
            } catch (Exception e2) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e2);
                veVarC = null;
            }
            if (veVarC != null) {
                return veVarC;
            }
        }
        return new ve((Shader) null, (ColorStateList) null, 0);
    }

    public static boolean s(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static final boolean t(Context context) {
        return yi1.g(context, "android.permission.WRITE_SECURE_SETTINGS") == 0;
    }

    public static void u(int i, oc0 oc0Var, ad0 ad0Var, boolean z) {
        ic0 ic0Var;
        ic0 ic0Var2;
        boolean z2;
        ic0 ic0Var3;
        ic0 ic0Var4;
        if (ad0Var.m) {
            return;
        }
        if (!(ad0Var instanceof bd0) && ad0Var.x() && f(ad0Var)) {
            bd0.R(ad0Var, oc0Var, new ps());
        }
        ic0 ic0VarG = ad0Var.g(2);
        ic0 ic0VarG2 = ad0Var.g(4);
        int iC = ic0VarG.c();
        int iC2 = ic0VarG2.c();
        HashSet<ic0> hashSet = ic0VarG.a;
        if (hashSet != null && ic0VarG.c) {
            for (ic0 ic0Var5 : hashSet) {
                ad0 ad0Var2 = ic0Var5.d;
                int i2 = i + 1;
                boolean zF = f(ad0Var2);
                ic0 ic0Var6 = ad0Var2.H;
                ic0 ic0Var7 = ad0Var2.J;
                if (ad0Var2.x() && zF) {
                    z2 = true;
                    bd0.R(ad0Var2, oc0Var, new ps());
                } else {
                    z2 = true;
                }
                boolean z3 = ((ic0Var5 == ic0Var6 && (ic0Var4 = ic0Var7.f) != null && ic0Var4.c) || (ic0Var5 == ic0Var7 && (ic0Var3 = ic0Var6.f) != null && ic0Var3.c)) ? z2 : false;
                int i3 = ad0Var2.o0[0];
                if (i3 != 3 || zF) {
                    if (!ad0Var2.x()) {
                        if (ic0Var5 == ic0Var6 && ic0Var7.f == null) {
                            int iD = ic0Var6.d() + iC;
                            ad0Var2.F(iD, ad0Var2.o() + iD);
                            u(i2, oc0Var, ad0Var2, z);
                        } else if (ic0Var5 == ic0Var7 && ic0Var6.f == null) {
                            int iD2 = iC - ic0Var7.d();
                            ad0Var2.F(iD2 - ad0Var2.o(), iD2);
                            u(i2, oc0Var, ad0Var2, z);
                        } else if (z3 && !ad0Var2.v()) {
                            F(i2, oc0Var, ad0Var2, z);
                        }
                    }
                } else if (i3 == 3 && ad0Var2.v >= 0 && ad0Var2.u >= 0 && (ad0Var2.f0 == 8 || (ad0Var2.r == 0 && ad0Var2.V == 0.0f))) {
                    if (!ad0Var2.v() && z3 && !ad0Var2.v()) {
                        G(i2, ad0Var, oc0Var, ad0Var2, z);
                    }
                }
            }
        }
        if (ad0Var instanceof hd1) {
            return;
        }
        HashSet<ic0> hashSet2 = ic0VarG2.a;
        if (hashSet2 != null && ic0VarG2.c) {
            for (ic0 ic0Var8 : hashSet2) {
                ad0 ad0Var3 = ic0Var8.d;
                int i4 = i + 1;
                boolean zF2 = f(ad0Var3);
                ic0 ic0Var9 = ad0Var3.H;
                ic0 ic0Var10 = ad0Var3.J;
                if (ad0Var3.x() && zF2) {
                    bd0.R(ad0Var3, oc0Var, new ps());
                }
                boolean z4 = (ic0Var8 == ic0Var9 && (ic0Var2 = ic0Var10.f) != null && ic0Var2.c) || (ic0Var8 == ic0Var10 && (ic0Var = ic0Var9.f) != null && ic0Var.c);
                int i5 = ad0Var3.o0[0];
                if (i5 != 3 || zF2) {
                    if (!ad0Var3.x()) {
                        if (ic0Var8 == ic0Var9 && ic0Var10.f == null) {
                            int iD3 = ic0Var9.d() + iC2;
                            ad0Var3.F(iD3, ad0Var3.o() + iD3);
                            u(i4, oc0Var, ad0Var3, z);
                        } else if (ic0Var8 == ic0Var10 && ic0Var9.f == null) {
                            int iD4 = iC2 - ic0Var10.d();
                            ad0Var3.F(iD4 - ad0Var3.o(), iD4);
                            u(i4, oc0Var, ad0Var3, z);
                        } else if (z4 && !ad0Var3.v()) {
                            F(i4, oc0Var, ad0Var3, z);
                        }
                    }
                } else if (i5 == 3 && ad0Var3.v >= 0 && ad0Var3.u >= 0) {
                    if (ad0Var3.f0 == 8 || (ad0Var3.r == 0 && ad0Var3.V == 0.0f)) {
                        if (!ad0Var3.v() && z4 && !ad0Var3.v()) {
                            G(i4, ad0Var, oc0Var, ad0Var3, z);
                        }
                    }
                }
            }
        }
        ad0Var.m = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void v(zq0 zq0Var) {
        if (((w92) zq0Var).b.o) {
            jg0.v(zq0Var, 1).G0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean w(defpackage.bf r5, float r6, float r7) {
        /*
            r0 = 1000593162(0x3ba3d70a, float:0.005)
            float r1 = r6 - r0
            float r2 = r7 - r0
            float r6 = r6 + r0
            float r7 = r7 + r0
            bf r0 = defpackage.cf.a()
            android.graphics.Path r3 = r0.a
            boolean r4 = java.lang.Float.isNaN(r1)
            if (r4 != 0) goto L27
            boolean r4 = java.lang.Float.isNaN(r2)
            if (r4 != 0) goto L27
            boolean r4 = java.lang.Float.isNaN(r6)
            if (r4 != 0) goto L27
            boolean r4 = java.lang.Float.isNaN(r7)
            if (r4 == 0) goto L2c
        L27:
            java.lang.String r4 = "Invalid rectangle, make sure no value is NaN"
            defpackage.cf.b(r4)
        L2c:
            android.graphics.RectF r4 = r0.b
            if (r4 != 0) goto L37
            android.graphics.RectF r4 = new android.graphics.RectF
            r4.<init>()
            r0.b = r4
        L37:
            android.graphics.RectF r4 = r0.b
            r4.getClass()
            r4.set(r1, r2, r6, r7)
            android.graphics.RectF r6 = r0.b
            r6.getClass()
            android.graphics.Path$Direction r7 = android.graphics.Path.Direction.CCW
            r3.addRect(r6, r7)
            bf r6 = defpackage.cf.a()
            android.graphics.Path r7 = r6.a
            android.graphics.Path$Op r1 = android.graphics.Path.Op.INTERSECT
            android.graphics.Path r6 = r6.a
            boolean r2 = r5 instanceof defpackage.bf
            java.lang.String r4 = "Unable to obtain android.graphics.Path"
            if (r2 == 0) goto L65
            android.graphics.Path r5 = r5.a
            boolean r2 = r0 instanceof defpackage.bf
            if (r2 == 0) goto L65
            android.graphics.Path r0 = r0.a
            r6.op(r5, r0, r1)
            goto L68
        L65:
            defpackage.ki4.t(r4)
        L68:
            boolean r5 = r7.isEmpty()
            r7.reset()
            r3.reset()
            r5 = r5 ^ 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t83.w(bf, float, float):boolean");
    }

    public static final boolean y(float f, float f2, float f3, float f4, long j) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return ((f6 * f6) / (fIntBitsToFloat2 * fIntBitsToFloat2)) + ((f5 * f5) / (fIntBitsToFloat * fIntBitsToFloat)) <= 1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object z(java.util.List r4, defpackage.ge0 r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof defpackage.mp
            if (r0 == 0) goto L13
            r0 = r5
            mp r0 = (defpackage.mp) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            mp r0 = new mp
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.u
            int r1 = r0.v
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            java.util.Iterator r4 = r0.t
            defpackage.wx4.L(r5)
            goto L37
        L27:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L2e:
            defpackage.wx4.L(r5)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L37:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L50
            java.lang.Object r5 = r4.next()
            ep1 r5 = (defpackage.ep1) r5
            r0.t = r4
            r0.v = r2
            java.lang.Object r5 = r5.p(r0)
            lf0 r1 = defpackage.lf0.a
            if (r5 != r1) goto L37
            return r1
        L50:
            y44 r4 = defpackage.y44.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t83.z(java.util.List, ge0):java.lang.Object");
    }

    public abstract Method n(Class cls, Field field);

    public abstract Constructor p(Class cls);

    public abstract String[] r(Class cls);

    public abstract boolean x(Class cls);
}
