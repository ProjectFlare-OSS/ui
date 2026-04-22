package ads_mobile_sdk;

import defpackage.ad2;
import defpackage.tu4;
import defpackage.w6;
import defpackage.y6;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g01 {
    public final n9 a;
    public final tu4 b;

    public g01(n9 n9Var, tu4 tu4Var) {
        n9Var.getClass();
        tu4Var.getClass();
        this.a = n9Var;
        this.b = tu4Var;
        new ad2(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.g01 r5, defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof ads_mobile_sdk.f01
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.f01 r0 = (ads_mobile_sdk.f01) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.f01 r0 = new ads_mobile_sdk.f01
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.c
            int r1 = r0.e
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2d
            pp1 r5 = r0.b
            ads_mobile_sdk.g01 r0 = r0.a
            defpackage.wx4.L(r6)
            r4 = r6
            r6 = r5
            r5 = r0
            r0 = r4
            goto L50
        L2d:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            r5 = 0
            return r5
        L34:
            defpackage.wx4.L(r6)
            pp1 r6 = new pp1
            r6.<init>()
            ads_mobile_sdk.n9 r1 = r5.a
            r0.a = r5
            r0.b = r6
            r0.e = r2
            r1.getClass()
            java.lang.Object r0 = ads_mobile_sdk.n9.a(r1, r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L50
            return r1
        L50:
            java.util.Map r0 = (java.util.Map) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L5a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L8c
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            ads_mobile_sdk.i8 r1 = (ads_mobile_sdk.i8) r1
            x6 r3 = r1.a     // Catch: java.lang.Exception -> L81
            y6 r1 = r1.b     // Catch: java.lang.Exception -> L81
            r5.getClass()     // Catch: java.lang.Exception -> L81
            fq1 r1 = a(r2, r3, r1)     // Catch: java.lang.Exception -> L81
            r6.t(r1)     // Catch: java.lang.Exception -> L81
            goto L5a
        L81:
            r1 = move-exception
            tu4 r2 = r5.b
            ads_mobile_sdk.w23 r2 = (ads_mobile_sdk.w23) r2
            java.lang.String r3 = "InspectorAdapterInfo.updateAdapters"
            r2.a(r3, r1)
            goto L5a
        L8c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.g01.a(ads_mobile_sdk.g01, ee0):java.lang.Object");
    }

    public static defpackage.fq1 a(String str, defpackage.x6 x6Var, y6 y6Var) {
        String str2;
        String str3;
        defpackage.fq1 fq1Var = new defpackage.fq1();
        fq1Var.w("adapterClassName", str);
        String str4 = "";
        if (y6Var == null || (str2 = y6Var.a) == null) {
            str2 = "";
        }
        fq1Var.w("version", str2);
        if (y6Var != null && (str3 = y6Var.b) != null) {
            str4 = str3;
        }
        fq1Var.w("sdkVersion", str4);
        fq1Var.u(Integer.valueOf(x6Var.getInitializationState() == w6.c ? 1 : 0), "status");
        fq1Var.w("description", x6Var.getDescription());
        fq1Var.u(Integer.valueOf(x6Var.getLatency()), "initializationLatencyMillis");
        fq1Var.v("supportsInitialization", Boolean.valueOf(y6Var != null));
        return fq1Var;
    }
}
