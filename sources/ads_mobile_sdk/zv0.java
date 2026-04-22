package ads_mobile_sdk;

import defpackage.vl4;
import defpackage.yi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zv0 implements yi4 {
    public final vl4 a;

    public zv0(vl4 vl4Var) {
        vl4Var.getClass();
        this.a = vl4Var;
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
            boolean r5 = r7 instanceof ads_mobile_sdk.yv0
            if (r5 == 0) goto L13
            r5 = r7
            ads_mobile_sdk.yv0 r5 = (ads_mobile_sdk.yv0) r5
            int r0 = r5.c
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r5.c = r0
            goto L18
        L13:
            ads_mobile_sdk.yv0 r5 = new ads_mobile_sdk.yv0
            r5.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r5.a
            int r0 = r5.c
            y44 r1 = defpackage.y44.a
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L30
            if (r0 != r3) goto L2a
            defpackage.wx4.L(r7)     // Catch: java.lang.Exception -> L28
            return r1
        L28:
            r4 = move-exception
            goto L65
        L2a:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r2
        L30:
            defpackage.wx4.L(r7)
            java.lang.String r7 = "u"
            java.lang.Object r7 = r6.get(r7)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L50
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "URL is missing from an httpTrack GMSG: "
            r4.<init>(r5)
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            r5 = 6
            ads_mobile_sdk.r33.a(r4, r2, r5)
            return r1
        L50:
            vl4 r4 = r4.a     // Catch: java.lang.Exception -> L28
            java.net.URL r6 = new java.net.URL     // Catch: java.lang.Exception -> L28
            r6.<init>(r7)     // Catch: java.lang.Exception -> L28
            r5.c = r3     // Catch: java.lang.Exception -> L28
            r7 = 14
            java.lang.Object r4 = defpackage.vl4.b(r4, r6, r2, r5, r7)     // Catch: java.lang.Exception -> L28
            lf0 r5 = defpackage.lf0.a
            if (r4 != r5) goto L64
            return r5
        L64:
            return r1
        L65:
            ads_mobile_sdk.r33.b(r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.zv0.a(ads_mobile_sdk.bs0, java.util.Map, ee0):java.lang.Object");
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_NAME_HTTP_TRACK;
    }
}
