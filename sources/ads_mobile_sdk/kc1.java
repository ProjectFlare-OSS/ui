package ads_mobile_sdk;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kc1 {
    public final Map a;

    public kc1(Map map) {
        map.getClass();
        this.a = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.oo4 r6, defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof ads_mobile_sdk.jc1
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.jc1 r0 = (ads_mobile_sdk.jc1) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.jc1 r0 = new ads_mobile_sdk.jc1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.c
            int r1 = r0.e
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L29
            java.util.Iterator r5 = r0.b
            java.lang.Object r6 = r0.a
            defpackage.wx4.L(r7)
            goto L3d
        L29:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            r5 = 0
            return r5
        L30:
            defpackage.wx4.L(r7)
            java.util.Map r5 = r5.a
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L3d:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L7c
            java.lang.Object r7 = r5.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r1 = r7.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r7 = r7.getValue()
            ew4 r7 = (defpackage.ew4) r7
            sp3 r3 = ads_mobile_sdk.fp0.a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Configuring JsContext with modifier ["
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = "]"
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            ads_mobile_sdk.fp0.b(r1)
            r0.a = r6
            r0.b = r5
            r0.e = r2
            java.lang.Object r7 = r7.a(r6, r0)
            lf0 r1 = defpackage.lf0.a
            if (r7 != r1) goto L3d
            return r1
        L7c:
            y44 r5 = defpackage.y44.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.kc1.a(oo4, ee0):java.lang.Object");
    }
}
