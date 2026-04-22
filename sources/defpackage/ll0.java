package defpackage;

import ads_mobile_sdk.vl2;
import ads_mobile_sdk.xc1;
import android.R;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ll0 {
    public static final Object a = new Object();
    public static final n9 b = new n9("NO_OWNER", 7);
    public static final int[] c = {R.attr.stateListAnimator};
    public static final ii4 d = new ii4(28);

    public static final int A(am amVar, Object obj, int i) {
        int i2 = amVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int iE = um1.e(i2, i, amVar.a);
            if (iE < 0 || um1.d(obj, amVar.b[iE])) {
                return iE;
            }
            int i3 = iE + 1;
            while (i3 < i2 && amVar.a[i3] == i) {
                if (um1.d(obj, amVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = iE - 1; i4 >= 0 && amVar.a[i4] == i; i4--) {
                if (um1.d(obj, amVar.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            y2.c();
            return 0;
        }
    }

    public static boolean B(int i, Rect rect, Rect rect2) {
        if (i == 17) {
            int i2 = rect.right;
            int i3 = rect2.right;
            if ((i2 > i3 || rect.left >= i3) && rect.left > rect2.left) {
                return true;
            }
        } else if (i == 33) {
            int i4 = rect.bottom;
            int i5 = rect2.bottom;
            if ((i4 > i5 || rect.top >= i5) && rect.top > rect2.top) {
                return true;
            }
        } else if (i == 66) {
            int i6 = rect.left;
            int i7 = rect2.left;
            if ((i6 < i7 || rect.right <= i7) && rect.right < rect2.right) {
                return true;
            }
        } else {
            if (i != 130) {
                xw.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return false;
            }
            int i8 = rect.top;
            int i9 = rect2.top;
            if ((i8 < i9 || rect.bottom <= i9) && rect.bottom < rect2.bottom) {
                return true;
            }
        }
        return false;
    }

    public static String C(String str, Object... objArr) {
        int iIndexOf;
        String string;
        int i = 0;
        for (int i2 = 0; i2 < objArr.length; i2++) {
            Object obj = objArr[i2];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for ".concat(str2), (Throwable) e);
                    StringBuilder sbS = pk4.s("<", str2, " threw ");
                    sbS.append(e.getClass().getName());
                    sbS.append(">");
                    string = sbS.toString();
                }
            }
            objArr[i2] = string;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + str.length());
        int i3 = 0;
        while (i < objArr.length && (iIndexOf = str.indexOf("%s", i3)) != -1) {
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(objArr[i]);
            i3 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static int D(int i, Rect rect, Rect rect2) {
        int i2;
        int i3;
        if (i == 17) {
            i2 = rect.left;
            i3 = rect2.right;
        } else if (i == 33) {
            i2 = rect.top;
            i3 = rect2.bottom;
        } else if (i == 66) {
            i2 = rect2.left;
            i3 = rect.right;
        } else {
            if (i != 130) {
                xw.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return 0;
            }
            i2 = rect2.top;
            i3 = rect.bottom;
        }
        return Math.max(0, i2 - i3);
    }

    public static int E(int i, Rect rect, Rect rect2) {
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        xw.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return 0;
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    public static void J(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setTintList(ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static Executor K(Executor executor, i41 i41Var) {
        executor.getClass();
        return executor == ep0.a ? executor : new ko1(executor, i41Var);
    }

    public static void L(AppBarLayout appBarLayout, float f) {
        int integer = appBarLayout.getResources().getInteger(com.tombayley.volumepanel.R.integer.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j = integer;
        stateListAnimator.addState(new int[]{R.attr.state_enabled, com.tombayley.volumepanel.R.attr.state_liftable, -com.tombayley.volumepanel.R.attr.state_lifted}, ObjectAnimator.ofFloat(appBarLayout, "elevation", 0.0f).setDuration(j));
        stateListAnimator.addState(new int[]{R.attr.state_enabled}, ObjectAnimator.ofFloat(appBarLayout, "elevation", f).setDuration(j));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(appBarLayout, "elevation", 0.0f).setDuration(0L));
        appBarLayout.setStateListAnimator(stateListAnimator);
    }

    public static void M(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z = onLongClickListener != null;
        boolean z2 = zHasOnClickListeners || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        if (Build.VERSION.SDK_INT >= 26 || !z2 || z) {
            checkableImageButton.setLongClickable(z);
        }
        checkableImageButton.setImportantForAccessibility(z2 ? 1 : 2);
    }

    public static wl1 N(yl1 yl1Var, int i) {
        yl1Var.getClass();
        boolean z = i > 0;
        Integer numValueOf = Integer.valueOf(i);
        if (!z) {
            throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
        }
        int i2 = yl1Var.a;
        int i3 = yl1Var.b;
        if (yl1Var.c <= 0) {
            i = -i;
        }
        return new wl1(i2, i3, i);
    }

    public static final String O(ee0 ee0Var) {
        Object i73Var;
        if (ee0Var instanceof kp0) {
            return ((kp0) ee0Var).toString();
        }
        try {
            i73Var = ee0Var + '@' + w(ee0Var);
        } catch (Throwable th) {
            i73Var = new i73(th);
        }
        if (j73.a(i73Var) != null) {
            i73Var = ee0Var.getClass().getName() + '@' + w(ee0Var);
        }
        return (String) i73Var;
    }

    public static yl1 Q(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new yl1(i, i2 - 1, 1);
        }
        yl1 yl1Var = yl1.d;
        return yl1.d;
    }

    public static void R(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener, CharSequence charSequence) {
        if (!checkableImageButton.isFocusable()) {
            charSequence = null;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            checkableImageButton.setTooltipText(charSequence);
        } else if (onLongClickListener == null) {
            jg0.A(checkableImageButton, charSequence);
        }
    }

    public static ad2 a() {
        return new ad2(false);
    }

    public static vl2 b(fq1 fq1Var) {
        vl2 vl2Var = null;
        try {
            String strA = xc1.a(fq1Var, "click_string", "");
            String strA2 = xc1.a(fq1Var, "report_url", "");
            int i = 0;
            boolean zA = xc1.a(fq1Var, "non_malicious_reporting_enabled", false);
            boolean zA2 = xc1.a(fq1Var, "protection_enabled", false);
            pp1 pp1VarD = xc1.d(fq1Var, "allowed_headers");
            ArrayList arrayList = new ArrayList();
            if (pp1VarD != null) {
                ArrayList arrayList2 = pp1VarD.a;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = i + 1;
                    if (i < 0) {
                        ei4.A();
                        throw null;
                    }
                    xp1 xp1Var = (xp1) obj;
                    xp1Var.getClass();
                    String strS = xp1Var.s();
                    if (strS != null) {
                        arrayList.add(strS);
                    }
                    i = i3;
                }
            }
            vl2Var = new vl2(strA, strA2, zA, zA2, arrayList);
        } catch (Exception e) {
            List list = n95.a(e, e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            list.add(message);
        }
        return vl2Var == null ? new vl2() : vl2Var;
    }

    public static boolean c(byte b2) {
        return b2 > -65;
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x06c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:436:0x06e3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void e(defpackage.bd0 r40, defpackage.zw1 r41, java.util.ArrayList r42, int r43) {
        /*
            Method dump skipped, instruction units count: 1776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll0.e(bd0, zw1, java.util.ArrayList, int):void");
    }

    public static void f(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                drawable.setTintList(colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                drawable.setTintList(ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean g(int r9, android.graphics.Rect r10, android.graphics.Rect r11, android.graphics.Rect r12) {
        /*
            boolean r0 = h(r9, r10, r11)
            boolean r1 = h(r9, r10, r12)
            r2 = 0
            if (r1 != 0) goto L72
            if (r0 != 0) goto Lf
            goto L72
        Lf:
            java.lang.String r0 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r1 = 130(0x82, float:1.82E-43)
            r3 = 33
            r4 = 66
            r5 = 17
            r6 = 1
            if (r9 == r5) goto L3b
            if (r9 == r3) goto L34
            if (r9 == r4) goto L2d
            if (r9 != r1) goto L29
            int r7 = r10.bottom
            int r8 = r12.top
            if (r7 > r8) goto L71
            goto L41
        L29:
            defpackage.xw.l(r0)
            return r2
        L2d:
            int r7 = r10.right
            int r8 = r12.left
            if (r7 > r8) goto L71
            goto L41
        L34:
            int r7 = r10.top
            int r8 = r12.bottom
            if (r7 < r8) goto L71
            goto L41
        L3b:
            int r7 = r10.left
            int r8 = r12.right
            if (r7 < r8) goto L71
        L41:
            if (r9 == r5) goto L71
            if (r9 != r4) goto L46
            goto L71
        L46:
            int r11 = D(r9, r10, r11)
            if (r9 == r5) goto L66
            if (r9 == r3) goto L61
            if (r9 == r4) goto L5c
            if (r9 != r1) goto L58
            int r9 = r12.bottom
            int r10 = r10.bottom
        L56:
            int r9 = r9 - r10
            goto L6b
        L58:
            defpackage.xw.l(r0)
            return r2
        L5c:
            int r9 = r12.right
            int r10 = r10.right
            goto L56
        L61:
            int r9 = r10.top
            int r10 = r12.top
            goto L56
        L66:
            int r9 = r10.left
            int r10 = r12.left
            goto L56
        L6b:
            int r9 = java.lang.Math.max(r6, r9)
            if (r11 >= r9) goto L72
        L71:
            return r6
        L72:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll0.g(int, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect):boolean");
    }

    public static boolean h(int i, Rect rect, Rect rect2) {
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        xw.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return false;
                    }
                }
                if (rect2.bottom < rect.top) {
                }
            }
            if (rect2.right >= rect.left && rect2.left <= rect.right) {
                return true;
            }
        } else if (rect2.bottom < rect.top && rect2.top <= rect.bottom) {
            return true;
        }
        return false;
    }

    public static final f23 i(tt1 tt1Var) {
        tt1 tt1VarS = tt1Var.s();
        return tt1VarS != null ? tt1VarS.H(tt1Var, true) : new f23(0.0f, 0.0f, (int) (tt1Var.k() >> 32), (int) (tt1Var.k() & 4294967295L));
    }

    public static final f23 j(tt1 tt1Var, boolean z) {
        tt1 tt1VarT = t(tt1Var);
        float fK = (int) (tt1VarT.k() >> 32);
        float fK2 = (int) (tt1VarT.k() & 4294967295L);
        f23 f23VarH = tt1VarT.H(tt1Var, z);
        float f = f23VarH.a;
        if (z) {
            if (f < 0.0f) {
                f = 0.0f;
            }
            if (f > fK) {
                f = fK;
            }
        }
        float f2 = f23VarH.b;
        if (z) {
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            if (f2 > fK2) {
                f2 = fK2;
            }
        }
        float f3 = f23VarH.c;
        if (z) {
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            if (f3 <= fK) {
                fK = f3;
            }
            f3 = fK;
        }
        float f4 = f23VarH.d;
        if (z) {
            float f5 = f4 >= 0.0f ? f4 : 0.0f;
            if (f5 <= fK2) {
                fK2 = f5;
            }
            f4 = fK2;
        }
        if (f == f3 || f2 == f4) {
            return f23.e;
        }
        long jA = tt1VarT.a((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
        long jA2 = tt1VarT.a((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
        long jA3 = tt1VarT.a((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L));
        long jA4 = tt1VarT.a((((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jA >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jA2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jA4 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jA3 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jA & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jA2 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jA4 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (jA3 & 4294967295L));
        return new f23(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    public static double m(double d2, double d3, double d4) {
        if (d3 <= d4) {
            return d2 < d3 ? d3 : d2 > d4 ? d4 : d2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d4 + " is less than minimum " + d3 + '.');
    }

    public static float n(float f, float f2, float f3) {
        if (f2 <= f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static int o(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static long p(long j) {
        if (j < -4611686018427387903L) {
            return -4611686018427387903L;
        }
        if (j > 4611686018427387903L) {
            return 4611686018427387903L;
        }
        return j;
    }

    public static long q(long j, m02 m02Var) {
        long j2 = m02Var.b;
        long j3 = m02Var.a;
        if (!m02Var.isEmpty()) {
            return j < Long.valueOf(j3).longValue() ? Long.valueOf(j3).longValue() : j > Long.valueOf(j2).longValue() ? Long.valueOf(j2).longValue() : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + m02Var + '.');
    }

    public static ImageView.ScaleType r(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 5 ? i != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_XY;
    }

    public static final Object s(au2 au2Var, String str, ge0 ge0Var) {
        Object objC = au2Var.c(str, new uc3(26), ge0Var);
        return objC == lf0.a ? objC : y44.a;
    }

    public static final tt1 t(tt1 tt1Var) {
        tt1 tt1Var2;
        tt1 tt1VarS = tt1Var.s();
        while (true) {
            tt1 tt1Var3 = tt1VarS;
            tt1Var2 = tt1Var;
            tt1Var = tt1Var3;
            if (tt1Var == null) {
                break;
            }
            tt1VarS = tt1Var.s();
        }
        yf2 yf2Var = tt1Var2 instanceof yf2 ? (yf2) tt1Var2 : null;
        if (yf2Var == null) {
            return tt1Var2;
        }
        yf2 yf2Var2 = yf2Var.q;
        while (true) {
            yf2 yf2Var3 = yf2Var2;
            yf2 yf2Var4 = yf2Var;
            yf2Var = yf2Var3;
            if (yf2Var == null) {
                return yf2Var4;
            }
            yf2Var2 = yf2Var.q;
        }
    }

    public static final u30 u(ng3 ng3Var) {
        ng3Var.getClass();
        if (ng3Var instanceof og3) {
            return u(((og3) ng3Var).a);
        }
        return null;
    }

    public static String v(Context context) {
        context.getClass();
        String strP = pk4.p(pk4.t("Device: ", Build.MODEL, " - ", Build.MANUFACTURER, " ("), Build.VERSION.RELEASE, ")");
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        String installerPackageName = packageManager.getInstallerPackageName("com.tombayley.volumepanel");
        if (installerPackageName == null) {
            installerPackageName = "";
        }
        if (installerPackageName.length() == 0) {
            installerPackageName = "-";
        }
        return (strP + "\nInstalled from: " + installerPackageName).concat("\nApp version: 5.1.2 (157)");
    }

    public static final String w(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final Object x(kf3 kf3Var, vf3 vf3Var) {
        Object objG = kf3Var.a.g(vf3Var);
        if (objG == null) {
            return null;
        }
        return objG;
    }

    public void F(View view, int i) {
    }

    public abstract void G(int i);

    public abstract void H(View view, int i, int i2);

    public abstract void I(View view, float f, float f2);

    public abstract boolean P(View view, int i);

    public abstract void S(ep5 ep5Var, ep5 ep5Var2);

    public abstract void T(ep5 ep5Var, Thread thread);

    public abstract boolean U(wr5 wr5Var, zf5 zf5Var, zf5 zf5Var2);

    public abstract boolean V(wr5 wr5Var, Object obj, Object obj2);

    public abstract boolean W(wr5 wr5Var, ep5 ep5Var, ep5 ep5Var2);

    public abstract void d(y53 y53Var, Object obj);

    public abstract int k(View view, int i);

    public abstract int l(View view, int i);

    public int y(View view) {
        return 0;
    }

    public int z() {
        return 0;
    }
}
