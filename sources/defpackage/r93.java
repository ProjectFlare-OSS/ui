package defpackage;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r93 {
    public static final BigInteger e;
    public static final BigInteger f;
    public Integer a;
    public BigInteger b;
    public s93 c;
    public t93 d;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
        e = bigIntegerValueOf;
        f = bigIntegerValueOf.pow(256);
    }

    public final u93 a() {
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
            ki4.s("hash type is not set");
            return null;
        }
        if (this.d == null) {
            ki4.s("variant is not set");
            return null;
        }
        if (num.intValue() < 2048) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 2048 bits", this.a));
        }
        BigInteger bigInteger = this.b;
        int iCompareTo = bigInteger.compareTo(u93.e);
        if (iCompareTo != 0) {
            if (iCompareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (bigInteger.mod(e).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (bigInteger.compareTo(f) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }
        return new u93(this.a.intValue(), this.b, this.d, this.c);
    }
}
