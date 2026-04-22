package defpackage;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ga3 implements cz2 {
    public static final byte[] f = new byte[0];
    public static final byte[] g = {0};
    public final RSAPublicKey a;
    public final String b;
    public final byte[] c;
    public final byte[] d;
    public final Provider e;

    public ga3(RSAPublicKey rSAPublicKey, s93 s93Var, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!s82.g(2)) {
            ki4.s("Can not use RSA-PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        t74.b(rSAPublicKey.getModulus().bitLength());
        t74.c(rSAPublicKey.getPublicExponent());
        this.a = rSAPublicKey;
        this.b = c(s93Var);
        this.c = bArr;
        this.d = bArr2;
        this.e = provider;
    }

    public static ga3 b(ca3 ca3Var, Provider provider) throws NoSuchAlgorithmException {
        KeyFactory keyFactory = KeyFactory.getInstance("RSA", provider);
        BigInteger bigInteger = ca3Var.p;
        u93 u93Var = ca3Var.o;
        return new ga3((RSAPublicKey) keyFactory.generatePublic(new RSAPublicKeySpec(bigInteger, u93Var.b)), u93Var.d, ca3Var.q.b(), u93Var.c.equals(t93.d) ? g : f, provider);
    }

    public static String c(s93 s93Var) throws GeneralSecurityException {
        if (s93Var == s93.b) {
            return "SHA256withRSA";
        }
        if (s93Var == s93.c) {
            return "SHA384withRSA";
        }
        if (s93Var == s93.d) {
            return "SHA512withRSA";
        }
        ki4.s("unknown hash type");
        return null;
    }

    @Override // defpackage.cz2
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        boolean zVerify;
        byte[] bArr3 = this.c;
        if (!j74.b(bArr3, bArr)) {
            ki4.s("Invalid signature (output prefix mismatch)");
            return;
        }
        Signature signature = Signature.getInstance(this.b, this.e);
        signature.initVerify(this.a);
        signature.update(bArr2);
        byte[] bArr4 = this.d;
        if (bArr4.length > 0) {
            signature.update(bArr4);
        }
        try {
            zVerify = signature.verify(Arrays.copyOfRange(bArr, bArr3.length, bArr.length));
        } catch (RuntimeException unused) {
            zVerify = false;
        }
        if (zVerify) {
            return;
        }
        ki4.s("Invalid signature");
    }
}
