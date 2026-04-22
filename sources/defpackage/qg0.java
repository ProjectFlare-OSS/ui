package defpackage;

import ads_mobile_sdk.cp1;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.a;
import com.airbnb.lottie.LottieAnimationView;
import com.google.gson.internal.bind.b;
import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qg0 {
    public static k85 a = null;
    public static boolean f = true;
    public static final Object[] b = new Object[0];
    public static final int[] c = {R.attr.theme, com.tombayley.volumepanel.R.attr.theme};
    public static final int[] d = {com.tombayley.volumepanel.R.attr.materialThemeOverlay};
    public static final Type[] e = new Type[0];
    public static final ii4 g = new ii4(26);

    public static Class A(Type type) {
        Objects.requireNonNull(type, "type == null");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return (Class) rawType;
            }
            m23.h();
            return null;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) A(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return A(((WildcardType) type).getUpperBounds()[0]);
        }
        StringBuilder sb = new StringBuilder("Expected a Class, ParameterizedType, or GenericArrayType, but <");
        sb.append(type);
        tk3.n(sb, "> is of type ", type.getClass().getName());
        return null;
    }

    public static Type B(Type type, Class cls) {
        if (Map.class.isAssignableFrom(cls)) {
            return K(type, cls, x(type, cls, Map.class));
        }
        m23.h();
        return null;
    }

    public static boolean C(Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (!(type instanceof ParameterizedType)) {
            if (type instanceof GenericArrayType) {
                return C(((GenericArrayType) type).getGenericComponentType());
            }
            if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
                return true;
            }
            tk3.m("Expected a Class, ParameterizedType, or GenericArrayType, but <", type, "> is of type ", type == null ? "null" : type.getClass().getName());
            return false;
        }
        for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
            if (C(type2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean D(Annotation[] annotationArr, Class cls) {
        for (Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    public static IllegalArgumentException E(Method method, Exception exc, String str, Object... objArr) {
        return new IllegalArgumentException(String.format(str, objArr) + "\n    for method " + method.getDeclaringClass().getSimpleName() + "." + method.getName(), exc);
    }

    public static List F(ContextWrapper contextWrapper, List list) {
        list.getClass();
        SharedPreferences sharedPreferences = contextWrapper.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences.getClass();
        if (sharedPreferences.getBoolean("has_migrated_shortcuts_117", false)) {
            return list;
        }
        List list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((zk3) it.next()).f() == 21) {
                    sharedPreferences.edit().putBoolean("has_migrated_shortcuts_117", true).apply();
                    return list;
                }
            }
        }
        ArrayList arrayList = new ArrayList(list);
        arrayList.size();
        arrayList.size();
        int size = arrayList.size();
        String string = UUID.randomUUID().toString();
        string.getClass();
        arrayList.add(new zk3(string, size, 21, null, null, 24));
        arrayList.size();
        sharedPreferences.edit().putBoolean("has_migrated_shortcuts_117", true).apply();
        return arrayList;
    }

    public static i14 G(Context context) {
        context.getClass();
        int i = Build.VERSION.SDK_INT;
        j6 j6Var = j6.a;
        int i2 = 2;
        if ((i >= 33 ? j6Var.a() : 0) >= 11) {
            Object systemService = context.getSystemService((Class<Object>) ch1.v());
            systemService.getClass();
            return new g14(ch1.i(systemService), i2);
        }
        int i3 = 4;
        if ((i >= 33 ? j6Var.a() : 0) >= 5) {
            Object systemService2 = context.getSystemService((Class<Object>) ch1.v());
            systemService2.getClass();
            return new g14(ch1.i(systemService2), i3);
        }
        if ((i >= 33 ? j6Var.a() : 0) == 4) {
            Object systemService3 = context.getSystemService((Class<Object>) ch1.v());
            systemService3.getClass();
            return new g14(ch1.i(systemService3), 3);
        }
        i6 i6Var = i6.a;
        Object objInvoke = null;
        if (((i == 31 || i == 32) ? i6Var.a() : 0) >= 11) {
            try {
                objInvoke = new v52(context, 1).invoke(context);
            } catch (NoClassDefFoundError unused) {
                StringBuilder sb = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
                int i4 = Build.VERSION.SDK_INT;
                sb.append((i4 == 31 || i4 == 32) ? i6Var.a() : 0);
                Log.d("TopicsManager", sb.toString());
            }
            return (i14) objInvoke;
        }
        if (((i == 31 || i == 32) ? i6Var.a() : 0) < 9) {
            return null;
        }
        try {
            objInvoke = new v52(context, i2).invoke(context);
        } catch (NoClassDefFoundError unused2) {
            StringBuilder sb2 = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
            int i5 = Build.VERSION.SDK_INT;
            sb2.append((i5 == 31 || i5 == 32) ? i6Var.a() : 0);
            Log.d("TopicsManager", sb2.toString());
        }
        return (i14) objInvoke;
    }

    public static IllegalArgumentException H(Method method, int i, String str, Object... objArr) {
        return E(method, null, str + " (" + vs2.b.u(method, i) + ")", objArr);
    }

    public static IllegalArgumentException I(Method method, Exception exc, int i, String str, Object... objArr) {
        return E(method, exc, str + " (" + vs2.b.u(method, i) + ")", objArr);
    }

    public static xp1 J(jq1 jq1Var) {
        boolean z;
        try {
            try {
                jq1Var.f0();
                z = false;
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
            try {
                return (xp1) b.z.b(jq1Var);
            } catch (EOFException e3) {
                e = e3;
                if (z) {
                    return eq1.a;
                }
                throw new mq1(e);
            }
        } catch (NumberFormatException e4) {
            throw new mq1(e4);
        } catch (x22 e5) {
            throw new mq1(e5);
        } catch (IOException e6) {
            throw new bq1(e6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.reflect.Type K(java.lang.reflect.Type r8, java.lang.Class r9, java.lang.reflect.Type r10) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg0.K(java.lang.reflect.Type, java.lang.Class, java.lang.reflect.Type):java.lang.reflect.Type");
    }

    public static void L(Activity activity, boolean z) {
        f52 f52Var = new f52(activity);
        f52Var.e(activity.getString(com.tombayley.volumepanel.R.string.premium_purchased_dialog_title));
        int i = 1;
        f52Var.d = true;
        f52Var.g = com.tombayley.volumepanel.R.raw.lottie_success;
        if (z) {
            f52Var.c(activity.getString(com.tombayley.volumepanel.R.string.done), com.tombayley.volumepanel.R.drawable.ic_check, new ms1(26));
            f52Var.d(activity.getString(com.tombayley.volumepanel.R.string.premium_purchased_dialog_btn_rate), com.tombayley.volumepanel.R.drawable.ic_star_border, new gq0(activity, i));
        } else {
            f52Var.d(activity.getString(com.tombayley.volumepanel.R.string.done), com.tombayley.volumepanel.R.drawable.ic_check, new ms1(27));
        }
        q7 q7VarA = f52Var.a();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) q7VarA.d;
        lottieAnimationView.setSpeed(0.45f);
        lottieAnimationView.setRepeatCount(0);
        q7VarA.v();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void M(java.lang.Throwable r4, defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof defpackage.gt1
            if (r0 == 0) goto L13
            r0 = r5
            gt1 r0 = (defpackage.gt1) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            gt1 r0 = new gt1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.t
            int r1 = r0.u
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 == r2) goto L27
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return
        L27:
            defpackage.wx4.L(r5)
            x70 r4 = new x70
            r4.<init>()
            throw r4
        L30:
            defpackage.wx4.L(r5)
            r0.u = r2
            nm0 r5 = defpackage.pp0.a
            ye0 r1 = r0.getContext()
            q85 r2 = new q85
            r3 = 8
            r2.<init>(r3, r0, r4)
            r5.U(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg0.M(java.lang.Throwable, ee0):void");
    }

    public static void N(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    public static final Object[] O(Collection collection) {
        collection.getClass();
        int size = collection.size();
        Object[] objArr = b;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i = 0;
        while (true) {
            int i2 = i + 1;
            objArrCopyOf[i] = it.next();
            if (i2 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i3 = ((i2 * 3) + 1) >>> 1;
                if (i3 <= i2) {
                    i3 = 2147483645;
                    if (i2 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
            } else if (!it.hasNext()) {
                return Arrays.copyOf(objArrCopyOf, i2);
            }
            i = i2;
        }
    }

    public static final Object[] P(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        collection.getClass();
        objArr.getClass();
        int size = collection.size();
        int i = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArrCopyOf = objArr;
                } else {
                    Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    objNewInstance.getClass();
                    objArrCopyOf = (Object[]) objNewInstance;
                }
                while (true) {
                    int i2 = i + 1;
                    objArrCopyOf[i] = it.next();
                    if (i2 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                    } else if (!it.hasNext()) {
                        if (objArrCopyOf != objArr) {
                            return Arrays.copyOf(objArrCopyOf, i2);
                        }
                        objArr[i2] = null;
                        return objArr;
                    }
                    i = i2;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }

    public static String Q(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static Context R(int i, int i2, Context context, AttributeSet attributeSet, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d, i, i2);
        int[] iArr2 = {typedArrayObtainStyledAttributes.getResourceId(0, 0)};
        typedArrayObtainStyledAttributes.recycle();
        int i3 = iArr2[0];
        boolean z = (context instanceof de0) && ((de0) context).a == i3;
        if (i3 == 0 || z) {
            return context;
        }
        de0 de0Var = new de0(context, i3);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        if (iArr.length > 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
            for (int i4 = 0; i4 < iArr.length; i4++) {
                iArr3[i4] = typedArrayObtainStyledAttributes2.getResourceId(i4, 0);
            }
            typedArrayObtainStyledAttributes2.recycle();
        }
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = iArr3[i5];
            if (i6 != 0) {
                de0Var.getTheme().applyStyle(i6, true);
            }
        }
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, c);
        int resourceId = typedArrayObtainStyledAttributes3.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(1, 0);
        typedArrayObtainStyledAttributes3.recycle();
        if (resourceId == 0) {
            resourceId = resourceId2;
        }
        if (resourceId != 0) {
            de0Var.getTheme().applyStyle(resourceId, true);
        }
        return de0Var;
    }

    public static Context S(Context context, AttributeSet attributeSet, int i, int i2) {
        return R(i, i2, context, attributeSet, new int[0]);
    }

    public static /* synthetic */ boolean T(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, x75 x75Var, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(x75Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(x75Var) != obj && atomicReferenceFieldUpdater.get(x75Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static int a(Context context, int i) {
        context.getClass();
        return (int) TypedValue.applyDimension(1, i, d(context));
    }

    public static gm2 b(Activity activity) {
        Window window = activity.getWindow();
        View viewFindViewById = window != null ? window.findViewById(R.id.content) : null;
        View view = viewFindViewById != null ? viewFindViewById : null;
        gm2 gm2Var = view != null ? new gm2(Integer.valueOf(view.getTop()), Integer.valueOf(view.getBottom())) : new gm2(0, 0);
        int iIntValue = ((Number) gm2Var.a).intValue();
        int iIntValue2 = ((Number) gm2Var.b).intValue();
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        Integer numValueOf = Integer.valueOf(n52.A(iIntValue / displayMetrics.density));
        DisplayMetrics displayMetrics2 = activity.getResources().getDisplayMetrics();
        displayMetrics2.getClass();
        return new gm2(numValueOf, Integer.valueOf(n52.A(iIntValue2 / displayMetrics2.density)));
    }

    public static Rect c(Context context, Rect rect) {
        int iA = n52.A(rect.left / d(context).density);
        float f2 = rect.top;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        int iA2 = n52.A(f2 / displayMetrics.density);
        float f3 = rect.right;
        DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
        displayMetrics2.getClass();
        int iA3 = n52.A(f3 / displayMetrics2.density);
        float f4 = rect.bottom;
        DisplayMetrics displayMetrics3 = context.getResources().getDisplayMetrics();
        displayMetrics3.getClass();
        return new Rect(iA, iA2, iA3, n52.A(f4 / displayMetrics3.density));
    }

    public static DisplayMetrics d(Context context) {
        context.getClass();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        return displayMetrics;
    }

    public static final Integer e(fq1 fq1Var, String str) {
        fq1 fq1VarD;
        int i = cp1.h;
        if (fq1Var == null) {
            fq1VarD = null;
        } else {
            try {
                fq1VarD = fq1Var.D(str);
            } catch (Exception unused) {
                fq1VarD = null;
            }
        }
        if (fq1VarD == null) {
            return null;
        }
        try {
            return Integer.valueOf(Color.rgb(fq1VarD.A("r").e(), fq1VarD.A("g").e(), fq1VarD.A("b").e()));
        } catch (Exception unused2) {
            return null;
        }
    }

    public static void f(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    public static final Object g(vy vyVar, ee0 ee0Var) {
        rz rzVar = new rz(1, y25.t(ee0Var));
        rzVar.t();
        rzVar.v(new et1(vyVar, 0));
        vyVar.b(new ft1(rzVar));
        return rzVar.s();
    }

    public static final Object h(vy vyVar, ee0 ee0Var) {
        rz rzVar = new rz(1, y25.t(ee0Var));
        rzVar.t();
        rzVar.v(new et1(vyVar, 1));
        vyVar.b(new ye2(26, rzVar));
        return rzVar.s();
    }

    public static int i(Context context, int i) {
        context.getClass();
        return n52.A(i / d(context).density);
    }

    public static gm2 j(Activity activity) {
        activity.getClass();
        Window window = activity.getWindow();
        View viewFindViewById = window != null ? window.findViewById(R.id.content) : null;
        View view = viewFindViewById != null ? viewFindViewById : null;
        gm2 gm2Var = view != null ? new gm2(Integer.valueOf(view.getWidth()), Integer.valueOf(view.getHeight())) : new gm2(0, 0);
        int iIntValue = ((Number) gm2Var.a).intValue();
        int iIntValue2 = ((Number) gm2Var.b).intValue();
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        Integer numValueOf = Integer.valueOf(n52.A(iIntValue / displayMetrics.density));
        DisplayMetrics displayMetrics2 = activity.getResources().getDisplayMetrics();
        displayMetrics2.getClass();
        return new gm2(numValueOf, Integer.valueOf(n52.A(iIntValue2 / displayMetrics2.density)));
    }

    public static void k(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            ms1.j(i3, s82.v(i, i2, "startIndex: ", ", endIndex: ", ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            xw.l(pk4.j(i, i2, "startIndex: ", " > endIndex: "));
        }
    }

    public static void l(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            m23.h();
        }
    }

    public static void m(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            ms1.j(i3, s82.v(i, i2, "fromIndex: ", ", toIndex: ", ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            xw.l(pk4.j(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }

    public static int o(k33 k33Var, zu0 zu0Var, View view, View view2, a aVar, boolean z) {
        if (aVar.G() == 0 || k33Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(a.R(view) - a.R(view2)) + 1;
        }
        return Math.min(zu0Var.n(), zu0Var.d(view2) - zu0Var.g(view));
    }

    public static int p(k33 k33Var, zu0 zu0Var, View view, View view2, a aVar, boolean z, boolean z2) {
        if (aVar.G() == 0 || k33Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (k33Var.b() - Math.max(a.R(view), a.R(view2))) - 1) : Math.max(0, Math.min(a.R(view), a.R(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(zu0Var.d(view2) - zu0Var.g(view)) / (Math.abs(a.R(view) - a.R(view2)) + 1))) + (zu0Var.m() - zu0Var.g(view)));
        }
        return iMax;
    }

    public static int q(k33 k33Var, zu0 zu0Var, View view, View view2, a aVar, boolean z) {
        if (aVar.G() == 0 || k33Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return k33Var.b();
        }
        return (int) (((zu0Var.d(view2) - zu0Var.g(view)) / (Math.abs(a.R(view) - a.R(view2)) + 1)) * k33Var.b());
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.ig r(defpackage.i31 r7, int r8) {
        /*
            i10 r0 = defpackage.j10.ho
            r0.getClass()
            int r0 = defpackage.i10.b
            if (r8 >= r0) goto La
            goto Lb
        La:
            r0 = r8
        Lb:
            int r0 = r0 - r8
            boolean r1 = r7 instanceof defpackage.l10
            gx r2 = defpackage.gx.a
            if (r1 == 0) goto L3b
            r1 = r7
            l10 r1 = (defpackage.l10) r1
            gx r3 = r1.c
            i31 r4 = r1.g()
            if (r4 == 0) goto L3b
            ig r7 = new ig
            int r5 = r1.b
            r6 = -3
            if (r5 == r6) goto L2b
            r6 = -2
            if (r5 == r6) goto L2b
            if (r5 == 0) goto L2b
            r0 = r5
            goto L35
        L2b:
            r6 = 0
            if (r3 != r2) goto L32
            if (r5 != 0) goto L35
        L30:
            r0 = r6
            goto L35
        L32:
            if (r8 != 0) goto L30
            r0 = 1
        L35:
            ye0 r8 = r1.a
            r7.<init>(r0, r3, r8, r4)
            return r7
        L3b:
            ig r8 = new ig
            zv0 r1 = defpackage.zv0.a
            r8.<init>(r0, r2, r1, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg0.r(i31, int):ig");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0037 A[Catch: all -> 0x002d, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000d, B:10:0x0011, B:15:0x0019, B:17:0x0025, B:22:0x0030, B:23:0x0037, B:25:0x003b, B:26:0x0042, B:27:0x0044), top: B:33:0x0003, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003b A[Catch: all -> 0x002d, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000d, B:10:0x0011, B:15:0x0019, B:17:0x0025, B:22:0x0030, B:23:0x0037, B:25:0x003b, B:26:0x0042, B:27:0x0044), top: B:33:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.k85 s(android.content.Context r3, defpackage.og0 r4) {
        /*
            java.lang.Class<qg0> r0 = defpackage.qg0.class
            monitor-enter(r0)
            k85 r1 = defpackage.qg0.a     // Catch: java.lang.Throwable -> L2d
            if (r1 != 0) goto L37
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L2d
            r2 = 30
            if (r1 < r2) goto L37
            og0 r1 = defpackage.og0.e     // Catch: java.lang.Throwable -> L2d
            if (r4 == r1) goto L18
            og0 r1 = defpackage.og0.c     // Catch: java.lang.Throwable -> L2d
            if (r4 != r1) goto L16
            goto L18
        L16:
            r4 = 0
            goto L19
        L18:
            r4 = 1
        L19:
            android.os.Bundle r3 = defpackage.sg0.B(r3)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = "android.net.http.EnableTelemetry"
            boolean r3 = r3.getBoolean(r1, r4)     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L37
            rg0 r3 = new rg0     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            r3.<init>()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            defpackage.qg0.a = r3     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            goto L37
        L2d:
            r3 = move-exception
            goto L46
        L2f:
            r3 = move-exception
            java.lang.String r4 = "qg0"
            java.lang.String r1 = "Exception creating an instance of CronetLoggerImpl"
            android.util.Log.e(r4, r1, r3)     // Catch: java.lang.Throwable -> L2d
        L37:
            k85 r3 = defpackage.qg0.a     // Catch: java.lang.Throwable -> L2d
            if (r3 != 0) goto L42
            pf2 r3 = new pf2     // Catch: java.lang.Throwable -> L2d
            r3.<init>()     // Catch: java.lang.Throwable -> L2d
            defpackage.qg0.a = r3     // Catch: java.lang.Throwable -> L2d
        L42:
            k85 r3 = defpackage.qg0.a     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2d
            return r3
        L46:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2d
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg0.s(android.content.Context, og0):k85");
    }

    public static int t(int i) {
        return (int) TypedValue.applyDimension(1, i, Resources.getSystem().getDisplayMetrics());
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
            Type ownerType = parameterizedType.getOwnerType();
            Type ownerType2 = parameterizedType2.getOwnerType();
            return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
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
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    public static long v(int i, int i2, int i3, int i4) {
        int i5 = 262142;
        int iMin = Math.min(i3, 262142);
        int iMin2 = i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i4, 262142);
        int i6 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
        if (i6 >= 8191) {
            if (i6 < 32767) {
                i5 = 65534;
            } else if (i6 < 65535) {
                i5 = 32766;
            } else {
                if (i6 >= 262143) {
                    gd0.g(i6);
                    throw new x70();
                }
                i5 = 8190;
            }
        }
        return gd0.a(Math.min(i5, i), i2 != Integer.MAX_VALUE ? Math.min(i5, i2) : Integer.MAX_VALUE, iMin, iMin2);
    }

    public static t3 w(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new t3(hh.c(view));
        }
        return null;
    }

    public static Type x(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i = 0; i < length; i++) {
                Class<?> cls3 = interfaces[i];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return x(cls.getGenericInterfaces()[i], interfaces[i], cls2);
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
                    return x(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static Type y(int i, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i >= 0 && i < actualTypeArguments.length) {
            Type type = actualTypeArguments[i];
            return type instanceof WildcardType ? ((WildcardType) type).getUpperBounds()[0] : type;
        }
        StringBuilder sbR = pk4.r(i, "Index ", " not in range [0,");
        sbR.append(actualTypeArguments.length);
        sbR.append(") for ");
        sbR.append(parameterizedType);
        throw new IllegalArgumentException(sbR.toString());
    }

    public static int z(int i) {
        int i2 = x60.c(i) > 0.4d ? -16777216 : -1;
        return Build.VERSION.SDK_INT >= 26 ? Color.argb(0.8f, Color.red(i2) / 255.0f, Color.green(i2) / 255.0f, Color.blue(i2) / 255.0f) : Color.argb(204, Color.red(i2), Color.green(i2), Color.blue(i2));
    }

    public abstract List n(String str, List list);
}
