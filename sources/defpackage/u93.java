package defpackage;

import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u93 extends l22 {
    public static final BigInteger e = BigInteger.valueOf(65537);
    public final int a;
    public final BigInteger b;
    public final t93 c;
    public final s93 d;

    public u93(int i, BigInteger bigInteger, t93 t93Var, s93 s93Var) {
        this.a = i;
        this.b = bigInteger;
        this.c = t93Var;
        this.d = s93Var;
    }

    public static r93 b() {
        r93 r93Var = new r93();
        r93Var.a = null;
        r93Var.b = e;
        r93Var.c = null;
        r93Var.d = t93.e;
        return r93Var;
    }

    @Override // defpackage.sp2
    public final boolean a() {
        return this.c != t93.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u93)) {
            return false;
        }
        u93 u93Var = (u93) obj;
        return u93Var.a == this.a && Objects.equals(u93Var.b, this.b) && u93Var.c == this.c && u93Var.d == this.d;
    }

    public final int hashCode() {
        return Objects.hash(u93.class, Integer.valueOf(this.a), this.b, this.c, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RSA SSA PKCS1 Parameters (variant: ");
        sb.append(this.c);
        sb.append(", hashType: ");
        sb.append(this.d);
        sb.append(", publicExponent: ");
        sb.append(this.b);
        sb.append(", and ");
        return pk4.n(sb, this.a, "-bit modulus)");
    }
}
