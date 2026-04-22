package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ka1 {
    public static final ConcurrentHashMap d = new ConcurrentHashMap();
    public int a = 0;
    public int b = -1;
    public a54 c = a54.e;

    public static ka1 b(Class cls) {
        ConcurrentHashMap concurrentHashMap = d;
        ka1 ka1Var = (ka1) concurrentHashMap.get(cls);
        if (ka1Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                ka1Var = (ka1) concurrentHashMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (ka1Var != null) {
            return ka1Var;
        }
        ka1 ka1Var2 = (ka1) ((ka1) f64.b(cls)).a(6);
        if (ka1Var2 != null) {
            concurrentHashMap.put(cls, ka1Var2);
            return ka1Var2;
        }
        ki4.i();
        return null;
    }

    public static Object c(Method method, ka1 ka1Var, Object... objArr) {
        try {
            return method.invoke(ka1Var, objArr);
        } catch (IllegalAccessException e) {
            ki4.m("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            ki4.m("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static final boolean d(ka1 ka1Var, boolean z) {
        byte bByteValue = ((Byte) ka1Var.a(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        py2 py2Var = py2.c;
        py2Var.getClass();
        boolean zC = py2Var.a(ka1Var.getClass()).c(ka1Var);
        if (z) {
            ka1Var.a(2);
        }
        return zC;
    }

    public abstract Object a(int i);

    public final boolean e() {
        return (this.b & Integer.MIN_VALUE) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        py2 py2Var = py2.c;
        py2Var.getClass();
        return py2Var.a(getClass()).e(this, (ka1) obj);
    }

    public final ka1 f() {
        return (ka1) a(4);
    }

    public final int hashCode() {
        if (e()) {
            py2 py2Var = py2.c;
            py2Var.getClass();
            return py2Var.a(getClass()).f(this);
        }
        if (this.a == 0) {
            py2 py2Var2 = py2.c;
            py2Var2.getClass();
            this.a = py2Var2.a(getClass()).f(this);
        }
        return this.a;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = c92.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        c92.c(this, sb, 0);
        return sb.toString();
    }
}
