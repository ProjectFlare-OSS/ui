package ads_mobile_sdk;

import defpackage.mr4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j2 extends qo {
    public final fw l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(fw fwVar, cm0 cm0Var, x xVar, kk2 kk2Var, mr4 mr4Var, defpackage.kf0 kf0Var) {
        super(mr4Var, kf0Var, kk2Var, cm0Var, xVar);
        kf0Var.getClass();
        fwVar.getClass();
        mr4Var.getClass();
        cm0Var.getClass();
        kk2Var.getClass();
        xVar.getClass();
        this.l = fwVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.j2 r5, defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof ads_mobile_sdk.h2
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.h2 r0 = (ads_mobile_sdk.h2) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            ads_mobile_sdk.h2 r0 = new ads_mobile_sdk.h2
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.a
            int r1 = r0.c
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L2c
            if (r1 != r2) goto L26
            defpackage.wx4.L(r6)
            goto L50
        L26:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r3
        L2c:
            defpackage.wx4.L(r6)
            kf0 r6 = r5.d
            ads_mobile_sdk.i2 r1 = new ads_mobile_sdk.i2
            r1.<init>(r5, r3)
            r6.getClass()
            ads_mobile_sdk.p33 r5 = new ads_mobile_sdk.p33
            r5.<init>(r1, r3)
            r1 = 2
            zv0 r4 = defpackage.zv0.a
            an0 r5 = defpackage.mk5.i(r6, r4, r5, r1)
            r0.c = r2
            java.lang.Object r6 = r5.s(r0)
            lf0 r5 = defpackage.lf0.a
            if (r6 != r5) goto L50
            return r5
        L50:
            ev4 r6 = (defpackage.ev4) r6
            if (r6 == 0) goto L62
            boolean r5 = r6 instanceof ads_mobile_sdk.ip0
            if (r5 == 0) goto L5b
            ads_mobile_sdk.ip0 r6 = (ads_mobile_sdk.ip0) r6
            return r6
        L5b:
            ads_mobile_sdk.op0 r6 = (ads_mobile_sdk.op0) r6
            java.lang.Object r5 = r6.b
            r3 = r5
            r7 r3 = (defpackage.r7) r3
        L62:
            ads_mobile_sdk.op0 r5 = new ads_mobile_sdk.op0
            ads_mobile_sdk.g2 r6 = new ads_mobile_sdk.g2
            r6.<init>(r3)
            r5.<init>(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.j2.a(ads_mobile_sdk.j2, ee0):java.lang.Object");
    }

    @Override // defpackage.zi4
    public final Object c(defpackage.ee0 ee0Var) {
        return a(this, ee0Var);
    }

    @Override // ads_mobile_sdk.qo, ads_mobile_sdk.lz0
    public final Object e(defpackage.ee0 ee0Var) {
        cm0 cm0Var = this.f;
        cm0Var.getClass();
        return ((Boolean) cm0Var.a("gads:ad_id_init_from_signal_source_enabled", Boolean.FALSE, vl.b)).booleanValue() ? qo.c(this, ee0Var) : new op0(y44.a);
    }

    @Override // defpackage.zi4
    public final oq0 a() {
        return oq0.AD_ID_INFO;
    }
}
