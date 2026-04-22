package defpackage;

import java.io.Serializable;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zt0 implements cz2 {
    public static final byte[] f = {48, 42, 48, 5, 6, 3, 43, 101, 112, 3, 33, 0};
    public final /* synthetic */ int a = 1;
    public final byte[] b;
    public final byte[] c;
    public final PublicKey d;
    public final Serializable e;

    public zt0(byte[] bArr, byte[] bArr2, byte[] bArr3, Provider provider) throws GeneralSecurityException {
        if (!s82.f(1)) {
            ki4.s("Can not use Ed25519 in FIPS-mode.");
            throw null;
        }
        if (bArr.length != 32) {
            xw.l("Given public key's length is not 32.");
            throw null;
        }
        this.d = KeyFactory.getInstance("Ed25519", provider).generatePublic(new X509EncodedKeySpec(cf1.j(f, bArr)));
        this.b = bArr2;
        this.c = bArr3;
        this.e = provider;
    }

    public static zt0 b(wt0 wt0Var) throws GeneralSecurityException {
        Provider providerI = nl1.I();
        if (providerI == null) {
            throw new NoSuchProviderException("Ed25519VerifyJce requires the Conscrypt provider.");
        }
        if (s82.f(1)) {
            return new zt0(wt0Var.p.b(), wt0Var.q.b(), wt0Var.o.a != ot0.d ? new byte[0] : new byte[]{0}, providerI);
        }
        ki4.s("Can not use Ed25519 in FIPS-mode.");
        return null;
    }

    @Override // defpackage.cz2
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        boolean zVerify;
        int i = this.a;
        byte[] bArr3 = this.b;
        switch (i) {
            case 0:
                if (bArr.length != bArr3.length + 64) {
                    ki4.s("Invalid signature length: 64");
                } else if (!j74.b(bArr3, bArr)) {
                    ki4.s("Invalid signature (output prefix mismatch)");
                } else {
                    Signature signature = Signature.getInstance("Ed25519", (Provider) this.e);
                    signature.initVerify(this.d);
                    signature.update(bArr2);
                    signature.update(this.c);
                    try {
                        zVerify = signature.verify(bArr, bArr3.length, 64);
                    } catch (RuntimeException unused) {
                        zVerify = false;
                    }
                    if (!zVerify) {
                        ki4.s("Signature check failed.");
                        break;
                    }
                }
                break;
            default:
                if (bArr3.length == 0) {
                    c(bArr, bArr2);
                } else if (!j74.b(bArr3, bArr)) {
                    ki4.s("Invalid signature (output prefix mismatch)");
                } else {
                    c(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), bArr2);
                }
                break;
        }
    }

    public void c(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrJ;
        ex0 ex0Var = (ex0) this.e;
        RSAPublicKey rSAPublicKey = (RSAPublicKey) this.d;
        BigInteger publicExponent = rSAPublicKey.getPublicExponent();
        BigInteger modulus = rSAPublicKey.getModulus();
        int iBitLength = (modulus.bitLength() + 7) / 8;
        if (iBitLength != bArr.length) {
            ki4.s("invalid signature's length");
            return;
        }
        BigInteger bigIntegerB = wx4.B(bArr);
        if (bigIntegerB.compareTo(modulus) >= 0) {
            ki4.s("signature out of range");
            return;
        }
        byte[] bArrN = wx4.N(bigIntegerB.modPow(publicExponent, modulus), iBitLength);
        t74.d(ex0Var);
        MessageDigest messageDigest = (MessageDigest) vw0.e.a.i(n52.C(ex0Var));
        messageDigest.update(bArr2);
        byte[] bArr3 = this.c;
        if (bArr3.length != 0) {
            messageDigest.update(bArr3);
        }
        byte[] bArrDigest = messageDigest.digest();
        int iOrdinal = ex0Var.ordinal();
        int i = 2;
        if (iOrdinal == 2) {
            bArrJ = w22.j("3031300d060960864801650304020105000420");
        } else if (iOrdinal == 3) {
            bArrJ = w22.j("3041300d060960864801650304020205000430");
        } else {
            if (iOrdinal != 4) {
                ms1.l(ex0Var, "Unsupported hash ");
                return;
            }
            bArrJ = w22.j("3051300d060960864801650304020305000440");
        }
        int length = bArrJ.length + bArrDigest.length;
        if (iBitLength < length + 11) {
            ki4.s("intended encoded message length too short");
            return;
        }
        byte[] bArr4 = new byte[iBitLength];
        bArr4[0] = 0;
        bArr4[1] = 1;
        int i2 = 0;
        while (i2 < (iBitLength - length) - 3) {
            bArr4[i] = -1;
            i2++;
            i++;
        }
        int i3 = i + 1;
        bArr4[i] = 0;
        System.arraycopy(bArrJ, 0, bArr4, i3, bArrJ.length);
        System.arraycopy(bArrDigest, 0, bArr4, i3 + bArrJ.length, bArrDigest.length);
        if (MessageDigest.isEqual(bArrN, bArr4)) {
            return;
        }
        ki4.s("invalid signature");
    }

    public zt0(RSAPublicKey rSAPublicKey, ex0 ex0Var, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!l04.a()) {
            t74.d(ex0Var);
            t74.b(rSAPublicKey.getModulus().bitLength());
            t74.c(rSAPublicKey.getPublicExponent());
            this.d = rSAPublicKey;
            this.e = ex0Var;
            this.b = bArr;
            this.c = bArr2;
            return;
        }
        ki4.s("Conscrypt is not available, and we cannot use Java Implementation of RSA-PKCS1.5 in FIPS-mode.");
        throw null;
    }
}
