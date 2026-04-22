package defpackage;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ka3 {
    public static final BigInteger g;
    public static final BigInteger h;
    public Integer a;
    public BigInteger b;
    public la3 c;
    public la3 d;
    public Integer e;
    public ma3 f;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
        g = bigIntegerValueOf;
        h = bigIntegerValueOf.pow(256);
    }

    public final na3 a() {
        Integer num = this.a;
        if (num == null) {
            ki4.s("key size is not set");
            return null;
        }
        if (this.b == null) {
            ki4.s("publicExponent is not set");
            return null;
        }
        if (this.c == null) {
            ki4.s("signature hash type is not set");
            return null;
        }
        if (this.d == null) {
            ki4.s("mgf1 hash type is not set");
            return null;
        }
        if (this.f == null) {
            ki4.s("variant is not set");
            return null;
        }
        if (this.e == null) {
            ki4.s("salt length is not set");
            return null;
        }
        if (num.intValue() < 2048) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least %d bits", this.a, 2048));
        }
        if (this.c != this.d) {
            ki4.s("MGF1 hash is different from signature hash");
            return null;
        }
        BigInteger bigInteger = this.b;
        int iCompareTo = bigInteger.compareTo(na3.g);
        if (iCompareTo != 0) {
            if (iCompareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (bigInteger.mod(g).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (bigInteger.compareTo(h) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }
        return new na3(this.a.intValue(), this.b, this.f, this.c, this.d, this.e.intValue());
    }

    public final void b(int i) {
        if (i < 0) {
            throw new GeneralSecurityException(String.format("Invalid salt length in bytes %d; salt length must be positive", Integer.valueOf(i)));
        }
        this.e = Integer.valueOf(i);
    }
}
