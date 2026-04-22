package ads_mobile_sdk;

import defpackage.j10;
import defpackage.mk5;
import defpackage.vl4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u73 extends lz0 {
    public final defpackage.kf0 c;
    public final vl4 d;
    public final j10 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u73(defpackage.kf0 kf0Var, vl4 vl4Var) {
        super((iq0) null, 3);
        kf0Var.getClass();
        vl4Var.getClass();
        this.c = kf0Var;
        this.d = vl4Var;
        this.e = defpackage.nl1.a(Integer.MAX_VALUE, 6, null);
    }

    @Override // ads_mobile_sdk.lz0
    public final Object e(defpackage.ee0 ee0Var) {
        defpackage.kf0 kf0Var = this.c;
        t73 t73Var = new t73(this, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(t73Var, null), 2);
        return new op0(y44.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f A[PHI: r10 r11
      0x004f: PHI (r10v4 'this' ads_mobile_sdk.u73) = (r10v9 'this' ads_mobile_sdk.u73), (r10v12 'this' ads_mobile_sdk.u73) binds: [B:22:0x004c, B:19:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x004f: PHI (r11v4 java.lang.Object) = (r11v12 java.lang.Object), (r11v1 java.lang.Object) binds: [B:22:0x004c, B:19:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c A[Catch: Exception -> 0x002f, TRY_LEAVE, TryCatch #0 {Exception -> 0x002f, blocks: (B:13:0x002b, B:29:0x0076, B:31:0x007c), top: B:36:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0073 -> B:29:0x0076). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.ee0 r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof ads_mobile_sdk.s73
            if (r0 == 0) goto L13
            r0 = r11
            ads_mobile_sdk.s73 r0 = (ads_mobile_sdk.s73) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.s73 r0 = new ads_mobile_sdk.s73
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.c
            int r1 = r0.e
            r2 = 0
            r3 = 2
            r4 = 1
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L3d
            if (r1 == r4) goto L37
            if (r1 != r3) goto L31
            android.net.Uri r10 = r0.b
            ads_mobile_sdk.u73 r1 = r0.a
            defpackage.wx4.L(r11)     // Catch: java.lang.Exception -> L2f
            goto L76
        L2f:
            r11 = move-exception
            goto L8d
        L31:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r10)
            return r2
        L37:
            ads_mobile_sdk.u73 r10 = r0.a
            defpackage.wx4.L(r11)
            goto L4f
        L3d:
            defpackage.wx4.L(r11)
        L40:
            j10 r11 = r10.e
            r0.a = r10
            r0.b = r2
            r0.e = r4
            java.lang.Object r11 = r11.i(r0)
            if (r11 != r5) goto L4f
            goto L72
        L4f:
            gm2 r11 = (defpackage.gm2) r11
            java.lang.Object r1 = r11.a
            android.net.Uri r1 = (android.net.Uri) r1
            java.lang.Object r11 = r11.b
            java.util.Map r11 = (java.util.Map) r11
            vl4 r6 = r10.d     // Catch: java.lang.Exception -> L89
            java.net.URL r7 = new java.net.URL     // Catch: java.lang.Exception -> L89
            java.lang.String r8 = r1.toString()     // Catch: java.lang.Exception -> L89
            r7.<init>(r8)     // Catch: java.lang.Exception -> L89
            r0.a = r10     // Catch: java.lang.Exception -> L89
            r0.b = r1     // Catch: java.lang.Exception -> L89
            r0.e = r3     // Catch: java.lang.Exception -> L89
            r8 = 10
            java.lang.Object r11 = defpackage.vl4.b(r6, r7, r11, r0, r8)     // Catch: java.lang.Exception -> L89
            if (r11 != r5) goto L73
        L72:
            return r5
        L73:
            r9 = r1
            r1 = r10
            r10 = r9
        L76:
            ev4 r11 = (defpackage.ev4) r11     // Catch: java.lang.Exception -> L2f
            boolean r6 = r11 instanceof ads_mobile_sdk.op0     // Catch: java.lang.Exception -> L2f
            if (r6 == 0) goto L87
            ads_mobile_sdk.op0 r11 = (ads_mobile_sdk.op0) r11     // Catch: java.lang.Exception -> L2f
            java.lang.Object r11 = r11.a()     // Catch: java.lang.Exception -> L2f
            ads_mobile_sdk.wv0 r11 = (ads_mobile_sdk.wv0) r11     // Catch: java.lang.Exception -> L2f
            r11.getClass()     // Catch: java.lang.Exception -> L2f
        L87:
            r10 = r1
            goto L40
        L89:
            r11 = move-exception
            r9 = r1
            r1 = r10
            r10 = r9
        L8d:
            sp3 r6 = ads_mobile_sdk.fp0.a
            java.lang.String r11 = r11.getMessage()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Error while pinging URL: "
            r6.<init>(r7)
            r6.append(r10)
            java.lang.String r10 = ": "
            r6.append(r10)
            r6.append(r11)
            java.lang.String r10 = r6.toString()
            ads_mobile_sdk.fp0.b(r10)
            goto L87
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.u73.f(ee0):java.lang.Object");
    }
}
