package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.rj3;
import defpackage.y44;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sf2 extends dv3 implements defpackage.e91 {
    public yc2 a;
    public xf2 b;
    public int c;
    public final /* synthetic */ xf2 d;
    public final /* synthetic */ rj3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf2(xf2 xf2Var, rj3 rj3Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.d = xf2Var;
        this.e = rj3Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new sf2(this.d, this.e, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new sf2(this.d, this.e, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        if (r0.collect(r2, r5) == r4) goto L21;
     */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
        /*
            r5 = this;
            int r0 = r5.c
            r1 = 2
            r2 = 1
            r3 = 0
            lf0 r4 = defpackage.lf0.a
            if (r0 == 0) goto L1f
            if (r0 == r2) goto L17
            if (r0 == r1) goto L13
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r3
        L13:
            defpackage.wx4.L(r6)
            goto L52
        L17:
            ads_mobile_sdk.xf2 r0 = r5.b
            yc2 r2 = r5.a
            defpackage.wx4.L(r6)
            goto L34
        L1f:
            defpackage.wx4.L(r6)
            ads_mobile_sdk.xf2 r0 = r5.d
            yc2 r6 = r0.f
            r5.a = r6
            r5.b = r0
            r5.c = r2
            java.lang.Object r2 = r6.b(r5)
            if (r2 != r4) goto L33
            goto L51
        L33:
            r2 = r6
        L34:
            ep1 r6 = r0.g     // Catch: java.lang.Throwable -> L58
            r2.c(r3)
            if (r6 != 0) goto L3e
            y44 r5 = defpackage.y44.a
            return r5
        L3e:
            rj3 r0 = r5.e
            ads_mobile_sdk.rf2 r2 = new ads_mobile_sdk.rf2
            r2.<init>(r6)
            r5.a = r3
            r5.b = r3
            r5.c = r1
            java.lang.Object r5 = r0.collect(r2, r5)
            if (r5 != r4) goto L52
        L51:
            return r4
        L52:
            x70 r5 = new x70
            r5.<init>()
            throw r5
        L58:
            r5 = move-exception
            r2.c(r3)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.sf2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
