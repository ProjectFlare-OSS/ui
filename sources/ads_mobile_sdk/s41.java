package ads_mobile_sdk;

import defpackage.e73;
import defpackage.mk5;
import defpackage.ts4;
import java.util.Map;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s41 implements ts4 {
    private final String a;
    private final h1 b;
    private final e33 c;
    private final Optional d;
    private final e2 e;
    private final pd0 f;
    private final q32 g;
    private final zl2 h;
    private final t32 i;
    public e73 j;

    public s41(String str, h1 h1Var, qs qsVar, e33 e33Var, Optional optional, e2 e2Var, pd0 pd0Var, q32 q32Var, zl2 zl2Var, t32 t32Var) {
        str.getClass();
        h1Var.getClass();
        qsVar.getClass();
        e33Var.getClass();
        optional.getClass();
        e2Var.getClass();
        pd0Var.getClass();
        q32Var.getClass();
        zl2Var.getClass();
        t32Var.getClass();
        this.a = str;
        this.b = h1Var;
        this.c = e33Var;
        this.d = optional;
        this.e = e2Var;
        this.f = pd0Var;
        this.g = q32Var;
        this.h = zl2Var;
        this.i = t32Var;
        a().d.b = f();
        a().d.c = b().c0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r7.a(r6, r1, r0) == r5) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.s41 r6, defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof ads_mobile_sdk.r41
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.r41 r0 = (ads_mobile_sdk.r41) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.r41 r0 = new ads_mobile_sdk.r41
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.b
            int r1 = r0.d
            r2 = 0
            r3 = 2
            r4 = 1
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L37
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.wx4.L(r7)
            goto L56
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r2
        L31:
            ads_mobile_sdk.s41 r6 = r0.a
            defpackage.wx4.L(r7)
            goto L47
        L37:
            defpackage.wx4.L(r7)
            ads_mobile_sdk.e2 r7 = r6.e
            r0.a = r6
            r0.d = r4
            java.lang.Object r7 = r7.i(r0)
            if (r7 != r5) goto L47
            goto L55
        L47:
            ads_mobile_sdk.q32 r7 = r6.g
            ads_mobile_sdk.zl2 r1 = r6.h
            r0.a = r2
            r0.d = r3
            java.lang.Object r6 = r7.a(r6, r1, r0)
            if (r6 != r5) goto L56
        L55:
            return r5
        L56:
            y44 r6 = defpackage.y44.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.s41.a(ads_mobile_sdk.s41, ee0):java.lang.Object");
    }

    @Override // defpackage.ts4
    public final h1 b() {
        return this.b;
    }

    public final t32 c() {
        return this.i;
    }

    @Override // defpackage.ts4
    public void destroy() {
        e2 e2Var = this.e;
        if (e2Var.f.getAndSet(true)) {
            return;
        }
        for (Map.Entry entry : e2Var.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            defpackage.kf0 kf0Var = e2Var.a;
            r1 r1Var = new r1("onAdDestroyed", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(r1Var, null), 2);
        }
    }

    public final String f() {
        return this.a;
    }

    public final e73 getResponseInfo() {
        e73 e73Var = this.j;
        if (e73Var != null) {
            return e73Var;
        }
        defpackage.um1.w("responseInfo");
        throw null;
    }

    public final pd0 h() {
        return this.f;
    }

    @Override // defpackage.ts4
    public Object a(defpackage.ee0 ee0Var) {
        return a(this, ee0Var);
    }

    @Override // defpackage.ts4
    public final e33 a() {
        return this.c;
    }

    @Override // defpackage.ts4
    public final void a(e73 e73Var) {
        e73Var.getClass();
        this.j = e73Var;
    }
}
