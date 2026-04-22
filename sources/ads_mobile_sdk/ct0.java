package ads_mobile_sdk;

import defpackage.ew4;
import defpackage.oo4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ct0 implements ew4 {
    public final Map a;

    public ct0(Map map) {
        map.getClass();
        this.a = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.oo4 r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof ads_mobile_sdk.bt0
            if (r0 == 0) goto L13
            r0 = r9
            ads_mobile_sdk.bt0 r0 = (ads_mobile_sdk.bt0) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.bt0 r0 = new ads_mobile_sdk.bt0
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.c
            int r1 = r0.e
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L29
            java.util.Iterator r7 = r0.b
            oo4 r8 = r0.a
            defpackage.wx4.L(r9)
            goto L3d
        L29:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            r7 = 0
            return r7
        L30:
            defpackage.wx4.L(r9)
            java.util.Map r7 = r7.a
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L3d:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L73
            java.lang.Object r9 = r7.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.lang.Object r1 = r9.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r9 = r9.getValue()
            yi4 r9 = (defpackage.yi4) r9
            sp3 r3 = ads_mobile_sdk.fp0.a
            java.lang.String r3 = r9.d()
            java.lang.String r4 = "] adKey: ["
            java.lang.String r5 = "]"
            java.lang.String r6 = "Installing gmsg handler for ["
            defpackage.s82.x(r6, r1, r4, r3, r5)
            r0.a = r8
            r0.b = r7
            r0.e = r2
            java.lang.Object r9 = r8.a(r1, r9, r0)
            lf0 r1 = defpackage.lf0.a
            if (r9 != r1) goto L3d
            return r1
        L73:
            y44 r7 = defpackage.y44.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ct0.a(oo4, ee0):java.lang.Object");
    }

    @Override // defpackage.ew4
    public final /* bridge */ /* synthetic */ Object a(Object obj, jc1 jc1Var) {
        return a((oo4) obj, (defpackage.ee0) jc1Var);
    }
}
