package defpackage;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.interfaces.RSAPrivateCrtKey;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ea3 implements bz2 {
    public static final byte[] g = new byte[0];
    public static final byte[] h = {0};
    public static final byte[] i = {1, 2, 3};
    public final RSAPrivateCrtKey a;
    public final String b;
    public final byte[] c;
    public final byte[] d;
    public final cz2 e;
    public final Provider f;

    public ea3(RSAPrivateCrtKey rSAPrivateCrtKey, s93 s93Var, byte[] bArr, byte[] bArr2, cz2 cz2Var, Provider provider) throws GeneralSecurityException {
        if (!s82.g(2)) {
            ki4.s("Can not use RSA PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        if (s93Var != s93.b && s93Var != s93.c && s93Var != s93.d) {
            ms1.l(s93Var, "Unsupported hash: ");
            throw null;
        }
        t74.b(rSAPrivateCrtKey.getModulus().bitLength());
        t74.c(rSAPrivateCrtKey.getPublicExponent());
        this.a = rSAPrivateCrtKey;
        this.b = ga3.c(s93Var);
        this.c = bArr;
        this.d = bArr2;
        this.e = cz2Var;
        this.f = provider;
    }
}
