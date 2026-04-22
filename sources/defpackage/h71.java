package defpackage;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h71 {
    public static final ul3 b = new ul3(0);
    public final /* synthetic */ m71 a;

    public h71(m71 m71Var) {
        this.a = m71Var;
    }

    public static Class b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        ul3 ul3Var = b;
        ul3 ul3Var2 = (ul3) ul3Var.get(classLoader);
        if (ul3Var2 == null) {
            ul3Var2 = new ul3(0);
            ul3Var.put(classLoader, ul3Var2);
        }
        Class cls = (Class) ul3Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        ul3Var2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new x70(s82.q("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new x70(s82.q("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final w61 a(String str) {
        try {
            return (w61) c(this.a.t.g.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new x70(s82.q("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new x70(s82.q("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new x70(s82.q("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new x70(s82.q("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
