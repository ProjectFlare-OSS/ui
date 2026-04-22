package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c54 {
    public static z44 a(Object obj) {
        ja1 ja1Var = (ja1) obj;
        z44 z44Var = ja1Var.unknownFields;
        if (z44Var != z44.f) {
            return z44Var;
        }
        z44 z44VarC = z44.c();
        ja1Var.unknownFields = z44VarC;
        return z44VarC;
    }

    public static boolean b(int i, y40 y40Var, Object obj) throws bn1, an1, cn1 {
        int i2 = y40Var.b;
        s40 s40Var = (s40) y40Var.e;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            y40Var.p0(0);
            ((z44) obj).d(i3 << 3, Long.valueOf(s40Var.j()));
            return true;
        }
        if (i4 == 1) {
            y40Var.p0(1);
            ((z44) obj).d((i3 << 3) | 1, Long.valueOf(s40Var.h()));
            return true;
        }
        if (i4 == 2) {
            ((z44) obj).d((i3 << 3) | 2, y40Var.o());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                if (i != 0) {
                    return false;
                }
                throw new cn1("Protocol message end-group tag did not match expected tag.");
            }
            if (i4 != 5) {
                throw cn1.b();
            }
            y40Var.p0(5);
            ((z44) obj).d(5 | (i3 << 3), Integer.valueOf(s40Var.g()));
            return true;
        }
        z44 z44VarC = z44.c();
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new cn1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (y40Var.c() != Integer.MAX_VALUE && b(i7, y40Var, z44VarC)) {
        }
        if (i6 != y40Var.b) {
            throw new cn1("Protocol message end-group tag did not match expected tag.");
        }
        if (z44VarC.e) {
            z44VarC.e = false;
        }
        ((z44) obj).d(i5 | 3, z44VarC);
        return true;
    }
}
