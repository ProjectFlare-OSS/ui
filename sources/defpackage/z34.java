package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import com.tombayley.volumepanel.R;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z34 {
    public static final n9 a = new n9("UNDEFINED", 7);
    public static final n9 b = new n9("REUSABLE_CLAIMED", 7);
    public static final m51 c = new m51(19);
    public static final ii4 d;
    public static final wv4 e;

    static {
        int i = 5;
        d = new ii4(i);
        e = new wv4(i);
    }

    public z34() {
        new ConcurrentHashMap();
    }

    public static String A(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public static boolean B() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static boolean C(int i, Object obj) {
        if (obj instanceof a91) {
            if ((obj instanceof o91 ? ((o91) obj).getArity() : obj instanceof o81 ? 0 : obj instanceof q81 ? 1 : obj instanceof e91 ? 2 : obj instanceof f91 ? 3 : obj instanceof g91 ? 4 : obj instanceof h91 ? 5 : obj instanceof i91 ? 6 : obj instanceof j91 ? 7 : obj instanceof k91 ? 8 : obj instanceof l91 ? 9 : obj instanceof p81 ? 10 : obj instanceof r81 ? 11 : obj instanceof t81 ? 13 : obj instanceof u81 ? 14 : obj instanceof v81 ? 15 : obj instanceof w81 ? 16 : obj instanceof x81 ? 17 : obj instanceof y81 ? 18 : obj instanceof z81 ? 19 : obj instanceof b91 ? 20 : obj instanceof c91 ? 21 : -1) == i) {
                return true;
            }
        }
        return false;
    }

    public static final long D(long j, long j2) {
        return (((long) (((int) (j >> 32)) - ((int) (j2 >> 32)))) << 32) | (((long) (((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L)))) & 4294967295L);
    }

    public static ye0 E(we0 we0Var, xe0 xe0Var) {
        xe0Var.getClass();
        return um1.d(we0Var.getKey(), xe0Var) ? zv0.a : we0Var;
    }

    public static void F(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    public static PorterDuff.Mode I(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static ye0 J(we0 we0Var, ye0 ye0Var) {
        ye0Var.getClass();
        we0 we0Var2 = we0Var;
        return ye0Var == zv0.a ? we0Var2 : (ye0) ye0Var.fold(we0Var2, new z60(1));
    }

    public static final long K(long j, long j2) {
        return (((long) (((int) (j >> 32)) + ((int) (j2 >> 32)))) << 32) | (((long) (((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L)))) & 4294967295L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x01e4, code lost:
    
        r0 = defpackage.rj2.i(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01e8, code lost:
    
        defpackage.rj2.k(r2, null);
        r10 = r0;
     */
    /* JADX WARN: Finally extract failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.bx3 L(defpackage.lb3 r31, java.lang.String r32) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z34.L(lb3, java.lang.String):bx3");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008a A[Catch: all -> 0x0069, DONT_GENERATE, TryCatch #2 {all -> 0x0069, blocks: (B:16:0x0049, B:18:0x0057, B:20:0x005d, B:33:0x008d, B:23:0x006b, B:25:0x0079, B:30:0x0084, B:32:0x008a, B:38:0x009a, B:41:0x00a3, B:40:0x00a0, B:28:0x007f), top: B:54:0x0049, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void M(defpackage.ee0 r9, java.lang.Object r10) throws defpackage.jp0 {
        /*
            boolean r0 = r9 instanceof defpackage.kp0
            if (r0 == 0) goto Lae
            kp0 r9 = (defpackage.kp0) r9
            bf0 r0 = r9.d
            ge0 r1 = r9.e
            java.lang.Throwable r2 = defpackage.j73.a(r10)
            if (r2 != 0) goto L12
            r3 = r10
            goto L18
        L12:
            w70 r3 = new w70
            r4 = 0
            r3.<init>(r2, r4)
        L18:
            ye0 r2 = r1.getContext()
            boolean r2 = O(r0, r2)
            r4 = 1
            if (r2 == 0) goto L2f
            r9.f = r3
            r9.c = r4
            ye0 r10 = r1.getContext()
            N(r0, r10, r9)
            return
        L2f:
            kx0 r0 = defpackage.jz3.a()
            long r5 = r0.c
            r7 = 4294967296(0x100000000, double:2.121995791E-314)
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 < 0) goto L46
            r9.f = r3
            r9.c = r4
            r0.Z(r9)
            goto La8
        L46:
            r0.a0(r4)
            ye0 r2 = r1.getContext()     // Catch: java.lang.Throwable -> L69
            tx r3 = defpackage.tx.y     // Catch: java.lang.Throwable -> L69
            we0 r2 = r2.get(r3)     // Catch: java.lang.Throwable -> L69
            ep1 r2 = (defpackage.ep1) r2     // Catch: java.lang.Throwable -> L69
            if (r2 == 0) goto L6b
            boolean r3 = r2.b()     // Catch: java.lang.Throwable -> L69
            if (r3 != 0) goto L6b
            java.util.concurrent.CancellationException r10 = r2.q()     // Catch: java.lang.Throwable -> L69
            i73 r10 = defpackage.wx4.v(r10)     // Catch: java.lang.Throwable -> L69
            r9.resumeWith(r10)     // Catch: java.lang.Throwable -> L69
            goto L8d
        L69:
            r10 = move-exception
            goto La4
        L6b:
            java.lang.Object r2 = r9.g     // Catch: java.lang.Throwable -> L69
            ye0 r3 = r1.getContext()     // Catch: java.lang.Throwable -> L69
            java.lang.Object r2 = defpackage.ow.I(r3, r2)     // Catch: java.lang.Throwable -> L69
            n9 r5 = defpackage.ow.c     // Catch: java.lang.Throwable -> L69
            if (r2 == r5) goto L7e
            t44 r5 = defpackage.q74.c0(r1, r3, r2)     // Catch: java.lang.Throwable -> L69
            goto L7f
        L7e:
            r5 = 0
        L7f:
            r1.resumeWith(r10)     // Catch: java.lang.Throwable -> L97
            if (r5 == 0) goto L8a
            boolean r10 = r5.e0()     // Catch: java.lang.Throwable -> L69
            if (r10 == 0) goto L8d
        L8a:
            defpackage.ow.E(r3, r2)     // Catch: java.lang.Throwable -> L69
        L8d:
            boolean r10 = r0.c0()     // Catch: java.lang.Throwable -> L69
            if (r10 != 0) goto L8d
        L93:
            r0.Y(r4)
            goto La8
        L97:
            r10 = move-exception
            if (r5 == 0) goto La0
            boolean r1 = r5.e0()     // Catch: java.lang.Throwable -> L69
            if (r1 == 0) goto La3
        La0:
            defpackage.ow.E(r3, r2)     // Catch: java.lang.Throwable -> L69
        La3:
            throw r10     // Catch: java.lang.Throwable -> L69
        La4:
            r9.h(r10)     // Catch: java.lang.Throwable -> La9
            goto L93
        La8:
            return
        La9:
            r9 = move-exception
            r0.Y(r4)
            throw r9
        Lae:
            r9.resumeWith(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z34.M(ee0, java.lang.Object):void");
    }

    public static final void N(bf0 bf0Var, ye0 ye0Var, Runnable runnable) throws jp0 {
        try {
            bf0Var.U(ye0Var, runnable);
        } catch (Throwable th) {
            throw new jp0(th, bf0Var, ye0Var);
        }
    }

    public static final boolean O(bf0 bf0Var, ye0 ye0Var) throws jp0 {
        try {
            return bf0Var.W(ye0Var);
        } catch (Throwable th) {
            throw new jp0(th, bf0Var, ye0Var);
        }
    }

    public static void P(Activity activity, Intent intent, int i, int i2) {
        activity.getClass();
        intent.putExtra("extra_slide_from", i2);
        activity.startActivityForResult(intent, i);
        if (i2 == 1) {
            activity.overridePendingTransition(R.anim.activity_slide_up_start_enter, R.anim.activity_slide_up_start_exit);
        } else {
            if (i2 != 2) {
                return;
            }
            activity.overridePendingTransition(R.anim.activity_start_enter, R.anim.activity_start_exit);
        }
    }

    public static void Q(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(s82.y(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        um1.t(classCastException, z34.class.getName());
        throw classCastException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01cb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x02e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x016e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x01d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0156  */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v25, types: [int] */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r7v57 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void R(android.content.Context r18, java.util.concurrent.Executor r19, defpackage.zx2 r20, boolean r21) {
        /*
            Method dump skipped, instruction units count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z34.R(android.content.Context, java.util.concurrent.Executor, zx2, boolean):void");
    }

    public static int S(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i != 3) {
            return i != 4 ? 0 : 5;
        }
        return 4;
    }

    public static int b(int i) {
        return pk4.g(i, 3, 2, 1, 10);
    }

    public static br c(boolean z) {
        if (!z) {
            return dr.d;
        }
        br brVar = dr.e;
        return brVar.b == null ? brVar : new br(brVar.a, (Character) null);
    }

    public static byte[] d(String str, boolean z) {
        byte[] bArrA = c(z).a(str);
        if (bArrA.length != 0 || str.length() <= 0) {
            return bArrA;
        }
        xw.l("Unable to decode ".concat(str));
        return null;
    }

    public static Collection e(AbstractCollection abstractCollection) {
        if (!(abstractCollection instanceof zq1) || (abstractCollection instanceof ar1)) {
            return abstractCollection;
        }
        Q(abstractCollection, "kotlin.collections.MutableCollection");
        throw null;
    }

    public static Map f(Object obj) {
        if ((obj instanceof zq1) && !(obj instanceof br1)) {
            Q(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e2) {
            um1.t(e2, z34.class.getName());
            throw e2;
        }
    }

    public static void g(int i, Object obj) {
        if (obj == null || C(i, obj)) {
            return;
        }
        Q(obj, "kotlin.jvm.functions.Function" + i);
        throw null;
    }

    public static void h(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    public static void i(int i, String str) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i);
    }

    public static final void j(int i) {
        if (i >= 1) {
            return;
        }
        xw.o(pk4.k(i, "Expected positive parallelism level, but got "));
    }

    public static float q(Context context, int i) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static final boolean r(long j, long j2) {
        return j == j2;
    }

    public static f61 s(f61[] f61VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        f61 f61Var = null;
        int i3 = Integer.MAX_VALUE;
        for (f61 f61Var2 : f61VarArr) {
            int iAbs = (Math.abs(f61Var2.c - i2) * 2) + (f61Var2.d == z ? 0 : 1);
            if (f61Var == null || i3 > iAbs) {
                f61Var = f61Var2;
                i3 = iAbs;
            }
        }
        return f61Var;
    }

    public static Object t(we0 we0Var, Object obj, e91 e91Var) {
        e91Var.getClass();
        return e91Var.invoke(obj, we0Var);
    }

    public static final void u(PreferenceGroup preferenceGroup, i iVar) {
        preferenceGroup.getClass();
        int size = preferenceGroup.O.size();
        for (int i = 0; i < size; i++) {
            Preference preferenceM = preferenceGroup.M(i);
            preferenceM.getClass();
            iVar.invoke(preferenceM);
            if (preferenceM instanceof PreferenceGroup) {
                u((PreferenceGroup) preferenceM, iVar);
            }
        }
    }

    public static final String v(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static we0 w(we0 we0Var, xe0 xe0Var) {
        xe0Var.getClass();
        if (um1.d(we0Var.getKey(), xe0Var)) {
            return we0Var;
        }
        return null;
    }

    public static ViewGroup x(yr yrVar) {
        View rootView = yrVar.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(android.R.id.content);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == yrVar || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    public static Intent y(vh vhVar) {
        Intent parentActivityIntent = vhVar.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String strA = A(vhVar, vhVar.getComponentName());
            if (strA == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(vhVar, strA);
            try {
                return A(vhVar, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + strA + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static Intent z(vh vhVar, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strA = A(vhVar, componentName);
        if (strA == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strA);
        return A(vhVar, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public abstract View G(int i);

    public abstract boolean H();

    public abstract void k(na naVar, Set set);

    public abstract Typeface l(Context context, u51 u51Var, Resources resources, int i);

    public abstract Typeface m(Context context, f61[] f61VarArr, int i);

    public Typeface n(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface o(Context context, Resources resources, int i, String str, int i2) {
        File fileZ = q74.z(context);
        if (fileZ == null) {
            return null;
        }
        try {
            if (q74.g(fileZ, resources, i)) {
                return Typeface.createFromFile(fileZ.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileZ.delete();
        }
    }

    public abstract int p(na naVar);
}
