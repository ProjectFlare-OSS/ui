package ads_mobile_sdk;

import defpackage.oi4;
import defpackage.y44;
import defpackage.yc2;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b71 implements oi4 {
    public final bs0 a;
    public final defpackage.kf0 b;
    public final kk2 c;
    public final boolean d;
    public final yc2 e;
    public boolean f;
    public int g;

    public b71(bs0 bs0Var, defpackage.kf0 kf0Var, kk2 kk2Var, boolean z) {
        bs0Var.getClass();
        kf0Var.getClass();
        kk2Var.getClass();
        this.a = bs0Var;
        this.b = kf0Var;
        this.c = kk2Var;
        this.d = z;
        this.e = defpackage.ll0.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0185 A[Catch: all -> 0x016d, TRY_LEAVE, TryCatch #7 {all -> 0x016d, blocks: (B:88:0x0156, B:90:0x015d, B:92:0x0164, B:94:0x0168, B:96:0x016c, B:99:0x016f, B:100:0x0174, B:101:0x0175, B:102:0x017c, B:103:0x017d, B:104:0x0184, B:105:0x0185), top: B:124:0x0156 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b6 A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #1 {all -> 0x0040, blocks: (B:20:0x003c, B:35:0x00b0, B:37:0x00b6), top: B:112:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cf A[Catch: all -> 0x00df, TryCatch #8 {all -> 0x00df, blocks: (B:46:0x00c8, B:48:0x00cf, B:50:0x00d6, B:52:0x00da, B:54:0x00de, B:57:0x00e1, B:58:0x00e6, B:59:0x00e7, B:60:0x00ee, B:61:0x00ef, B:62:0x00f6, B:63:0x00f7), top: B:125:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f7 A[Catch: all -> 0x00df, TRY_LEAVE, TryCatch #8 {all -> 0x00df, blocks: (B:46:0x00c8, B:48:0x00cf, B:50:0x00d6, B:52:0x00da, B:54:0x00de, B:57:0x00e1, B:58:0x00e6, B:59:0x00e7, B:60:0x00ee, B:61:0x00ef, B:62:0x00f6, B:63:0x00f7), top: B:125:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0144 A[Catch: all -> 0x002f, TRY_LEAVE, TryCatch #9 {all -> 0x002f, blocks: (B:13:0x002a, B:77:0x013e, B:79:0x0144), top: B:126:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x015d A[Catch: all -> 0x016d, TryCatch #7 {all -> 0x016d, blocks: (B:88:0x0156, B:90:0x015d, B:92:0x0164, B:94:0x0168, B:96:0x016c, B:99:0x016f, B:100:0x0174, B:101:0x0175, B:102:0x017c, B:103:0x017d, B:104:0x0184, B:105:0x0185), top: B:124:0x0156 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.b71 r11, java.lang.String r12, java.lang.String r13, java.util.UUID r14, defpackage.ee0 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.b71.a(ads_mobile_sdk.b71, java.lang.String, java.lang.String, java.util.UUID, ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
    
        if (r6.e(r0) == r5) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof ads_mobile_sdk.w61
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.w61 r0 = (ads_mobile_sdk.w61) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.w61 r0 = new ads_mobile_sdk.w61
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.c
            int r1 = r0.e
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L3b
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.wx4.L(r7)
            goto L62
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r4
        L31:
            yc2 r6 = r0.b
            ads_mobile_sdk.b71 r1 = r0.a
            defpackage.wx4.L(r7)
            r7 = r6
            r6 = r1
            goto L4d
        L3b:
            defpackage.wx4.L(r7)
            yc2 r7 = r6.e
            r0.a = r6
            r0.b = r7
            r0.e = r3
            java.lang.Object r1 = r7.b(r0)
            if (r1 != r5) goto L4d
            goto L61
        L4d:
            int r1 = r6.g     // Catch: java.lang.Throwable -> L65
            int r1 = r1 - r3
            r6.g = r1     // Catch: java.lang.Throwable -> L65
            r7.c(r4)
            r0.a = r4
            r0.b = r4
            r0.e = r2
            java.lang.Object r6 = r6.e(r0)
            if (r6 != r5) goto L62
        L61:
            return r5
        L62:
            y44 r6 = defpackage.y44.a
            return r6
        L65:
            r6 = move-exception
            r7.c(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.b71.b(ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (r6.e(r0) == r5) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof ads_mobile_sdk.x61
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.x61 r0 = (ads_mobile_sdk.x61) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.x61 r0 = new ads_mobile_sdk.x61
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.c
            int r1 = r0.e
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L3b
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.wx4.L(r7)
            goto L5f
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r4
        L31:
            yc2 r6 = r0.b
            ads_mobile_sdk.b71 r1 = r0.a
            defpackage.wx4.L(r7)
            r7 = r6
            r6 = r1
            goto L4d
        L3b:
            defpackage.wx4.L(r7)
            yc2 r7 = r6.e
            r0.a = r6
            r0.b = r7
            r0.e = r3
            java.lang.Object r1 = r7.b(r0)
            if (r1 != r5) goto L4d
            goto L5e
        L4d:
            r6.f = r3     // Catch: java.lang.Throwable -> L62
            r7.c(r4)
            r0.a = r4
            r0.b = r4
            r0.e = r2
            java.lang.Object r6 = r6.e(r0)
            if (r6 != r5) goto L5f
        L5e:
            return r5
        L5f:
            y44 r6 = defpackage.y44.a
            return r6
        L62:
            r6 = move-exception
            r7.c(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.b71.c(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ads_mobile_sdk.y61
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.y61 r0 = (ads_mobile_sdk.y61) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.y61 r0 = new ads_mobile_sdk.y61
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r4 = r0.b
            ads_mobile_sdk.b71 r0 = r0.a
            defpackage.wx4.L(r5)
            r5 = r4
            r4 = r0
            goto L46
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L32:
            defpackage.wx4.L(r5)
            yc2 r5 = r4.e
            r0.a = r4
            r0.b = r5
            r0.e = r2
            java.lang.Object r0 = r5.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            int r0 = r4.g     // Catch: java.lang.Throwable -> L51
            int r0 = r0 + r2
            r4.g = r0     // Catch: java.lang.Throwable -> L51
            y44 r4 = defpackage.y44.a     // Catch: java.lang.Throwable -> L51
            r5.c(r3)
            return r4
        L51:
            r4 = move-exception
            r5.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.b71.d(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ads_mobile_sdk.z61
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.z61 r0 = (ads_mobile_sdk.z61) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.z61 r0 = new ads_mobile_sdk.z61
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r4 = r0.b
            ads_mobile_sdk.b71 r0 = r0.a
            defpackage.wx4.L(r5)
            r5 = r4
            r4 = r0
            goto L46
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L32:
            defpackage.wx4.L(r5)
            yc2 r5 = r4.e
            r0.a = r4
            r0.b = r5
            r0.e = r2
            java.lang.Object r0 = r5.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            boolean r0 = r4.f     // Catch: java.lang.Throwable -> L5a
            if (r0 == 0) goto L5c
            int r0 = r4.g     // Catch: java.lang.Throwable -> L5a
            if (r0 > 0) goto L5c
            kf0 r0 = r4.b     // Catch: java.lang.Throwable -> L5a
            ads_mobile_sdk.a71 r1 = new ads_mobile_sdk.a71     // Catch: java.lang.Throwable -> L5a
            r1.<init>(r4, r3)     // Catch: java.lang.Throwable -> L5a
            r4 = 3
            defpackage.mk5.T(r0, r3, r1, r4)     // Catch: java.lang.Throwable -> L5a
            goto L5c
        L5a:
            r4 = move-exception
            goto L62
        L5c:
            y44 r4 = defpackage.y44.a     // Catch: java.lang.Throwable -> L5a
            r5.c(r3)
            return r4
        L62:
            r5.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.b71.e(ee0):java.lang.Object");
    }

    @Override // defpackage.oi4
    public final Object a(String str, String str2, defpackage.ee0 ee0Var) {
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        return a(this, str, str2, uuidRandomUUID, ee0Var);
    }

    @Override // defpackage.oi4
    public final Object a(defpackage.fq1 fq1Var, String str, defpackage.ee0 ee0Var) throws Throwable {
        Object objA = this.a.a(fq1Var, str, ee0Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }
}
