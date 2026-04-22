package ads_mobile_sdk;

import defpackage.zi4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v9 implements zi4 {
    public final n9 a;
    public final List b;

    public v9(cm0 cm0Var, n9 n9Var) {
        cm0Var.getClass();
        n9Var.getClass();
        this.a = n9Var;
        this.b = cm0Var.O();
    }

    @Override // defpackage.zi4
    public final oq0 a() {
        return oq0.ADAPTER_VERSIONS;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.zi4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.u9
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.u9 r0 = (ads_mobile_sdk.u9) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.u9 r0 = new ads_mobile_sdk.u9
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.c
            int r1 = r0.e
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L34
            if (r1 != r3) goto L2e
            java.util.LinkedHashMap r7 = r0.b
            ads_mobile_sdk.v9 r0 = r0.a
            defpackage.wx4.L(r8)
            r6 = r8
            r8 = r7
            r7 = r0
            r0 = r6
            goto L65
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r2
        L34:
            defpackage.wx4.L(r8)
            java.util.List r8 = r7.b
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L4c
            ads_mobile_sdk.op0 r7 = new ads_mobile_sdk.op0
            ads_mobile_sdk.t9 r8 = new ads_mobile_sdk.t9
            dw0 r0 = defpackage.dw0.a
            r8.<init>(r0)
            r7.<init>(r8)
            return r7
        L4c:
            java.util.LinkedHashMap r8 = new java.util.LinkedHashMap
            r8.<init>()
            ads_mobile_sdk.n9 r1 = r7.a
            r0.a = r7
            r0.b = r8
            r0.e = r3
            r1.getClass()
            java.lang.Object r0 = ads_mobile_sdk.n9.a(r1, r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L65
            return r1
        L65:
            java.util.Map r0 = (java.util.Map) r0
            java.util.List r7 = r7.b
            java.util.Iterator r7 = r7.iterator()
        L6d:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto La3
            java.lang.Object r1 = r7.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r3 = r0.get(r1)
            ads_mobile_sdk.i8 r3 = (ads_mobile_sdk.i8) r3
            if (r3 == 0) goto L8b
            x6 r3 = r3.a
            if (r3 == 0) goto L8b
            w6 r3 = r3.getInitializationState()
            if (r3 != 0) goto L8d
        L8b:
            w6 r3 = defpackage.w6.a
        L8d:
            java.lang.Object r4 = r0.get(r1)
            ads_mobile_sdk.i8 r4 = (ads_mobile_sdk.i8) r4
            if (r4 == 0) goto L98
            y6 r4 = r4.b
            goto L99
        L98:
            r4 = r2
        L99:
            w6 r5 = defpackage.w6.c
            if (r3 != r5) goto L6d
            if (r4 == 0) goto L6d
            r8.put(r1, r4)
            goto L6d
        La3:
            ads_mobile_sdk.op0 r7 = new ads_mobile_sdk.op0
            ads_mobile_sdk.t9 r0 = new ads_mobile_sdk.t9
            r0.<init>(r8)
            r7.<init>(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.v9.c(ee0):java.lang.Object");
    }
}
