package ads_mobile_sdk;

import defpackage.ei4;
import defpackage.hs4;
import defpackage.mk5;
import defpackage.vl4;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e4 extends hs4 {
    public final cm0 c;
    public final vl4 d;
    public final defpackage.kf0 e;

    public e4(cm0 cm0Var, vl4 vl4Var, defpackage.kf0 kf0Var) {
        cm0Var.getClass();
        vl4Var.getClass();
        kf0Var.getClass();
        this.c = cm0Var;
        this.d = vl4Var;
        this.e = kf0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.e4 r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            boolean r0 = r9 instanceof ads_mobile_sdk.d4
            if (r0 == 0) goto L13
            r0 = r9
            ads_mobile_sdk.d4 r0 = (ads_mobile_sdk.d4) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.d4 r0 = new ads_mobile_sdk.d4
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.b
            int r1 = r0.d
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            ads_mobile_sdk.e4 r8 = r0.a
            defpackage.wx4.L(r9)
            goto L91
        L27:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            r8 = 0
            return r8
        L2e:
            defpackage.wx4.L(r9)
            ads_mobile_sdk.cm0 r9 = r8.c
            r9.getClass()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            ads_mobile_sdk.fl r3 = ads_mobile_sdk.vl.b
            java.lang.String r4 = "gads:ad_request_http_client_enabled"
            java.lang.Object r9 = r9.a(r4, r1, r3)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L91
            vl4 r9 = r8.d
            ads_mobile_sdk.cm0 r1 = r8.c
            r1.getClass()
            r3 = 5
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            ads_mobile_sdk.kl r5 = ads_mobile_sdk.vl.f
            java.lang.String r6 = "gads:ad_request_http_client_max_idle_connections"
            java.lang.Object r1 = r1.a(r6, r4, r5)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            ads_mobile_sdk.cm0 r4 = r8.c
            r4.getClass()
            int r5 = defpackage.es0.d
            gs0 r5 = defpackage.gs0.MINUTES
            long r6 = defpackage.as4.G(r3, r5)
            es0 r3 = new es0
            r3.<init>(r6)
            ads_mobile_sdk.ql r6 = ads_mobile_sdk.vl.m
            java.lang.String r7 = "gads:ad_request_http_client_connection_pool_keep_alive_minutes"
            java.lang.Object r3 = r4.a(r7, r3, r6)
            es0 r3 = (defpackage.es0) r3
            long r3 = r3.a
            long r3 = defpackage.es0.j(r3, r5)
            r0.a = r8
            r0.d = r2
            java.lang.Object r9 = r9.a(r1, r3, r0)
            lf0 r0 = defpackage.lf0.a
            if (r9 != r0) goto L91
            return r0
        L91:
            ads_mobile_sdk.cm0 r9 = r8.c
            r9.getClass()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            ads_mobile_sdk.fl r1 = ads_mobile_sdk.vl.b
            java.lang.String r2 = "gads:preconnect_initialization_task_enabled"
            java.lang.Object r9 = r9.a(r2, r0, r1)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto Lab
            r8.b()
        Lab:
            ads_mobile_sdk.op0 r8 = new ads_mobile_sdk.op0
            y44 r9 = defpackage.y44.a
            r8.<init>(r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.e4.a(ads_mobile_sdk.e4, ee0):java.lang.Object");
    }

    public final void b() {
        cm0 cm0Var = this.c;
        cm0Var.getClass();
        Iterator it = ((List) cm0Var.a("gads:preconnect_urls", ei4.s("https://googleads.g.doubleclick.net", "https://pubads.g.doubleclick.net"), vl.g)).iterator();
        while (it.hasNext()) {
            mk5.T(this.e, null, new c4(this, (String) it.next(), null), 3);
        }
    }

    @Override // ads_mobile_sdk.lz0
    public final Object e(defpackage.ee0 ee0Var) {
        return a(this, ee0Var);
    }
}
