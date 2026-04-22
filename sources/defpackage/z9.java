package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z9 extends w7 {
    public final int a;
    public final int b;
    public final int c;
    public final g8 d;

    public z9(int i, int i2, int i3, g8 g8Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = g8Var;
    }

    public static o14 b() {
        o14 o14Var = new o14(4, false);
        o14Var.b = null;
        o14Var.c = null;
        o14Var.d = null;
        o14Var.e = g8.i;
        return o14Var;
    }

    @Override // defpackage.sp2
    public final boolean a() {
        return this.d != g8.i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z9)) {
            return false;
        }
        z9 z9Var = (z9) obj;
        return z9Var.a == this.a && z9Var.b == this.b && z9Var.c == this.c && z9Var.d == this.d;
    }

    public final int hashCode() {
        return Objects.hash(z9.class, Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesGcm Parameters (variant: ");
        sb.append(this.d);
        sb.append(", ");
        sb.append(this.b);
        sb.append("-byte IV, ");
        sb.append(this.c);
        sb.append("-byte tag, and ");
        return pk4.n(sb, this.a, "-byte key)");
    }
}
