package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u30 implements s30, xq1, vq1 {
    public static final Map b;
    public final Class a;

    static {
        List listS = ei4.s(o81.class, q81.class, e91.class, f91.class, g91.class, h91.class, i91.class, j91.class, k91.class, l91.class, p81.class, r81.class, s81.class, t81.class, u81.class, v81.class, w81.class, x81.class, y81.class, z81.class, b91.class, c91.class, d91.class);
        ArrayList arrayList = new ArrayList(m50.E(listS, 10));
        int i = 0;
        for (Object obj : listS) {
            int i2 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            arrayList.add(new gm2((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = y32.O(arrayList);
    }

    public u30(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // defpackage.s30
    public final Class a() {
        return this.a;
    }

    public final String b() {
        String strJ;
        Class cls = this.a;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String strJ2 = rj2.j(cls.getName());
            return strJ2 == null ? cls.getCanonicalName() : strJ2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (strJ = rj2.j(componentType.getName())) != null) {
            strConcat = strJ.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    public final String c() {
        String strI;
        Class cls = this.a;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String strI2 = rj2.I(cls.getName());
                return strI2 == null ? cls.getSimpleName() : strI2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (strI = rj2.I(componentType.getName())) != null) {
                strConcat = strI.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return bs3.f0(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int iR = bs3.R(simpleName, '$', 0, 6);
            return iR == -1 ? simpleName : simpleName.substring(iR + 1, simpleName.length());
        }
        return bs3.f0(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean d(Object obj) {
        Class clsX = this.a;
        clsX.getClass();
        Map map = b;
        map.getClass();
        Integer num = (Integer) map.get(clsX);
        if (num != null) {
            return z34.C(num.intValue(), obj);
        }
        if (clsX.isPrimitive()) {
            clsX = cf1.x(x33.a(clsX));
        }
        return clsX.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof u30) && cf1.x(this).equals(cf1.x((u30) obj));
    }

    public final int hashCode() {
        return cf1.x(this).hashCode();
    }

    public final String toString() {
        return this.a.toString() + " (Kotlin reflection is not available)";
    }
}
