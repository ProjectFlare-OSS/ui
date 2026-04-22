package ads_mobile_sdk;

import defpackage.po4;
import defpackage.sm4;
import defpackage.y44;
import defpackage.yc2;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gc3 extends yg0 implements po4, sm4 {
    public final yc2 c;
    public f93 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc3(defpackage.kf0 kf0Var, Map map) {
        super(kf0Var, map);
        kf0Var.getClass();
        map.getClass();
        this.c = defpackage.ll0.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.gc3 r10, ads_mobile_sdk.f93 r11, defpackage.ee0 r12) throws java.lang.Throwable {
        /*
            boolean r0 = r12 instanceof ads_mobile_sdk.ec3
            if (r0 == 0) goto L13
            r0 = r12
            ads_mobile_sdk.ec3 r0 = (ads_mobile_sdk.ec3) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.ec3 r0 = new ads_mobile_sdk.ec3
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.d
            int r1 = r0.f
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2f
            yc2 r10 = r0.c
            ads_mobile_sdk.f93 r11 = r0.b
            ads_mobile_sdk.gc3 r0 = r0.a
            defpackage.wx4.L(r12)
            r12 = r10
            r10 = r0
        L2d:
            r9 = r11
            goto L4b
        L2f:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r10)
            return r3
        L35:
            defpackage.wx4.L(r12)
            yc2 r12 = r10.c
            r0.a = r10
            r0.b = r11
            r0.c = r12
            r0.f = r2
            java.lang.Object r0 = r12.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L2d
            return r1
        L4b:
            ads_mobile_sdk.f93 r11 = r10.d     // Catch: java.lang.Throwable -> L5b
            y44 r0 = defpackage.y44.a
            if (r11 == 0) goto L5e
            boolean r11 = defpackage.um1.d(r9, r11)     // Catch: java.lang.Throwable -> L5b
            if (r11 == 0) goto L5e
            r12.c(r3)
            return r0
        L5b:
            r0 = move-exception
            r10 = r0
            goto L9e
        L5e:
            r10.d = r9     // Catch: java.lang.Throwable -> L5b
            java.lang.String r5 = "onViewabilityEvent"
            java.util.Map r11 = r10.b     // Catch: java.lang.Throwable -> L5b
            java.util.Set r11 = r11.entrySet()     // Catch: java.lang.Throwable -> L5b
            java.util.Iterator r11 = r11.iterator()     // Catch: java.lang.Throwable -> L5b
        L6c:
            boolean r1 = r11.hasNext()     // Catch: java.lang.Throwable -> L5b
            if (r1 == 0) goto L9a
            java.lang.Object r1 = r11.next()     // Catch: java.lang.Throwable -> L5b
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r2 = r1.getKey()     // Catch: java.lang.Throwable -> L5b
            r6 = r2
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r7 = r1.getValue()     // Catch: java.lang.Throwable -> L5b
            kf0 r1 = r10.a     // Catch: java.lang.Throwable -> L5b
            ads_mobile_sdk.fc3 r4 = new ads_mobile_sdk.fc3     // Catch: java.lang.Throwable -> L5b
            r8 = 0
            r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L5b
            zv0 r2 = defpackage.zv0.a     // Catch: java.lang.Throwable -> L5b
            r1.getClass()     // Catch: java.lang.Throwable -> L5b
            ads_mobile_sdk.q33 r6 = new ads_mobile_sdk.q33     // Catch: java.lang.Throwable -> L5b
            r6.<init>(r4, r3)     // Catch: java.lang.Throwable -> L5b
            r4 = 2
            defpackage.mk5.T(r1, r2, r6, r4)     // Catch: java.lang.Throwable -> L5b
            goto L6c
        L9a:
            r12.c(r3)
            return r0
        L9e:
            r12.c(r3)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.gc3.a(ads_mobile_sdk.gc3, ads_mobile_sdk.f93, ee0):java.lang.Object");
    }

    @Override // defpackage.po4
    public final Object b(f93 f93Var, defpackage.ee0 ee0Var) {
        return a(this, f93Var, ee0Var);
    }

    @Override // defpackage.sm4
    public final Object c(f93 f93Var, defpackage.ee0 ee0Var) throws Throwable {
        Object objA = a(this, f93Var, ee0Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }
}
