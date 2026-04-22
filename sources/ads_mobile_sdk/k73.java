package ads_mobile_sdk;

import defpackage.tu4;
import defpackage.yi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k73 implements yi4 {
    public final fw a;
    public final tu4 b;

    public k73(fw fwVar, tu4 tu4Var) {
        fwVar.getClass();
        tu4Var.getClass();
        this.a = fwVar;
        this.b = tu4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.yi4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.bs0 r5, java.util.Map r6, defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r5 = r7 instanceof ads_mobile_sdk.j73
            if (r5 == 0) goto L13
            r5 = r7
            ads_mobile_sdk.j73 r5 = (ads_mobile_sdk.j73) r5
            int r0 = r5.d
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r5.d = r0
            goto L18
        L13:
            ads_mobile_sdk.j73 r5 = new ads_mobile_sdk.j73
            r5.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r5.b
            int r0 = r5.d
            r1 = 0
            r2 = 1
            y44 r3 = defpackage.y44.a
            if (r0 == 0) goto L32
            if (r0 != r2) goto L2c
            ads_mobile_sdk.k73 r4 = r5.a
            defpackage.wx4.L(r7)     // Catch: ads_mobile_sdk.sa1 -> L2a
            return r3
        L2a:
            r5 = move-exception
            goto L6f
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r1
        L32:
            defpackage.wx4.L(r7)
            java.lang.String r7 = "allowlist"
            java.lang.Object r7 = r6.get(r7)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L52
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Allowlist is missing from an updateAllowlist GMSG: "
            r4.<init>(r5)
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            r5 = 6
            ads_mobile_sdk.r33.a(r4, r1, r5)
            return r3
        L52:
            br r6 = defpackage.dr.e     // Catch: java.lang.IllegalArgumentException -> L7c
            byte[] r6 = r6.a(r7)     // Catch: java.lang.IllegalArgumentException -> L7c
            ads_mobile_sdk.fw r7 = r4.a     // Catch: ads_mobile_sdk.sa1 -> L2a
            ads_mobile_sdk.eu r6 = ads_mobile_sdk.eu.a(r6)     // Catch: ads_mobile_sdk.sa1 -> L2a
            r6.getClass()     // Catch: ads_mobile_sdk.sa1 -> L2a
            r5.a = r4     // Catch: ads_mobile_sdk.sa1 -> L2a
            r5.d = r2     // Catch: ads_mobile_sdk.sa1 -> L2a
            java.lang.Object r4 = r7.a(r6, r5)     // Catch: ads_mobile_sdk.sa1 -> L2a
            lf0 r5 = defpackage.lf0.a
            if (r4 != r5) goto L6e
            return r5
        L6e:
            return r3
        L6f:
            ads_mobile_sdk.r33.b(r5)
            tu4 r4 = r4.b
            ads_mobile_sdk.w23 r4 = (ads_mobile_sdk.w23) r4
            java.lang.String r6 = "Allowlist proto deserialization failed."
            r4.a(r6, r5)
            return r3
        L7c:
            r5 = move-exception
            ads_mobile_sdk.r33.b(r5)
            tu4 r4 = r4.b
            ads_mobile_sdk.w23 r4 = (ads_mobile_sdk.w23) r4
            java.lang.String r6 = "Allowlist gmsg param is not a valid encoded string."
            r4.a(r6, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.k73.a(ads_mobile_sdk.bs0, java.util.Map, ee0):java.lang.Object");
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_UPDATE_CONSENT_ALLOWLIST;
    }
}
