package ads_mobile_sdk;

import android.graphics.Color;
import defpackage.tu4;
import defpackage.ye0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cp1 {
    public static final int h;
    public static final int i;
    public final defpackage.xd2 a;
    public final sm b;
    public final tu4 c;
    public final nq1 d;
    public final z93 e;
    public final defpackage.kf0 f;
    public final kk2 g;

    static {
        int iRgb = Color.rgb(12, 174, 206);
        h = Color.rgb(204, 204, 204);
        i = iRgb;
    }

    public cp1(defpackage.xd2 xd2Var, sm smVar, tu4 tu4Var, nq1 nq1Var, z93 z93Var, ye0 ye0Var, defpackage.kf0 kf0Var, kk2 kk2Var) {
        xd2Var.getClass();
        smVar.getClass();
        tu4Var.getClass();
        nq1Var.getClass();
        z93Var.getClass();
        ye0Var.getClass();
        kf0Var.getClass();
        kk2Var.getClass();
        this.a = xd2Var;
        this.b = smVar;
        this.c = tu4Var;
        this.d = nq1Var;
        this.e = z93Var;
        this.f = kf0Var;
        this.g = kk2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.fq1 r23, boolean r24, defpackage.ee0 r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.cp1.a(fq1, boolean, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.fq1 r18, java.lang.String r19, defpackage.ee0 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.cp1.a(fq1, java.lang.String, ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
        if (r9 == r5) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
    
        if (r9 == r5) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007c, code lost:
    
        return r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x007a -> B:30:0x007d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.pp1 r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof ads_mobile_sdk.xo1
            if (r0 == 0) goto L13
            r0 = r9
            ads_mobile_sdk.xo1 r0 = (ads_mobile_sdk.xo1) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.xo1 r0 = new ads_mobile_sdk.xo1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.c
            int r1 = r0.e
            r2 = 0
            r3 = 2
            r4 = 1
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L39
            if (r1 == r4) goto L35
            if (r1 != r3) goto L2f
            java.util.Iterator r7 = r0.b
            java.util.Collection r8 = r0.a
            defpackage.wx4.L(r9)
            goto L7d
        L2f:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r2
        L35:
            defpackage.wx4.L(r9)
            goto L56
        L39:
            defpackage.wx4.L(r9)
            if (r8 == 0) goto L88
            java.util.ArrayList r9 = r8.a
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L47
            goto L88
        L47:
            ads_mobile_sdk.zo1 r9 = new ads_mobile_sdk.zo1
            r1 = 0
            r9.<init>(r7, r8, r2, r1)
            r0.e = r4
            java.lang.Object r9 = defpackage.wx4.u(r9, r0)
            if (r9 != r5) goto L56
            goto L7c
        L56:
            java.util.List r9 = (java.util.List) r9
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r8 = r9.iterator()
            r6 = r8
            r8 = r7
            r7 = r6
        L64:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L85
            java.lang.Object r9 = r7.next()
            ym0 r9 = (defpackage.ym0) r9
            r0.a = r8
            r0.b = r7
            r0.e = r3
            java.lang.Object r9 = r9.d(r0)
            if (r9 != r5) goto L7d
        L7c:
            return r5
        L7d:
            ads_mobile_sdk.a81 r9 = (ads_mobile_sdk.a81) r9
            if (r9 == 0) goto L64
            r8.add(r9)
            goto L64
        L85:
            java.util.List r8 = (java.util.List) r8
            return r8
        L88:
            cw0 r7 = defpackage.cw0.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.cp1.a(pp1, ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0099, code lost:
    
        if (r14 == r10) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f4, code lost:
    
        if (r14 == r10) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.fq1 r12, ads_mobile_sdk.t32 r13, defpackage.ee0 r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.cp1.a(fq1, ads_mobile_sdk.t32, ee0):java.lang.Object");
    }
}
