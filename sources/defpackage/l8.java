package defpackage;

import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l8 extends sp2 {
    public final int a;

    public l8(int i) {
        this.a = i;
    }

    public static l8 b(int i) throws InvalidAlgorithmParameterException {
        if (i == 16 || i == 32) {
            return new l8(i);
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit are supported", Integer.valueOf(i * 8)));
    }

    @Override // defpackage.sp2
    public final boolean a() {
        return false;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof l8) && ((l8) obj).a == this.a;
    }

    public final int hashCode() {
        return Objects.hash(l8.class, Integer.valueOf(this.a));
    }

    public final String toString() {
        return pk4.n(new StringBuilder("AesCmac PRF Parameters ("), this.a, "-byte key)");
    }
}
