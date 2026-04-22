package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ha3 implements cz2 {
    public static final byte[] a = new byte[0];
    public static final byte[] b = {0};
    public static final dx0 c;

    static {
        cx0 cx0VarA = dx0.a();
        cx0VarA.a(ex0.a, s93.b);
        cx0VarA.a(ex0.b, s93.c);
        cx0VarA.a(ex0.c, s93.d);
        c = cx0VarA.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c A[Catch: NoSuchProviderException -> 0x003f, TryCatch #0 {NoSuchProviderException -> 0x003f, blocks: (B:2:0x0000, B:4:0x0010, B:8:0x0023, B:13:0x0032, B:15:0x0037, B:16:0x003e, B:7:0x001d, B:11:0x002c), top: B:23:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.cz2 b(defpackage.ca3 r5) {
        /*
            int r0 = defpackage.j74.a     // Catch: java.security.NoSuchProviderException -> L3f
            java.lang.String r0 = "java.vendor"
            java.lang.String r1 = java.lang.System.getProperty(r0)     // Catch: java.security.NoSuchProviderException -> L3f
            java.lang.String r2 = "The Android Project"
            boolean r1 = java.util.Objects.equals(r1, r2)     // Catch: java.security.NoSuchProviderException -> L3f
            if (r1 == 0) goto L2c
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: java.security.NoSuchProviderException -> L3f
            boolean r0 = java.util.Objects.equals(r0, r2)     // Catch: java.security.NoSuchProviderException -> L3f
            r1 = 0
            if (r0 != 0) goto L1d
            r0 = r1
            goto L23
        L1d:
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.security.NoSuchProviderException -> L3f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.security.NoSuchProviderException -> L3f
        L23:
            int r0 = r0.intValue()     // Catch: java.security.NoSuchProviderException -> L3f
            r2 = 21
            if (r0 > r2) goto L2c
            goto L30
        L2c:
            java.security.Provider r1 = defpackage.nl1.I()     // Catch: java.security.NoSuchProviderException -> L3f
        L30:
            if (r1 == 0) goto L37
            ga3 r5 = defpackage.ga3.b(r5, r1)     // Catch: java.security.NoSuchProviderException -> L3f
            return r5
        L37:
            java.security.NoSuchProviderException r0 = new java.security.NoSuchProviderException     // Catch: java.security.NoSuchProviderException -> L3f
            java.lang.String r1 = "RSA-PKCS1.5 using Conscrypt is not supported."
            r0.<init>(r1)     // Catch: java.security.NoSuchProviderException -> L3f
            throw r0     // Catch: java.security.NoSuchProviderException -> L3f
        L3f:
            vw0 r0 = defpackage.vw0.g
            java.lang.String r1 = "RSA"
            uw0 r0 = r0.a
            java.lang.Object r0 = r0.i(r1)
            java.security.KeyFactory r0 = (java.security.KeyFactory) r0
            java.security.spec.RSAPublicKeySpec r1 = new java.security.spec.RSAPublicKeySpec
            java.math.BigInteger r2 = r5.p
            u93 r3 = r5.o
            java.math.BigInteger r4 = r3.b
            r1.<init>(r2, r4)
            java.security.PublicKey r0 = r0.generatePublic(r1)
            java.security.interfaces.RSAPublicKey r0 = (java.security.interfaces.RSAPublicKey) r0
            zt0 r1 = new zt0
            dx0 r2 = defpackage.ha3.c
            s93 r4 = r3.d
            java.lang.Enum r2 = r2.c(r4)
            ex0 r2 = (defpackage.ex0) r2
            my r5 = r5.q
            byte[] r5 = r5.b()
            t93 r3 = r3.c
            t93 r4 = defpackage.t93.d
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L7b
            byte[] r3 = defpackage.ha3.b
            goto L7d
        L7b:
            byte[] r3 = defpackage.ha3.a
        L7d:
            r1.<init>(r0, r2, r5, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha3.b(ca3):cz2");
    }
}
