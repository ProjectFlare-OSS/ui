package defpackage;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.ECPublicKey;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ht0 implements cz2 {
    public static final byte[] g = new byte[0];
    public static final byte[] h = {0};
    public static final dx0 i;
    public static final dx0 j;
    public static final dx0 k;
    public final ECPublicKey a;
    public final String b;
    public final uu0 c;
    public final byte[] d;
    public final byte[] e;
    public final Provider f;

    static {
        cx0 cx0VarA = dx0.a();
        cx0VarA.a(ex0.a, g8.j);
        cx0VarA.a(ex0.b, g8.k);
        cx0VarA.a(ex0.c, g8.l);
        i = cx0VarA.b();
        cx0 cx0VarA2 = dx0.a();
        cx0VarA2.a(uu0.a, u8.k);
        cx0VarA2.a(uu0.b, u8.l);
        j = cx0VarA2.b();
        cx0 cx0VarA3 = dx0.a();
        cx0VarA3.a(tu0.a, ts0.c);
        cx0VarA3.a(tu0.b, ts0.d);
        cx0VarA3.a(tu0.c, ts0.e);
        k = cx0VarA3.b();
    }

    public ht0(ECPublicKey eCPublicKey, ex0 ex0Var, uu0 uu0Var, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!s82.g(2)) {
            ki4.s("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
            throw null;
        }
        t74.d(ex0Var);
        this.b = ex0Var + "withECDSA";
        this.a = eCPublicKey;
        this.c = uu0Var;
        this.d = bArr;
        this.e = bArr2;
        this.f = provider;
    }

    @Override // defpackage.cz2
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.d;
        if (bArr3.length == 0) {
            b(bArr, bArr2);
        } else if (j74.b(bArr3, bArr)) {
            b(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), bArr2);
        } else {
            ki4.s("Invalid signature (output prefix mismatch)");
        }
    }

    public final void b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3;
        int i2;
        uu0 uu0Var = this.c;
        uu0 uu0Var2 = uu0.a;
        boolean zVerify = false;
        ECPublicKey eCPublicKey = this.a;
        if (uu0Var == uu0Var2) {
            if (bArr.length != ((wu0.d(eCPublicKey.getParams().getCurve()).subtract(BigInteger.ONE).bitLength() + 7) / 8) * 2) {
                ki4.s("Invalid signature");
                return;
            }
            if (bArr.length % 2 != 0 || bArr.length == 0 || bArr.length > 132) {
                ki4.s("Invalid IEEE_P1363 encoding");
                return;
            }
            byte[] bArrE = n95.E(Arrays.copyOf(bArr, bArr.length / 2));
            byte[] bArrE2 = n95.E(Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length));
            int length = bArrE.length + 4 + bArrE2.length;
            if (length >= 128) {
                bArr3 = new byte[length + 3];
                bArr3[0] = 48;
                bArr3[1] = -127;
                bArr3[2] = (byte) length;
                i2 = 3;
            } else {
                bArr3 = new byte[length + 2];
                bArr3[0] = 48;
                bArr3[1] = (byte) length;
                i2 = 2;
            }
            int i3 = i2 + 1;
            bArr3[i2] = 2;
            int i4 = i2 + 2;
            bArr3[i3] = (byte) bArrE.length;
            System.arraycopy(bArrE, 0, bArr3, i4, bArrE.length);
            int length2 = i4 + bArrE.length;
            bArr3[length2] = 2;
            bArr3[length2 + 1] = (byte) bArrE2.length;
            System.arraycopy(bArrE2, 0, bArr3, length2 + 2, bArrE2.length);
            bArr = bArr3;
        }
        if (!n95.y(bArr)) {
            ki4.s("Invalid signature");
            return;
        }
        String str = this.b;
        Provider provider = this.f;
        Signature signature = provider != null ? Signature.getInstance(str, provider) : (Signature) vw0.d.a.i(str);
        signature.initVerify(eCPublicKey);
        signature.update(bArr2);
        byte[] bArr4 = this.e;
        if (bArr4.length > 0) {
            signature.update(bArr4);
        }
        try {
            zVerify = signature.verify(bArr);
        } catch (RuntimeException unused) {
        }
        if (zVerify) {
            return;
        }
        ki4.s("Invalid signature");
    }
}
