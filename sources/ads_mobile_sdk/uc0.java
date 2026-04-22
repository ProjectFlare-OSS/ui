package ads_mobile_sdk;

import defpackage.yc2;
import defpackage.yi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uc0 implements yi4 {
    public int b;
    public final yc2 a = defpackage.ll0.a();
    public final kq0 c = kq0.GMSG_DELAY_PAGE_CLOSED;
    public final boolean d = true;

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0093, code lost:
    
        if (r7.a(r3, r0) == r5) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.yi4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.bs0 r7, java.util.Map r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r9 instanceof ads_mobile_sdk.tc0
            if (r0 == 0) goto L13
            r0 = r9
            ads_mobile_sdk.tc0 r0 = (ads_mobile_sdk.tc0) r0
            int r1 = r0.g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.g = r1
            goto L18
        L13:
            ads_mobile_sdk.tc0 r0 = new ads_mobile_sdk.tc0
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.e
            int r1 = r0.g
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L49
            if (r1 == r3) goto L39
            if (r1 != r2) goto L33
            java.lang.Object r6 = r0.a
            yc2 r6 = (defpackage.yc2) r6
            defpackage.wx4.L(r9)     // Catch: java.lang.Throwable -> L30
            goto L99
        L30:
            r7 = move-exception
            goto L9f
        L33:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r4
        L39:
            yc2 r6 = r0.d
            java.util.Map r8 = r0.c
            ads_mobile_sdk.bs0 r7 = r0.b
            java.lang.Object r1 = r0.a
            ads_mobile_sdk.uc0 r1 = (ads_mobile_sdk.uc0) r1
            defpackage.wx4.L(r9)
            r9 = r6
            r6 = r1
            goto L5f
        L49:
            defpackage.wx4.L(r9)
            yc2 r9 = r6.a
            r0.a = r6
            r0.b = r7
            r0.c = r8
            r0.d = r9
            r0.g = r3
            java.lang.Object r1 = r9.b(r0)
            if (r1 != r5) goto L5f
            goto L95
        L5f:
            java.lang.String r1 = "start"
            boolean r1 = r8.containsKey(r1)     // Catch: java.lang.Throwable -> L96
            if (r1 == 0) goto L6d
            int r8 = r6.b     // Catch: java.lang.Throwable -> L96
            int r8 = r8 + r3
            r6.b = r8     // Catch: java.lang.Throwable -> L96
            goto L7b
        L6d:
            java.lang.String r1 = "stop"
            boolean r8 = r8.containsKey(r1)     // Catch: java.lang.Throwable -> L96
            if (r8 == 0) goto L7b
            int r8 = r6.b     // Catch: java.lang.Throwable -> L96
            int r8 = r8 + (-1)
            r6.b = r8     // Catch: java.lang.Throwable -> L96
        L7b:
            dx4 r7 = r7.m     // Catch: java.lang.Throwable -> L96
            if (r7 == 0) goto L98
            int r6 = r6.b     // Catch: java.lang.Throwable -> L96
            if (r6 <= 0) goto L84
            goto L85
        L84:
            r3 = 0
        L85:
            r0.a = r9     // Catch: java.lang.Throwable -> L96
            r0.b = r4     // Catch: java.lang.Throwable -> L96
            r0.c = r4     // Catch: java.lang.Throwable -> L96
            r0.d = r4     // Catch: java.lang.Throwable -> L96
            r0.g = r2     // Catch: java.lang.Throwable -> L96
            java.lang.Object r6 = r7.a(r3, r0)     // Catch: java.lang.Throwable -> L96
            if (r6 != r5) goto L98
        L95:
            return r5
        L96:
            r6 = move-exception
            goto La1
        L98:
            r6 = r9
        L99:
            y44 r7 = defpackage.y44.a     // Catch: java.lang.Throwable -> L30
            r6.c(r4)
            return r7
        L9f:
            r9 = r6
            goto La2
        La1:
            r7 = r6
        La2:
            r9.c(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.uc0.a(ads_mobile_sdk.bs0, java.util.Map, ee0):java.lang.Object");
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return this.c;
    }

    @Override // defpackage.yi4
    public final boolean c() {
        return this.d;
    }
}
