package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lv5 extends kt5 {
    private static final Map zzb = new ConcurrentHashMap();
    protected lx5 zzc;
    private int zzd;

    public lv5() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = lx5.e;
    }

    public static lv5 h(Class cls) {
        Map map = zzb;
        lv5 lv5Var = (lv5) map.get(cls);
        if (lv5Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                lv5Var = (lv5) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (lv5Var != null) {
            return lv5Var;
        }
        lv5 lv5Var2 = (lv5) ((lv5) px5.g(cls)).f(6);
        if (lv5Var2 != null) {
            map.put(cls, lv5Var2);
            return lv5Var2;
        }
        ki4.i();
        return null;
    }

    public static Object i(Method method, lv5 lv5Var, Object... objArr) {
        try {
            return method.invoke(lv5Var, objArr);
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

    public static void k(Class cls, lv5 lv5Var) {
        lv5Var.j();
        zzb.put(cls, lv5Var);
    }

    @Override // defpackage.kt5
    public final void a(mu5 mu5Var) {
        gx5 gx5VarA = ax5.c.a(getClass());
        c65 c65Var = mu5Var.l;
        if (c65Var == null) {
            c65Var = new c65(mu5Var);
        }
        gx5VarA.f(this, c65Var);
    }

    @Override // defpackage.kt5
    public final int b(gx5 gx5Var) {
        if (e()) {
            int iE = gx5Var.e(this);
            if (iE >= 0) {
                return iE;
            }
            xw.p(pk4.k(iE, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iE2 = gx5Var.e(this);
        if (iE2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iE2;
            return iE2;
        }
        xw.p(pk4.k(iE2, "serialized size must be non-negative, was "));
        return 0;
    }

    @Override // defpackage.kt5
    public final int c() {
        if (e()) {
            int iE = ax5.c.a(getClass()).e(this);
            if (iE >= 0) {
                return iE;
            }
            xw.p(pk4.k(iE, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iE2 = ax5.c.a(getClass()).e(this);
        if (iE2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iE2;
            return iE2;
        }
        xw.p(pk4.k(iE2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final void d() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean e() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return ax5.c.a(getClass()).c(this, (lv5) obj);
    }

    public abstract Object f(int i);

    public final iv5 g() {
        return (iv5) f(5);
    }

    public final int hashCode() {
        if (e()) {
            return ax5.c.a(getClass()).g(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iG = ax5.c.a(getClass()).g(this);
        this.zza = iG;
        return iG;
    }

    public final void j() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = ww5.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        ww5.c(this, sb, 0);
        return sb.toString();
    }
}
