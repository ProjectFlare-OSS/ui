package ads_mobile_sdk;

import defpackage.ki4;
import defpackage.nt4;
import defpackage.pk4;
import defpackage.xm4;
import defpackage.xt4;
import defpackage.xw;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ro0 extends g {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    private static final Map<Class<?>, ro0> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    public s63 b = s63.f;

    public static ro0 a(ro0 ro0Var, ds dsVar, oh0 oh0Var) {
        ro0 ro0Var2 = (ro0) ro0Var.a(4, (ro0) null);
        try {
            r92 r92Var = r92.c;
            r92Var.getClass();
            xt4 xt4VarA = r92Var.a(ro0Var2.getClass());
            es esVar = dsVar.c;
            if (esVar == null) {
                esVar = new es(dsVar);
            }
            xt4VarA.a(ro0Var2, esVar, oh0Var);
            xt4VarA.c(ro0Var2);
            return ro0Var2;
        } catch (sa1 e) {
            if (e.a) {
                throw new sa1(e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof sa1) {
                throw ((sa1) e2.getCause());
            }
            throw new sa1(e2);
        } catch (nt4 e3) {
            ki4.l(e3.getMessage());
            return null;
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof sa1) {
                throw ((sa1) e4.getCause());
            }
            throw e4;
        }
    }

    public static g41 f() {
        return g41.e;
    }

    public static le1 g() {
        return le1.e;
    }

    public static s92 h() {
        return s92.e;
    }

    public abstract Object a(int i, ro0 ro0Var);

    public final Object b() {
        return a(3, (ro0) null);
    }

    public final void c() {
        this.a = 0;
    }

    public final void d() {
        a(MEMOIZED_SERIALIZED_SIZE_MASK);
    }

    public final po0 e() {
        return (po0) a(5, (ro0) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        r92 r92Var = r92.c;
        r92Var.getClass();
        return r92Var.a(getClass()).b(this, (ro0) obj);
    }

    public final int hashCode() {
        if (j()) {
            r92 r92Var = r92.c;
            r92Var.getClass();
            return r92Var.a(getClass()).d(this);
        }
        if (this.a == 0) {
            r92 r92Var2 = r92.c;
            r92Var2.getClass();
            this.a = r92Var2.a(getClass()).d(this);
        }
        return this.a;
    }

    public final ro0 i() {
        return (ro0) a(6, (ro0) null);
    }

    public final boolean j() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void k() {
        r92 r92Var = r92.c;
        r92Var.getClass();
        r92Var.a(getClass()).c(this);
        this.memoizedSerializedSize &= MEMOIZED_SERIALIZED_SIZE_MASK;
    }

    public final void l() {
        this.memoizedSerializedSize &= MEMOIZED_SERIALIZED_SIZE_MASK;
    }

    public final ro0 m() {
        return (ro0) a(4, (ro0) null);
    }

    public final po0 n() {
        po0 po0Var = (po0) a(5, (ro0) null);
        if (po0Var.a.equals(this)) {
            return po0Var;
        }
        po0Var.b();
        po0.a(po0Var.b, this);
        return po0Var;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = dh1.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        dh1.a(this, sb, 0);
        return sb.toString();
    }

    public static ro0 a(ro0 ro0Var) throws sa1 {
        if (ro0Var == null || a(ro0Var, true)) {
            return ro0Var;
        }
        ki4.l(new nt4().getMessage());
        return null;
    }

    @Override // ads_mobile_sdk.g
    public final int a(xt4 xt4Var) {
        int iB;
        int iB2;
        if (j()) {
            if (xt4Var == null) {
                r92 r92Var = r92.c;
                r92Var.getClass();
                iB2 = r92Var.a(getClass()).b(this);
            } else {
                iB2 = xt4Var.b(this);
            }
            if (iB2 >= 0) {
                return iB2;
            }
            xw.p(pk4.k(iB2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize & MEMOIZED_SERIALIZED_SIZE_MASK;
        if (i != MEMOIZED_SERIALIZED_SIZE_MASK) {
            return i;
        }
        if (xt4Var == null) {
            r92 r92Var2 = r92.c;
            r92Var2.getClass();
            iB = r92Var2.a(getClass()).b(this);
        } else {
            iB = xt4Var.b(this);
        }
        a(iB);
        return iB;
    }

    public static Object a(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            ki4.m("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    ki4.m("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static final boolean a(ro0 ro0Var, boolean z) {
        byte bByteValue = ((Byte) ro0Var.a(1, (ro0) null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        r92 r92Var = r92.c;
        r92Var.getClass();
        boolean zA = r92Var.a(ro0Var.getClass()).a(ro0Var);
        if (z) {
            ro0Var.a(2, zA ? ro0Var : null);
        }
        return zA;
    }

    public static ro0 a(ro0 ro0Var, byte[] bArr, int i, oh0 oh0Var) throws sa1 {
        if (i == 0) {
            return ro0Var;
        }
        ro0 ro0Var2 = (ro0) ro0Var.a(4, (ro0) null);
        try {
            r92 r92Var = r92.c;
            r92Var.getClass();
            xt4 xt4VarA = r92Var.a(ro0Var2.getClass());
            xt4VarA.a(ro0Var2, bArr, 0, i, new yh(oh0Var));
            xt4VarA.c(ro0Var2);
            return ro0Var2;
        } catch (sa1 e) {
            if (e.a) {
                throw new sa1(e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof sa1) {
                throw ((sa1) e2.getCause());
            }
            throw new sa1(e2);
        } catch (IndexOutOfBoundsException unused) {
            ki4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        } catch (nt4 e3) {
            ki4.l(e3.getMessage());
            return null;
        }
    }

    public static void a(Class cls, ro0 ro0Var) {
        ro0Var.memoizedSerializedSize &= MEMOIZED_SERIALIZED_SIZE_MASK;
        defaultInstanceMap.put(cls, ro0Var);
    }

    public final void a(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (i & MEMOIZED_SERIALIZED_SIZE_MASK) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        } else {
            xw.p(pk4.k(i, "serialized size must be non-negative, was "));
        }
    }

    public final void a(is isVar) {
        r92 r92Var = r92.c;
        r92Var.getClass();
        xt4 xt4VarA = r92Var.a(getClass());
        js jsVar = isVar.a;
        if (jsVar == null) {
            jsVar = new js(isVar);
        }
        xt4VarA.a((Object) this, (xm4) jsVar);
    }

    public static ro0 a(Class cls) {
        Map<Class<?>, ro0> map = defaultInstanceMap;
        ro0 ro0Var = map.get(cls);
        if (ro0Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                ro0Var = map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (ro0Var != null) {
            return ro0Var;
        }
        ro0 ro0VarI = ((ro0) g73.a(cls)).i();
        if (ro0VarI != null) {
            map.put(cls, ro0VarI);
            return ro0VarI;
        }
        ki4.i();
        return null;
    }
}
