package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mp5 extends fn5 {
    private static final Map zzd = new ConcurrentHashMap();
    private int zzb;
    protected ks5 zzc;

    public mp5() {
        this.zza = 0;
        this.zzb = -1;
        this.zzc = ks5.f;
    }

    public static mp5 k(Class cls) {
        Map map = zzd;
        mp5 mp5Var = (mp5) map.get(cls);
        if (mp5Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                mp5Var = (mp5) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (mp5Var != null) {
            return mp5Var;
        }
        mp5 mp5Var2 = (mp5) ((mp5) vs5.e(cls)).n(6);
        if (mp5Var2 != null) {
            map.put(cls, mp5Var2);
            return mp5Var2;
        }
        ki4.i();
        return null;
    }

    public static void l(Class cls, mp5 mp5Var) {
        mp5Var.f();
        zzd.put(cls, mp5Var);
    }

    public static Object m(Method method, mp5 mp5Var, Object... objArr) {
        try {
            return method.invoke(mp5Var, objArr);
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

    @Override // defpackage.fn5
    public final int b(pr5 pr5Var) {
        if (e()) {
            int iC = pr5Var.c(this);
            if (iC >= 0) {
                return iC;
            }
            ki4.j(String.valueOf(iC).length() + 42, iC);
            return 0;
        }
        int i = this.zzb & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iC2 = pr5Var.c(this);
        if (iC2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iC2;
            return iC2;
        }
        ki4.j(String.valueOf(iC2).length() + 42, iC2);
        return 0;
    }

    public final void d(fo5 fo5Var) {
        pr5 pr5VarA = kr5.c.a(getClass());
        v15 v15Var = fo5Var.a;
        if (v15Var == null) {
            v15Var = new v15(fo5Var);
        }
        pr5VarA.h(this, v15Var);
    }

    public final boolean e() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return kr5.c.a(getClass()).i(this, (mp5) obj);
    }

    public final void f() {
        this.zzb &= Integer.MAX_VALUE;
    }

    public final gp5 g() {
        return (gp5) n(5);
    }

    public final gp5 h() {
        gp5 gp5Var = (gp5) n(5);
        gp5Var.g(this);
        return gp5Var;
    }

    public final int hashCode() {
        if (e()) {
            return kr5.c.a(getClass()).d(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iD = kr5.c.a(getClass()).d(this);
        this.zza = iD;
        return iD;
    }

    public final void i() {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final int j() {
        if (e()) {
            int iC = kr5.c.a(getClass()).c(this);
            if (iC >= 0) {
                return iC;
            }
            ki4.j(String.valueOf(iC).length() + 42, iC);
            return 0;
        }
        int i = this.zzb & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iC2 = kr5.c.a(getClass()).c(this);
        if (iC2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iC2;
            return iC2;
        }
        ki4.j(String.valueOf(iC2).length() + 42, iC2);
        return 0;
    }

    public abstract Object n(int i);

    public final String toString() {
        String string = super.toString();
        char[] cArr = dr5.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        dr5.b(this, sb, 0);
        return sb.toString();
    }
}
