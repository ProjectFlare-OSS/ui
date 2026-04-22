package ads_mobile_sdk;

import defpackage.yi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yd1 implements yi4 {
    public final pi0 a;
    public final h1 b;

    public yd1(pi0 pi0Var, h1 h1Var) {
        pi0Var.getClass();
        h1Var.getClass();
        this.a = pi0Var;
        this.b = h1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d A[PHI: r0
      0x002d: PHI (r0v2 ads_mobile_sdk.mi0) = (r0v1 ads_mobile_sdk.mi0), (r0v3 ads_mobile_sdk.mi0) binds: [B:9:0x0020, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.yi4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.bs0 r3, java.util.Map r4, defpackage.ee0 r5) {
        /*
            r2 = this;
            java.lang.String r3 = "eventName"
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            y44 r5 = defpackage.y44.a
            if (r3 != 0) goto Ld
            return r5
        Ld:
            java.lang.String r0 = "eventId"
            java.lang.Object r4 = r4.get(r0)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L18
            return r5
        L18:
            ads_mobile_sdk.mi0 r0 = ads_mobile_sdk.mi0.b
            java.lang.String r1 = "_ac"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L23
            goto L2d
        L23:
            ads_mobile_sdk.mi0 r0 = ads_mobile_sdk.mi0.c
            java.lang.String r1 = "_ai"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L3f
        L2d:
            ads_mobile_sdk.pi0 r3 = r2.a
            ads_mobile_sdk.h1 r2 = r2.b
            android.os.Bundle r2 = r2.q
            r3.getClass()
            y44 r2 = ads_mobile_sdk.pi0.a(r3, r0, r2, r4)
            lf0 r3 = defpackage.lf0.a
            if (r2 != r3) goto L3f
            return r2
        L3f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.yd1.a(ads_mobile_sdk.bs0, java.util.Map, ee0):java.lang.Object");
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_LOG_SCION_EVENT;
    }
}
