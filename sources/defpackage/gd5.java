package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gd5 extends cb5 {
    private static final Map zzb = new ConcurrentHashMap();
    protected ii5 zzc;
    private int zzd;

    public gd5() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = ii5.f;
    }

    public static void f(Class cls, gd5 gd5Var) {
        gd5Var.e();
        zzb.put(cls, gd5Var);
    }

    public static final boolean i(gd5 gd5Var, boolean z) {
        byte bByteValue = ((Byte) gd5Var.j(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zB = vg5.c.a(gd5Var.getClass()).b(gd5Var);
        if (z) {
            gd5Var.j(2);
        }
        return zB;
    }

    public static gd5 m(Class cls) {
        Map map = zzb;
        gd5 gd5Var = (gd5) map.get(cls);
        if (gd5Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                gd5Var = (gd5) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (gd5Var != null) {
            return gd5Var;
        }
        gd5 gd5Var2 = (gd5) ((gd5) yi5.g(cls)).j(6);
        if (gd5Var2 != null) {
            map.put(cls, gd5Var2);
            return gd5Var2;
        }
        ki4.i();
        return null;
    }

    public static Object n(Method method, gd5 gd5Var, Object... objArr) {
        try {
            return method.invoke(gd5Var, objArr);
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

    @Override // defpackage.cb5
    public final void a(yb5 yb5Var) {
        eh5 eh5VarA = vg5.c.a(getClass());
        c65 c65Var = yb5Var.a;
        if (c65Var == null) {
            c65Var = new c65(yb5Var);
        }
        eh5VarA.e(this, c65Var);
    }

    @Override // defpackage.cb5
    public final int c(eh5 eh5Var) {
        if (h()) {
            int iF = eh5Var.f(this);
            if (iF >= 0) {
                return iF;
            }
            xw.p(pk4.k(iF, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iF2 = eh5Var.f(this);
        if (iF2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iF2;
            return iF2;
        }
        xw.p(pk4.k(iF2, "serialized size must be non-negative, was "));
        return 0;
    }

    @Override // defpackage.cb5
    public final int d() {
        if (h()) {
            int iF = vg5.c.a(getClass()).f(this);
            if (iF >= 0) {
                return iF;
            }
            xw.p(pk4.k(iF, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iF2 = vg5.c.a(getClass()).f(this);
        if (iF2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iF2;
            return iF2;
        }
        xw.p(pk4.k(iF2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final void e() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return vg5.c.a(getClass()).i(this, (gd5) obj);
    }

    public final void g() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean h() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final int hashCode() {
        if (h()) {
            return vg5.c.a(getClass()).d(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iD = vg5.c.a(getClass()).d(this);
        this.zza = iD;
        return iD;
    }

    public abstract Object j(int i);

    public final dd5 k() {
        return (dd5) j(5);
    }

    public final dd5 l() {
        dd5 dd5Var = (dd5) j(5);
        if (!dd5Var.a.equals(this)) {
            if (!dd5Var.b.h()) {
                gd5 gd5Var = (gd5) dd5Var.a.j(4);
                vg5.c.a(gd5Var.getClass()).h(gd5Var, dd5Var.b);
                dd5Var.b = gd5Var;
            }
            gd5 gd5Var2 = dd5Var.b;
            vg5.c.a(gd5Var2.getClass()).h(gd5Var2, this);
        }
        return dd5Var;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = jg5.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        jg5.c(this, sb, 0);
        return sb.toString();
    }
}
