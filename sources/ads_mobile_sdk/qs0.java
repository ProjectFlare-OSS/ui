package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.qu4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qs0 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ qu4 b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qs0(qu4 qu4Var, String str, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = qu4Var;
        this.c = str;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new qs0(this.b, this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new qs0(this.b, this.c, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        if (r1.a(r0, r5) == r6) goto L24;
     */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
        /*
            r5 = this;
            int r0 = r5.a
            r1 = 0
            y44 r2 = defpackage.y44.a
            r3 = 2
            r4 = 1
            if (r0 == 0) goto L1b
            if (r0 == r4) goto L17
            if (r0 != r3) goto L11
            defpackage.wx4.L(r6)
            goto L6a
        L11:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r1
        L17:
            defpackage.wx4.L(r6)
            goto L4f
        L1b:
            defpackage.wx4.L(r6)
            qu4 r6 = r5.b
            zy4 r6 = r6.c()
            if (r6 == 0) goto L34
            java.lang.String r0 = r5.c
            qu4 r1 = r5.b
            ads_mobile_sdk.bs0 r1 = r1.b()
            ads_mobile_sdk.bj1 r6 = (ads_mobile_sdk.bj1) r6
            java.lang.String r1 = r6.a(r1, r0)
        L34:
            lf0 r6 = defpackage.lf0.a
            if (r1 == 0) goto L55
            java.lang.String r0 = "\n          let script = document.createElement('script');\n          script.type = 'text/javascript';\n          script.src = '"
            java.lang.String r3 = "';\n          if (document.head) {\n            document.head.appendChild(script);\n          } else {\n            document.addEventListener('DOMContentLoaded', function () {\n              document.head.appendChild(script);\n            });\n          }\n        "
            java.lang.String r0 = defpackage.s82.q(r0, r1, r3)
            qu4 r1 = r5.b
            ads_mobile_sdk.bs0 r1 = r1.b()
            r5.a = r4
            java.lang.Object r0 = r1.a(r0, r5)
            if (r0 != r6) goto L4f
            goto L69
        L4f:
            qu4 r5 = r5.b
            r5.getClass()
            return r2
        L55:
            qu4 r0 = r5.b
            ads_mobile_sdk.zl2 r0 = r0.d()
            if (r0 == 0) goto L6a
            java.lang.String r1 = r5.c
            ads_mobile_sdk.u20 r4 = ads_mobile_sdk.u20.AD_RESOURCE_CREATIVE
            r5.a = r3
            java.lang.Object r5 = ads_mobile_sdk.zl2.a(r0, r1, r4, r5)
            if (r5 != r6) goto L6a
        L69:
            return r6
        L6a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.qs0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
