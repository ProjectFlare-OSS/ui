package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h8 extends l22 {
    public final int a;
    public final int b;
    public final g8 c;

    public h8(int i, int i2, g8 g8Var) {
        this.a = i;
        this.b = i2;
        this.c = g8Var;
    }

    public static s15 b() {
        s15 s15Var = new s15(6, false);
        s15Var.b = null;
        s15Var.c = null;
        s15Var.d = g8.f;
        return s15Var;
    }

    @Override // defpackage.sp2
    public final boolean a() {
        return this.c != g8.f;
    }

    public final int c() {
        g8 g8Var = g8.f;
        int i = this.b;
        g8 g8Var2 = this.c;
        if (g8Var2 == g8Var) {
            return i;
        }
        if (g8Var2 == g8.c) {
            return i + 5;
        }
        if (g8Var2 == g8.d) {
            return i + 5;
        }
        if (g8Var2 == g8.e) {
            return i + 5;
        }
        xw.p("Unknown variant");
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h8)) {
            return false;
        }
        h8 h8Var = (h8) obj;
        return h8Var.a == this.a && h8Var.c() == c() && h8Var.c == this.c;
    }

    public final int hashCode() {
        return Objects.hash(h8.class, Integer.valueOf(this.a), Integer.valueOf(this.b), this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AES-CMAC Parameters (variant: ");
        sb.append(this.c);
        sb.append(", ");
        sb.append(this.b);
        sb.append("-byte tags, and ");
        return pk4.n(sb, this.a, "-byte key)");
    }
}
