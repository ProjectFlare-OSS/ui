package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class la1 extends y1 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, la1> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected b54 unknownFields;

    public la1() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = b54.f;
    }

    public static la1 d(Class cls) {
        la1 la1Var = defaultInstanceMap.get(cls);
        if (la1Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                la1Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (la1Var != null) {
            return la1Var;
        }
        la1 la1Var2 = (la1) ((la1) g64.d(cls)).c(6);
        if (la1Var2 != null) {
            defaultInstanceMap.put(cls, la1Var2);
            return la1Var2;
        }
        ki4.i();
        return null;
    }

    public static Object e(Method method, la1 la1Var, Object... objArr) {
        try {
            return method.invoke(la1Var, objArr);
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

    public static final boolean f(la1 la1Var, boolean z) {
        byte bByteValue = ((Byte) la1Var.c(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        qy2 qy2Var = qy2.c;
        qy2Var.getClass();
        boolean zC = qy2Var.a(la1Var.getClass()).c(la1Var);
        if (z) {
            la1Var.c(2);
        }
        return zC;
    }

    public static void j(Class cls, la1 la1Var) {
        la1Var.h();
        defaultInstanceMap.put(cls, la1Var);
    }

    @Override // defpackage.y1
    public final int a(nd3 nd3Var) {
        int iH;
        int iH2;
        if (g()) {
            if (nd3Var == null) {
                qy2 qy2Var = qy2.c;
                qy2Var.getClass();
                iH2 = qy2Var.a(getClass()).h(this);
            } else {
                iH2 = nd3Var.h(this);
            }
            if (iH2 >= 0) {
                return iH2;
            }
            xw.p(pk4.k(iH2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (nd3Var == null) {
            qy2 qy2Var2 = qy2.c;
            qy2Var2.getClass();
            iH = qy2Var2.a(getClass()).h(this);
        } else {
            iH = nd3Var.h(this);
        }
        k(iH);
        return iH;
    }

    @Override // defpackage.y1
    public final void b(c50 c50Var) {
        qy2 qy2Var = qy2.c;
        qy2Var.getClass();
        nd3 nd3VarA = qy2Var.a(getClass());
        te2 te2Var = c50Var.a;
        if (te2Var == null) {
            te2Var = new te2(c50Var);
        }
        nd3VarA.i(this, te2Var);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        qy2 qy2Var = qy2.c;
        qy2Var.getClass();
        return qy2Var.a(getClass()).f(this, (la1) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            qy2 qy2Var = qy2.c;
            qy2Var.getClass();
            return qy2Var.a(getClass()).g(this);
        }
        if (this.memoizedHashCode == 0) {
            qy2 qy2Var2 = qy2.c;
            qy2Var2.getClass();
            this.memoizedHashCode = qy2Var2.a(getClass()).g(this);
        }
        return this.memoizedHashCode;
    }

    public final la1 i() {
        return (la1) c(4);
    }

    public final void k(int i) {
        if (i < 0) {
            xw.p(pk4.k(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        }
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = d92.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        d92.c(this, sb, 0);
        return sb.toString();
    }
}
