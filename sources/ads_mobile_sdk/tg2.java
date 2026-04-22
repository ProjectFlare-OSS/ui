package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tg2 extends dv3 implements defpackage.e91 {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ ug2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tg2(ug2 ug2Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.c = ug2Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        tg2 tg2Var = new tg2(this.c, ee0Var);
        tg2Var.b = obj;
        return tg2Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        tg2 tg2Var = new tg2(this.c, (defpackage.ee0) obj2);
        tg2Var.b = (defpackage.kf0) obj;
        return tg2Var.invokeSuspend(y44.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0096  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0093 -> B:11:0x002b). Please report as a decompilation issue!!! */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            r14 = this;
            int r0 = r14.a
            r1 = 0
            r2 = 2
            r3 = 1
            lf0 r4 = defpackage.lf0.a
            if (r0 == 0) goto L23
            if (r0 == r3) goto L1b
            if (r0 != r2) goto L15
            java.lang.Object r0 = r14.b
            kf0 r0 = (defpackage.kf0) r0
            defpackage.wx4.L(r15)
            goto L2b
        L15:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r14)
            return r1
        L1b:
            java.lang.Object r0 = r14.b
            kf0 r0 = (defpackage.kf0) r0
            defpackage.wx4.L(r15)
            goto L89
        L23:
            defpackage.wx4.L(r15)
            java.lang.Object r15 = r14.b
            r0 = r15
            kf0 r0 = (defpackage.kf0) r0
        L2b:
            boolean r15 = defpackage.wx4.H(r0)
            if (r15 == 0) goto L96
            ads_mobile_sdk.ug2 r15 = r14.c
            hf3 r6 = new hf3
            ye0 r5 = r14.getContext()
            r6.<init>(r5)
            long r7 = r15.b()
            long r7 = defpackage.es0.e(r7)
            hu4 r5 = new hu4
            r13 = 0
            r5.<init>(r3, r1, r13)
            defpackage.a74.u(r6, r7, r5)
            j10 r15 = r15.i
            l92 r15 = r15.f()
            lf r11 = new lf
            r5 = 3
            r11.<init>(r2, r1, r5)
            ff3 r5 = new ff3
            java.lang.Object r7 = r15.b
            lx r7 = (defpackage.lx) r7
            jx r8 = defpackage.jx.a
            kx r9 = defpackage.kx.a
            java.lang.Object r15 = r15.c
            r12 = r15
            f91 r12 = (defpackage.f91) r12
            r10 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r6.f(r5, r13)
            r14.b = r0
            r14.a = r3
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r15 = defpackage.hf3.f
            java.lang.Object r15 = r15.get(r6)
            boolean r15 = r15 instanceof defpackage.ff3
            if (r15 == 0) goto L82
            java.lang.Object r15 = r6.c(r14)
            goto L86
        L82:
            java.lang.Object r15 = r6.d(r14)
        L86:
            if (r15 != r4) goto L89
            goto L95
        L89:
            ads_mobile_sdk.ug2 r15 = r14.c
            r14.b = r0
            r14.a = r2
            java.lang.Object r15 = r15.a(r14)
            if (r15 != r4) goto L2b
        L95:
            return r4
        L96:
            y44 r14 = defpackage.y44.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.tg2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
