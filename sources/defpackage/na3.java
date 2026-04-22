package defpackage;

import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class na3 extends l22 {
    public static final BigInteger g = BigInteger.valueOf(65537);
    public final int a;
    public final BigInteger b;
    public final ma3 c;
    public final la3 d;
    public final la3 e;
    public final int f;

    public na3(int i, BigInteger bigInteger, ma3 ma3Var, la3 la3Var, la3 la3Var2, int i2) {
        this.a = i;
        this.b = bigInteger;
        this.c = ma3Var;
        this.d = la3Var;
        this.e = la3Var2;
        this.f = i2;
    }

    public static ka3 b() {
        ka3 ka3Var = new ka3();
        ka3Var.a = null;
        ka3Var.b = g;
        ka3Var.c = null;
        ka3Var.d = null;
        ka3Var.e = null;
        ka3Var.f = ma3.e;
        return ka3Var;
    }

    @Override // defpackage.sp2
    public final boolean a() {
        return this.c != ma3.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof na3)) {
            return false;
        }
        na3 na3Var = (na3) obj;
        return na3Var.a == this.a && Objects.equals(na3Var.b, this.b) && Objects.equals(na3Var.c, this.c) && Objects.equals(na3Var.d, this.d) && Objects.equals(na3Var.e, this.e) && na3Var.f == this.f;
    }

    public final int hashCode() {
        return Objects.hash(na3.class, Integer.valueOf(this.a), this.b, this.c, this.d, this.e, Integer.valueOf(this.f));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RSA SSA PSS Parameters (variant: ");
        sb.append(this.c);
        sb.append(", signature hashType: ");
        sb.append(this.d);
        sb.append(", mgf1 hashType: ");
        sb.append(this.e);
        sb.append(", saltLengthBytes: ");
        sb.append(this.f);
        sb.append(", publicExponent: ");
        sb.append(this.b);
        sb.append(", and ");
        return pk4.n(sb, this.a, "-bit modulus)");
    }
}
