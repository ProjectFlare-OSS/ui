package defpackage;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.spec.PKCS8EncodedKeySpec;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class et0 implements bz2 {
    public static final byte[] a = new byte[0];
    public static final byte[] b = {0};
    public static final byte[] c = {48, 46, 2, 1, 0, 48, 5, 6, 3, 43, 101, 112, 4, 34, 4, 32};
    public static final byte[] d = new byte[0];
    public static final byte[] e = {0};

    public static et0 a(rt0 rt0Var) throws GeneralSecurityException {
        Provider providerI = nl1.I();
        if (providerI == null) {
            throw new NoSuchProviderException("Ed25519SignJce requires the Conscrypt provider.");
        }
        byte[] bArrB = ((my) rt0Var.p.a).b();
        rt0Var.G().b();
        ot0 ot0Var = rt0Var.o.o.a;
        et0 et0Var = new et0();
        if (!s82.f(1)) {
            ki4.s("Can not use Ed25519 in FIPS-mode.");
            throw null;
        }
        if (bArrB.length != 32) {
            xw.l("Given private key's length is not 32");
            throw null;
        }
        KeyFactory.getInstance("Ed25519", providerI).generatePrivate(new PKCS8EncodedKeySpec(cf1.j(c, bArrB)));
        return et0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.et0 b(defpackage.ra3 r13) throws java.security.GeneralSecurityException {
        /*
            int r0 = defpackage.j74.a
            java.lang.String r0 = "java.vendor"
            java.lang.String r1 = java.lang.System.getProperty(r0)
            java.lang.String r2 = "The Android Project"
            boolean r1 = java.util.Objects.equals(r1, r2)
            r3 = 0
            if (r1 == 0) goto L2d
            java.lang.String r0 = java.lang.System.getProperty(r0)
            boolean r0 = java.util.Objects.equals(r0, r2)
            if (r0 != 0) goto L1d
            r0 = r3
            goto L23
        L1d:
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L23:
            int r0 = r0.intValue()
            r1 = 23
            if (r0 > r1) goto L2d
            r0 = r3
            goto L31
        L2d:
            java.security.Provider r0 = defpackage.nl1.I()
        L31:
            if (r0 == 0) goto Lb7
            java.lang.String r1 = "RSA"
            java.security.KeyFactory r0 = java.security.KeyFactory.getInstance(r1, r0)
            va3 r1 = r13.o
            na3 r1 = r1.o
            java.security.spec.RSAPrivateCrtKeySpec r4 = new java.security.spec.RSAPrivateCrtKeySpec
            va3 r2 = r13.o
            java.math.BigInteger r5 = r2.p
            java.math.BigInteger r6 = r1.b
            vm2 r2 = r13.p
            java.lang.Object r2 = r2.b
            r7 = r2
            java.math.BigInteger r7 = (java.math.BigInteger) r7
            vm2 r2 = r13.q
            java.lang.Object r2 = r2.b
            r8 = r2
            java.math.BigInteger r8 = (java.math.BigInteger) r8
            vm2 r2 = r13.r
            java.lang.Object r2 = r2.b
            r9 = r2
            java.math.BigInteger r9 = (java.math.BigInteger) r9
            vm2 r2 = r13.s
            java.lang.Object r2 = r2.b
            r10 = r2
            java.math.BigInteger r10 = (java.math.BigInteger) r10
            vm2 r2 = r13.t
            java.lang.Object r2 = r2.b
            r11 = r2
            java.math.BigInteger r11 = (java.math.BigInteger) r11
            vm2 r2 = r13.u
            java.lang.Object r2 = r2.b
            r12 = r2
            java.math.BigInteger r12 = (java.math.BigInteger) r12
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            java.security.PrivateKey r0 = r0.generatePrivate(r4)
            java.security.interfaces.RSAPrivateCrtKey r0 = (java.security.interfaces.RSAPrivateCrtKey) r0
            et0 r2 = new et0
            la3 r4 = r1.d
            la3 r5 = r1.e
            int r6 = r1.f
            my r13 = r13.G()
            r13.b()
            ma3 r13 = r1.c
            ma3 r1 = defpackage.ma3.d
            r13.equals(r1)
            r2.<init>()
            r13 = 2
            boolean r13 = defpackage.s82.g(r13)
            if (r13 == 0) goto Lb1
            java.math.BigInteger r13 = r0.getModulus()
            int r13 = r13.bitLength()
            defpackage.t74.b(r13)
            java.math.BigInteger r13 = r0.getPublicExponent()
            defpackage.t74.c(r13)
            defpackage.za3.c(r4)
            defpackage.za3.d(r4, r5, r6)
            return r2
        Lb1:
            java.lang.String r13 = "Cannot use RSA PSS in FIPS-mode, as BoringCrypto module is not available."
            defpackage.ki4.s(r13)
            throw r3
        Lb7:
            java.security.NoSuchProviderException r13 = new java.security.NoSuchProviderException
            java.lang.String r0 = "RSA SSA PSS using Conscrypt is not supported."
            r13.<init>(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.et0.b(ra3):et0");
    }
}
