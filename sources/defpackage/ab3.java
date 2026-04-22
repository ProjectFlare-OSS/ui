package defpackage;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.interfaces.RSAPublicKey;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ab3 implements cz2 {
    public final RSAPublicKey a;
    public final ex0 b;
    public final ex0 c;
    public final int d;
    public final byte[] e;
    public final byte[] f;

    public ab3(RSAPublicKey rSAPublicKey, ex0 ex0Var, ex0 ex0Var2, int i, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (l04.a()) {
            ki4.s("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        t74.d(ex0Var);
        if (!ex0Var.equals(ex0Var2)) {
            ki4.s("sigHash and mgf1Hash must be the same");
            throw null;
        }
        t74.b(rSAPublicKey.getModulus().bitLength());
        t74.c(rSAPublicKey.getPublicExponent());
        this.a = rSAPublicKey;
        this.b = ex0Var;
        this.c = ex0Var2;
        this.d = i;
        this.e = bArr;
        this.f = bArr2;
    }

    @Override // defpackage.cz2
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.e;
        if (bArr3.length == 0) {
            b(bArr, bArr2);
        } else if (j74.b(bArr3, bArr)) {
            b(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), bArr2);
        } else {
            ki4.s("Invalid signature (output prefix mismatch)");
        }
    }

    public final void b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        RSAPublicKey rSAPublicKey = this.a;
        BigInteger publicExponent = rSAPublicKey.getPublicExponent();
        BigInteger modulus = rSAPublicKey.getModulus();
        int iBitLength = (modulus.bitLength() + 7) / 8;
        int iBitLength2 = (modulus.bitLength() + 6) / 8;
        if (iBitLength != bArr.length) {
            ki4.s("invalid signature's length");
            return;
        }
        BigInteger bigIntegerB = wx4.B(bArr);
        if (bigIntegerB.compareTo(modulus) >= 0) {
            ki4.s("signature out of range");
            return;
        }
        byte[] bArrN = wx4.N(bigIntegerB.modPow(publicExponent, modulus), iBitLength2);
        byte b = 1;
        int iBitLength3 = modulus.bitLength() - 1;
        ex0 ex0Var = this.b;
        t74.d(ex0Var);
        MessageDigest messageDigest = (MessageDigest) vw0.e.a.i(n52.C(ex0Var));
        messageDigest.update(bArr2);
        byte[] bArr3 = this.f;
        if (bArr3.length != 0) {
            messageDigest.update(bArr3);
        }
        byte[] bArrDigest = messageDigest.digest();
        int digestLength = messageDigest.getDigestLength();
        int length = bArrN.length;
        int i = this.d;
        if (length < digestLength + i + 2) {
            ki4.s("inconsistent");
            return;
        }
        if (bArrN[bArrN.length - 1] != -68) {
            ki4.s("inconsistent");
            return;
        }
        int i2 = length - digestLength;
        int i3 = i2 - 1;
        byte[] bArrCopyOf = Arrays.copyOf(bArrN, i3);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrN, bArrCopyOf.length, bArrCopyOf.length + digestLength);
        int i4 = 0;
        while (true) {
            byte b2 = b;
            int i5 = i4;
            long j = (((long) length) * 8) - ((long) iBitLength3);
            if (i4 < j) {
                if (((bArrCopyOf[i5 / 8] >> (7 - (i5 % 8))) & 1) != 0) {
                    ki4.s("inconsistent");
                    return;
                } else {
                    i4 = i5 + 1;
                    b = b2;
                }
            } else {
                MessageDigest messageDigest2 = (MessageDigest) vw0.e.a.i(n52.C(this.c));
                int digestLength2 = messageDigest2.getDigestLength();
                byte[] bArr4 = new byte[i3];
                int i6 = 0;
                int length2 = 0;
                while (i6 <= (i3 - 1) / digestLength2) {
                    messageDigest2.reset();
                    messageDigest2.update(bArrCopyOfRange);
                    long j2 = j;
                    messageDigest2.update(wx4.N(BigInteger.valueOf(i6), 4));
                    byte[] bArrDigest2 = messageDigest2.digest();
                    System.arraycopy(bArrDigest2, 0, bArr4, length2, Math.min(bArrDigest2.length, i3 - length2));
                    length2 += bArrDigest2.length;
                    i6++;
                    j = j2;
                }
                long j3 = j;
                int length3 = bArr4.length;
                byte[] bArr5 = new byte[length3];
                for (int i7 = 0; i7 < length3; i7++) {
                    bArr5[i7] = (byte) (bArr4[i7] ^ bArrCopyOf[i7]);
                }
                for (int i8 = 0; i8 <= j3; i8++) {
                    int i9 = i8 / 8;
                    bArr5[i9] = (byte) ((~(b2 << (7 - (i8 % 8)))) & bArr5[i9]);
                }
                int i10 = 0;
                while (true) {
                    int i11 = (i2 - i) - 2;
                    if (i10 >= i11) {
                        if (bArr5[i11] != b2) {
                            ki4.s("inconsistent");
                            return;
                        }
                        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr5, length3 - i, length3);
                        int i12 = digestLength + 8;
                        byte[] bArr6 = new byte[i + i12];
                        System.arraycopy(bArrDigest, 0, bArr6, 8, bArrDigest.length);
                        System.arraycopy(bArrCopyOfRange2, 0, bArr6, i12, bArrCopyOfRange2.length);
                        if (MessageDigest.isEqual(messageDigest.digest(bArr6), bArrCopyOfRange)) {
                            return;
                        }
                        ki4.s("inconsistent");
                        return;
                    }
                    if (bArr5[i10] != 0) {
                        ki4.s("inconsistent");
                        return;
                    }
                    i10++;
                }
            }
        }
    }
}
