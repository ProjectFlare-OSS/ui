package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class us0 extends l22 {
    public final u8 a;
    public final ts0 b;
    public final g8 c;
    public final v8 d;

    public us0(u8 u8Var, ts0 ts0Var, g8 g8Var, v8 v8Var) {
        this.a = u8Var;
        this.b = ts0Var;
        this.c = g8Var;
        this.d = v8Var;
    }

    public static o14 b() {
        o14 o14Var = new o14(15, false);
        o14Var.b = null;
        o14Var.c = null;
        o14Var.d = null;
        o14Var.e = v8.l;
        return o14Var;
    }

    @Override // defpackage.sp2
    public final boolean a() {
        return this.d != v8.l;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof us0)) {
            return false;
        }
        us0 us0Var = (us0) obj;
        return us0Var.a == this.a && us0Var.b == this.b && us0Var.c == this.c && us0Var.d == this.d;
    }

    public final int hashCode() {
        return Objects.hash(us0.class, this.a, this.b, this.c, this.d);
    }

    public final String toString() {
        return "ECDSA Parameters (variant: " + this.d + ", hashType: " + this.c + ", encoding: " + this.a + ", curve: " + this.b + ")";
    }
}
