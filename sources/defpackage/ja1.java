package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ja1 extends x1 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Class<?>, ja1> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected z44 unknownFields;

    public ja1() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = z44.f;
    }

    public static ja1 j(Class cls) {
        ja1 ja1Var = defaultInstanceMap.get(cls);
        if (ja1Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                ja1Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (ja1Var != null) {
            return ja1Var;
        }
        ja1 ja1VarA = ((ja1) e64.b(cls)).a();
        if (ja1VarA != null) {
            defaultInstanceMap.put(cls, ja1VarA);
            return ja1VarA;
        }
        ki4.i();
        return null;
    }

    public static Object m(Method method, ja1 ja1Var, Object... objArr) {
        try {
            return method.invoke(ja1Var, objArr);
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

    public static final boolean n(ja1 ja1Var, boolean z) {
        byte bByteValue = ((Byte) ja1Var.i(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        ny2 ny2Var = ny2.c;
        ny2Var.getClass();
        boolean zC = ny2Var.a(ja1Var.getClass()).c(ja1Var);
        if (z) {
            ja1Var.i(2);
        }
        return zC;
    }

    public static ja1 s(ja1 ja1Var, ky kyVar, jy0 jy0Var) throws cn1 {
        hy hyVar = (hy) kyVar;
        byte[] bArr = hyVar.d;
        int iO = hyVar.o();
        int size = hyVar.size();
        s40 s40Var = new s40(bArr, iO, size, true);
        try {
            s40Var.e(size);
            ja1 ja1VarR = ja1Var.r();
            try {
                ny2 ny2Var = ny2.c;
                ny2Var.getClass();
                ld3 ld3VarA = ny2Var.a(ja1VarR.getClass());
                y40 y40Var = s40Var.b;
                if (y40Var == null) {
                    y40Var = new y40(s40Var);
                }
                ld3VarA.g(ja1VarR, y40Var, jy0Var);
                ld3VarA.b(ja1VarR);
                if (s40Var.h != 0) {
                    throw new cn1("Protocol message end-group tag did not match expected tag.");
                }
                if (n(ja1VarR, true)) {
                    return ja1VarR;
                }
                throw new cn1(new v44().getMessage());
            } catch (cn1 e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof cn1) {
                    throw ((cn1) e2.getCause());
                }
                throw new cn1(e2.getMessage(), e2);
            } catch (v44 e3) {
                throw new cn1(e3.getMessage());
            } catch (RuntimeException e4) {
                if (e4.getCause() instanceof cn1) {
                    throw ((cn1) e4.getCause());
                }
                throw e4;
            }
        } catch (cn1 e5) {
            throw new IllegalArgumentException(e5);
        }
    }

    public static ja1 t(ja1 ja1Var, byte[] bArr, jy0 jy0Var) throws cn1 {
        int length = bArr.length;
        if (length != 0) {
            ja1 ja1VarR = ja1Var.r();
            try {
                ny2 ny2Var = ny2.c;
                ny2Var.getClass();
                ld3 ld3VarA = ny2Var.a(ja1VarR.getClass());
                pl plVar = new pl();
                jy0Var.getClass();
                ld3VarA.h(ja1VarR, bArr, 0, length, plVar);
                ld3VarA.b(ja1VarR);
                ja1Var = ja1VarR;
            } catch (cn1 e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof cn1) {
                    throw ((cn1) e2.getCause());
                }
                throw new cn1(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                throw cn1.e();
            } catch (v44 e3) {
                throw new cn1(e3.getMessage());
            }
        }
        if (ja1Var == null || n(ja1Var, true)) {
            return ja1Var;
        }
        throw new cn1(new v44().getMessage());
    }

    public static void u(Class cls, ja1 ja1Var) {
        ja1Var.p();
        defaultInstanceMap.put(cls, ja1Var);
    }

    @Override // defpackage.x1
    public final int b(ld3 ld3Var) {
        int iE;
        int iE2;
        if (o()) {
            if (ld3Var == null) {
                ny2 ny2Var = ny2.c;
                ny2Var.getClass();
                iE2 = ny2Var.a(getClass()).e(this);
            } else {
                iE2 = ld3Var.e(this);
            }
            if (iE2 >= 0) {
                return iE2;
            }
            xw.p(pk4.k(iE2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (ld3Var == null) {
            ny2 ny2Var2 = ny2.c;
            ny2Var2.getClass();
            iE = ny2Var2.a(getClass()).e(this);
        } else {
            iE = ld3Var.e(this);
        }
        v(iE);
        return iE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ny2 ny2Var = ny2.c;
        ny2Var.getClass();
        return ny2Var.a(getClass()).j(this, (ja1) obj);
    }

    @Override // defpackage.x1
    public final void g(d50 d50Var) {
        ny2 ny2Var = ny2.c;
        ny2Var.getClass();
        ld3 ld3VarA = ny2Var.a(getClass());
        wa1 wa1Var = d50Var.a;
        if (wa1Var == null) {
            wa1Var = new wa1(d50Var);
        }
        ld3VarA.i(this, wa1Var);
    }

    public final da1 h() {
        return (da1) i(5);
    }

    public final int hashCode() {
        if (o()) {
            ny2 ny2Var = ny2.c;
            ny2Var.getClass();
            return ny2Var.a(getClass()).f(this);
        }
        if (this.memoizedHashCode == 0) {
            ny2 ny2Var2 = ny2.c;
            ny2Var2.getClass();
            this.memoizedHashCode = ny2Var2.a(getClass()).f(this);
        }
        return this.memoizedHashCode;
    }

    public abstract Object i(int i);

    @Override // defpackage.a92
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final ja1 a() {
        return (ja1) i(6);
    }

    public final hq2 l() {
        return (hq2) i(7);
    }

    public final boolean o() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void p() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // defpackage.x1
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final da1 d() {
        return (da1) i(5);
    }

    public final ja1 r() {
        return (ja1) i(4);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = b92.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        b92.c(this, sb, 0);
        return sb.toString();
    }

    public final void v(int i) {
        if (i < 0) {
            xw.p(pk4.k(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        }
    }
}
