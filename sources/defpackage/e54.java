package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e54 {
    public static b54 a(Object obj) {
        la1 la1Var = (la1) obj;
        b54 b54Var = la1Var.unknownFields;
        if (b54Var != b54.f) {
            return b54Var;
        }
        b54 b54Var2 = new b54(0, new int[8], new Object[8], true);
        la1Var.unknownFields = b54Var2;
        return b54Var2;
    }

    public static boolean b(int i, y40 y40Var, Object obj) throws an1, en1, zm1 {
        int i2 = y40Var.b;
        x40 x40Var = (x40) y40Var.e;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            y40Var.p0(0);
            ((b54) obj).c(i3 << 3, Long.valueOf(x40Var.s()));
            return true;
        }
        if (i4 == 1) {
            y40Var.p0(1);
            ((b54) obj).c((i3 << 3) | 1, Long.valueOf(x40Var.p()));
            return true;
        }
        if (i4 == 2) {
            ((b54) obj).c((i3 << 3) | 2, y40Var.q());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw en1.b();
            }
            y40Var.p0(5);
            ((b54) obj).c(5 | (i3 << 3), Integer.valueOf(x40Var.o()));
            return true;
        }
        b54 b54Var = new b54(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new en1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (y40Var.c() != Integer.MAX_VALUE && b(i7, y40Var, b54Var)) {
        }
        if (i6 != y40Var.b) {
            throw new en1("Protocol message end-group tag did not match expected tag.");
        }
        if (b54Var.e) {
            b54Var.e = false;
        }
        ((b54) obj).c(i5 | 3, b54Var);
        return true;
    }
}
