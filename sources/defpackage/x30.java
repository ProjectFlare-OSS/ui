package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x30 {
    public static final x30 c = new x30();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap map, w30 w30Var, rv1 rv1Var, Class cls) {
        rv1 rv1Var2 = (rv1) map.get(w30Var);
        if (rv1Var2 == null || rv1Var == rv1Var2) {
            if (rv1Var2 == null) {
                map.put(w30Var, rv1Var);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + w30Var.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + rv1Var2 + ", new value " + rv1Var);
    }

    public final v30 a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.a;
        if (superclass != null) {
            v30 v30VarA = (v30) map2.get(superclass);
            if (v30VarA == null) {
                v30VarA = a(superclass, null);
            }
            map.putAll(v30VarA.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            v30 v30VarA2 = (v30) map2.get(cls2);
            if (v30VarA2 == null) {
                v30VarA2 = a(cls2, null);
            }
            for (Map.Entry entry : v30VarA2.b.entrySet()) {
                b(map, (w30) entry.getKey(), (rv1) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            pi2 pi2Var = (pi2) method.getAnnotation(pi2.class);
            if (pi2Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!bw1.class.isAssignableFrom(parameterTypes[0])) {
                        xw.l("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                rv1 rv1VarValue = pi2Var.value();
                if (parameterTypes.length > 1) {
                    if (!rv1.class.isAssignableFrom(parameterTypes[1])) {
                        xw.l("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (rv1VarValue != rv1.ON_ANY) {
                        xw.l("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    xw.l("cannot have more than 2 params");
                    return null;
                }
                b(map, new w30(method, i), rv1VarValue, cls);
                z = true;
            }
        }
        v30 v30Var = new v30(map);
        map2.put(cls, v30Var);
        this.b.put(cls, Boolean.valueOf(z));
        return v30Var;
    }
}
