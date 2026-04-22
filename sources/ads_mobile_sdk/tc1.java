package ads_mobile_sdk;

import android.net.Uri;
import defpackage.oo4;
import defpackage.yc2;
import defpackage.yi4;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tc1 implements oo4 {
    public final kk2 a;
    public final e33 b;
    public final dr0 c;
    public final defpackage.kf0 d;
    public final cm0 e;
    public final yc2 f;
    public final LinkedHashMap g;
    public final LinkedHashMap h;
    public final zk1 i;

    public tc1(kk2 kk2Var, e33 e33Var, dr0 dr0Var, defpackage.kf0 kf0Var, cm0 cm0Var) {
        kk2Var.getClass();
        e33Var.getClass();
        dr0Var.getClass();
        kf0Var.getClass();
        cm0Var.getClass();
        this.a = kk2Var;
        this.b = e33Var;
        this.c = dr0Var;
        this.d = kf0Var;
        this.e = cm0Var;
        this.f = defpackage.ll0.a();
        this.g = new LinkedHashMap();
        this.h = new LinkedHashMap();
        this.i = new zk1(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c9, code lost:
    
        if (r4 == r13) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010e A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:38:0x0104, B:40:0x010e, B:45:0x011a, B:47:0x0120, B:49:0x0135, B:51:0x013d), top: B:134:0x0104 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.tc1 r26, ads_mobile_sdk.bs0 r27, android.net.Uri r28, defpackage.ee0 r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.tc1.a(ads_mobile_sdk.tc1, ads_mobile_sdk.bs0, android.net.Uri, ee0):java.lang.Object");
    }

    @Override // defpackage.oo4
    public final Object a(bs0 bs0Var, Uri uri, defpackage.ee0 ee0Var) {
        return a(this, bs0Var, uri, ee0Var);
    }

    @Override // defpackage.oo4
    public final Object a(bs0 bs0Var, String str, defpackage.ee0 ee0Var) {
        return a(this, str, ee0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.tc1 r5, java.lang.String r6, defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof ads_mobile_sdk.oc1
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.oc1 r0 = (ads_mobile_sdk.oc1) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.oc1 r0 = new ads_mobile_sdk.oc1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.c
            int r1 = r0.e
            r2 = 1
            y44 r3 = defpackage.y44.a
            r4 = 0
            if (r1 == 0) goto L39
            if (r1 == r2) goto L31
            r5 = 2
            if (r1 != r5) goto L2b
            defpackage.wx4.L(r7)
            return r3
        L2b:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r4
        L31:
            java.lang.String r6 = r0.b
            ads_mobile_sdk.tc1 r5 = r0.a
            defpackage.wx4.L(r7)
            goto L4d
        L39:
            defpackage.wx4.L(r7)
            ads_mobile_sdk.zk1 r7 = r5.i
            r0.a = r5
            r0.b = r6
            r0.e = r2
            java.lang.Object r7 = r7.a(r0)
            lf0 r0 = defpackage.lf0.a
            if (r7 != r0) goto L4d
            return r0
        L4d:
            ads_mobile_sdk.ai2 r7 = (ads_mobile_sdk.ai2) r7
            if (r7 != 0) goto L5b
            java.lang.String r5 = "Unknown/Unexpected GMSG without a handler: result"
            ads_mobile_sdk.fp0.c(r5, r4)
            r6 = 6
            ads_mobile_sdk.r33.a(r5, r4, r6)
            return r3
        L5b:
            com.google.gson.a r0 = new com.google.gson.a     // Catch: java.lang.Exception -> L6e
            r0.<init>()     // Catch: java.lang.Exception -> L6e
            java.lang.Class<fq1> r1 = defpackage.fq1.class
            a44 r2 = new a44     // Catch: java.lang.Exception -> L6e
            r2.<init>(r1)     // Catch: java.lang.Exception -> L6e
            java.lang.Object r6 = r0.d(r6, r2)     // Catch: java.lang.Exception -> L6e
            fq1 r6 = (defpackage.fq1) r6     // Catch: java.lang.Exception -> L6e
            goto L87
        L6e:
            r6 = move-exception
            ads_mobile_sdk.h32 r0 = defpackage.n95.a(r6, r6)
            java.util.List r0 = r0.s
            java.lang.String r1 = r6.getMessage()
            if (r1 != 0) goto L83
            java.lang.Class r6 = r6.getClass()
            java.lang.String r1 = r6.getName()
        L83:
            r0.add(r1)
            r6 = r4
        L87:
            if (r6 != 0) goto L8a
            return r3
        L8a:
            ads_mobile_sdk.qc1 r0 = new ads_mobile_sdk.qc1
            r0.<init>(r5, r7, r6, r4)
            kf0 r5 = r5.d
            ads_mobile_sdk.pc1 r6 = new ads_mobile_sdk.pc1
            r6.<init>(r0, r4)
            r7 = 3
            defpackage.mk5.T(r5, r4, r6, r7)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.tc1.a(ads_mobile_sdk.tc1, java.lang.String, ee0):java.lang.Object");
    }

    @Override // defpackage.oo4
    public final Object a(String str, yi4 yi4Var, defpackage.ee0 ee0Var) {
        return a(this, str, yi4Var, ee0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1 A[Catch: all -> 0x00a7, TryCatch #0 {all -> 0x00a7, blocks: (B:34:0x0097, B:36:0x00a1, B:39:0x00a9), top: B:54:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.tc1 r9, java.lang.String r10, defpackage.yi4 r11, defpackage.ee0 r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.tc1.a(ads_mobile_sdk.tc1, java.lang.String, yi4, ee0):java.lang.Object");
    }

    @Override // defpackage.oo4
    public final Object a(String str, defpackage.p70 p70Var, hr0 hr0Var) {
        return a(this, str, p70Var, hr0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        if (r9.a(r7, r8, r0) == r5) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.tc1 r6, java.lang.String r7, defpackage.p70 r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            boolean r0 = r9 instanceof ads_mobile_sdk.sc1
            if (r0 == 0) goto L13
            r0 = r9
            ads_mobile_sdk.sc1 r0 = (ads_mobile_sdk.sc1) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.sc1 r0 = new ads_mobile_sdk.sc1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.c
            int r1 = r0.e
            r2 = 0
            r3 = 2
            r4 = 1
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L39
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.wx4.L(r9)
            goto L5f
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r2
        L31:
            p70 r8 = r0.b
            java.lang.String r7 = r0.a
            defpackage.wx4.L(r9)
            goto L4b
        L39:
            defpackage.wx4.L(r9)
            ads_mobile_sdk.zk1 r6 = r6.i
            r0.a = r7
            r0.b = r8
            r0.e = r4
            java.lang.Object r9 = r6.a(r0)
            if (r9 != r5) goto L4b
            goto L5e
        L4b:
            ads_mobile_sdk.ai2 r9 = (ads_mobile_sdk.ai2) r9
            if (r9 != 0) goto L52
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L52:
            r0.a = r2
            r0.b = r2
            r0.e = r3
            java.lang.Object r6 = r9.a(r7, r8, r0)
            if (r6 != r5) goto L5f
        L5e:
            return r5
        L5f:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.tc1.a(ads_mobile_sdk.tc1, java.lang.String, p70, ee0):java.lang.Object");
    }
}
