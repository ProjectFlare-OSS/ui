package com.google.gson.internal.bind;

import com.google.gson.internal.Excluder;
import defpackage.a44;
import defpackage.b43;
import defpackage.bq1;
import defpackage.c43;
import defpackage.d43;
import defpackage.gq1;
import defpackage.jq1;
import defpackage.ki4;
import defpackage.mq1;
import defpackage.pk4;
import defpackage.rj2;
import defpackage.rl5;
import defpackage.t83;
import defpackage.tg2;
import defpackage.uq1;
import defpackage.x34;
import defpackage.zz0;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ReflectiveTypeAdapterFactory implements x34 {
    public final rl5 a;
    public final int b;
    public final Excluder c;
    public final JsonAdapterAnnotationTypeAdapterFactory d;
    public final List e;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    class AnonymousClass1 extends com.google.gson.b {
        @Override // com.google.gson.b
        public final Object b(jq1 jq1Var) throws IOException {
            jq1Var.m0();
            return null;
        }

        @Override // com.google.gson.b
        public final void c(uq1 uq1Var, Object obj) throws IOException {
            uq1Var.u();
        }

        public final String toString() {
            return "AnonymousOrNonStaticLocalClassAdapter";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static abstract class Adapter<T, A> extends com.google.gson.b {
        public final d43 a;

        public Adapter(d43 d43Var) {
            this.a = d43Var;
        }

        @Override // com.google.gson.b
        public final Object b(jq1 jq1Var) throws IOException {
            if (jq1Var.f0() == 9) {
                jq1Var.b0();
                return null;
            }
            Object objD = d();
            Map map = this.a.a;
            try {
                jq1Var.c();
                while (jq1Var.K()) {
                    c43 c43Var = (c43) map.get(jq1Var.Z());
                    if (c43Var == null) {
                        jq1Var.m0();
                    } else {
                        f(objD, jq1Var, c43Var);
                    }
                }
                jq1Var.n();
                return e(objD);
            } catch (IllegalAccessException e) {
                t83 t83Var = b43.a;
                ki4.m("Unexpected IllegalAccessException occurred (Gson 2.13.2). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
                return null;
            } catch (IllegalStateException e2) {
                throw new mq1(e2);
            }
        }

        @Override // com.google.gson.b
        public final void c(uq1 uq1Var, Object obj) throws IOException {
            if (obj == null) {
                uq1Var.u();
                return;
            }
            uq1Var.d();
            try {
                Iterator it = this.a.b.iterator();
                while (it.hasNext()) {
                    ((c43) it.next()).a(uq1Var, obj);
                }
                uq1Var.n();
            } catch (IllegalAccessException e) {
                t83 t83Var = b43.a;
                ki4.m("Unexpected IllegalAccessException occurred (Gson 2.13.2). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
            }
        }

        public abstract Object d();

        public abstract Object e(Object obj);

        public abstract void f(Object obj, jq1 jq1Var, c43 c43Var);
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class FieldReflectionAdapter<T> extends Adapter<T, T> {
        public final tg2 b;

        public FieldReflectionAdapter(tg2 tg2Var, d43 d43Var) {
            super(d43Var);
            this.b = tg2Var;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object d() {
            return this.b.h();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object e(Object obj) {
            return obj;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final void f(Object obj, jq1 jq1Var, c43 c43Var) throws IllegalAccessException {
            Field field = c43Var.b;
            Object objB = c43Var.f.b(jq1Var);
            if (objB == null && c43Var.g) {
                return;
            }
            if (c43Var.h) {
                throw new bq1("Cannot set value of 'static final' ".concat(b43.d(field, false)));
            }
            field.set(obj, objB);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class RecordAdapter<T> extends Adapter<T, Object[]> {
        public static final HashMap e;
        public final Constructor b;
        public final Object[] c;
        public final HashMap d;

        static {
            HashMap map = new HashMap();
            map.put(Byte.TYPE, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Float.TYPE, Float.valueOf(0.0f));
            map.put(Double.TYPE, Double.valueOf(0.0d));
            map.put(Character.TYPE, (char) 0);
            map.put(Boolean.TYPE, Boolean.FALSE);
            e = map;
        }

        public RecordAdapter(Class cls, d43 d43Var) {
            super(d43Var);
            this.d = new HashMap();
            t83 t83Var = b43.a;
            Constructor constructorP = t83Var.p(cls);
            this.b = constructorP;
            b43.f(constructorP);
            String[] strArrR = t83Var.r(cls);
            for (int i = 0; i < strArrR.length; i++) {
                this.d.put(strArrR[i], Integer.valueOf(i));
            }
            Class<?>[] parameterTypes = this.b.getParameterTypes();
            this.c = new Object[parameterTypes.length];
            for (int i2 = 0; i2 < parameterTypes.length; i2++) {
                this.c[i2] = e.get(parameterTypes[i2]);
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object d() {
            return (Object[]) this.c.clone();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object e(Object obj) {
            Object[] objArr = (Object[]) obj;
            Constructor constructor = this.b;
            try {
                return constructor.newInstance(objArr);
            } catch (IllegalAccessException e2) {
                t83 t83Var = b43.a;
                ki4.m("Unexpected IllegalAccessException occurred (Gson 2.13.2). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e2);
                return null;
            } catch (IllegalArgumentException e3) {
                e = e3;
                throw new RuntimeException("Failed to invoke constructor '" + b43.b(constructor) + "' with args " + Arrays.toString(objArr), e);
            } catch (InstantiationException e4) {
                e = e4;
                throw new RuntimeException("Failed to invoke constructor '" + b43.b(constructor) + "' with args " + Arrays.toString(objArr), e);
            } catch (InvocationTargetException e5) {
                ki4.m("Failed to invoke constructor '" + b43.b(constructor) + "' with args " + Arrays.toString(objArr), e5.getCause());
                return null;
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final void f(Object obj, jq1 jq1Var, c43 c43Var) {
            Object[] objArr = (Object[]) obj;
            String str = c43Var.c;
            Integer num = (Integer) this.d.get(str);
            if (num == null) {
                zz0.l("Could not find the index in the constructor '", b43.b(this.b), "' for field with name '", str, "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
                return;
            }
            int iIntValue = num.intValue();
            Object objB = c43Var.f.b(jq1Var);
            if (objB != null || !c43Var.g) {
                objArr[iIntValue] = objB;
            } else {
                StringBuilder sbS = pk4.s("null is not allowed as value for record component '", str, "' of primitive type; at path ");
                sbS.append(jq1Var.q());
                throw new gq1(sbS.toString());
            }
        }
    }

    public ReflectiveTypeAdapterFactory(rl5 rl5Var, int i, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory, List list) {
        this.a = rl5Var;
        this.b = i;
        this.c = excluder;
        this.d = jsonAdapterAnnotationTypeAdapterFactory;
        this.e = list;
    }

    public static void b(Class cls, String str, Field field, Field field2) {
        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + str + "'; conflict is caused by fields " + b43.c(field) + " and " + b43.c(field2) + "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("duplicate-fields"));
    }

    @Override // defpackage.x34
    public final com.google.gson.b a(com.google.gson.a aVar, a44 a44Var) {
        Class cls = a44Var.a;
        if (!Object.class.isAssignableFrom(cls)) {
            return null;
        }
        t83 t83Var = b43.a;
        if (!Modifier.isStatic(cls.getModifiers()) && (cls.isAnonymousClass() || cls.isLocalClass())) {
            return new AnonymousClass1();
        }
        rj2.t(this.e);
        return b43.a.x(cls) ? new RecordAdapter(cls, c(aVar, a44Var, cls, true)) : new FieldReflectionAdapter(this.a.b(a44Var, true), c(aVar, a44Var, cls, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c5  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r29v0, types: [com.google.gson.internal.bind.ReflectiveTypeAdapterFactory] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.d43 c(com.google.gson.a r30, defpackage.a44 r31, java.lang.Class r32, boolean r33) {
        /*
            Method dump skipped, instruction units count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.c(com.google.gson.a, a44, java.lang.Class, boolean):d43");
    }

    public final boolean d(Field field, boolean z) {
        boolean z2;
        Excluder excluder = this.c;
        excluder.getClass();
        if ((136 & field.getModifiers()) != 0 || field.isSynthetic() || excluder.c(field.getType(), z)) {
            z2 = true;
        } else {
            List list = z ? excluder.a : excluder.b;
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    throw pk4.i(it);
                }
            }
            z2 = false;
        }
        return !z2;
    }
}
