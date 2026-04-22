package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d54 {
    public static a54 a(Object obj) {
        ka1 ka1Var = (ka1) obj;
        a54 a54Var = ka1Var.c;
        if (a54Var != a54.e) {
            return a54Var;
        }
        a54 a54Var2 = new a54(0, new int[8], new Object[8], true);
        ka1Var.c = a54Var2;
        return a54Var2;
    }

    public static boolean b(Object obj, y40 y40Var) throws bn1, dn1, zm1 {
        int i = y40Var.b;
        v40 v40Var = (v40) y40Var.e;
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            y40Var.p0(0);
            ((a54) obj).b(i2 << 3, Long.valueOf(v40Var.L()));
            return true;
        }
        if (i3 == 1) {
            y40Var.p0(1);
            ((a54) obj).b((i2 << 3) | 1, Long.valueOf(v40Var.J()));
            return true;
        }
        if (i3 == 2) {
            ((a54) obj).b((i2 << 3) | 2, y40Var.p());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw dn1.b();
            }
            y40Var.p0(5);
            ((a54) obj).b((i2 << 3) | 5, Integer.valueOf(v40Var.I()));
            return true;
        }
        a54 a54Var = new a54(0, new int[8], new Object[8], true);
        int i4 = i2 << 3;
        int i5 = i4 | 4;
        while (y40Var.c() != Integer.MAX_VALUE && b(a54Var, y40Var)) {
        }
        if (i5 != y40Var.b) {
            throw new dn1("Protocol message end-group tag did not match expected tag.");
        }
        a54Var.d = false;
        ((a54) obj).b(i4 | 3, a54Var);
        return true;
    }
}
