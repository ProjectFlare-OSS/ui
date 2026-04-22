package ads_mobile_sdk;

import defpackage.oi4;
import defpackage.y44;
import defpackage.yc2;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vg0 implements oi4 {
    public final yc2 a = defpackage.ll0.a();
    public b71 b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009c A[Catch: all -> 0x00b1, PHI: r9 r11
      0x009c: PHI (r9v8 'this' ??) = (r9v18 'this' ??), (r9v19 'this' ??) binds: [B:39:0x0099, B:21:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x009c: PHI (r11v10 java.lang.Object) = (r11v9 java.lang.Object), (r11v1 java.lang.Object) binds: [B:39:0x0099, B:21:0x004b] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x00b1, blocks: (B:21:0x004b, B:41:0x009c, B:24:0x0055, B:38:0x008f, B:35:0x0082), top: B:52:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v8, types: [ads_mobile_sdk.b71] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.mg0 r10, defpackage.ee0 r11) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r11 instanceof ads_mobile_sdk.rg0
            if (r0 == 0) goto L13
            r0 = r11
            ads_mobile_sdk.rg0 r0 = (ads_mobile_sdk.rg0) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.rg0 r0 = new ads_mobile_sdk.rg0
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.c
            int r1 = r0.e
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            lf0 r8 = defpackage.lf0.a
            if (r1 == 0) goto L62
            if (r1 == r6) goto L59
            if (r1 == r5) goto L4f
            if (r1 == r4) goto L47
            if (r1 == r3) goto L3f
            if (r1 == r2) goto L36
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r9)
            return r7
        L36:
            java.lang.Object r9 = r0.a
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            defpackage.wx4.L(r11)
            goto Lc7
        L3f:
            java.lang.Object r9 = r0.a
            ev4 r9 = (defpackage.ev4) r9
            defpackage.wx4.L(r11)
            return r9
        L47:
            java.lang.Object r9 = r0.a
            ads_mobile_sdk.b71 r9 = (ads_mobile_sdk.b71) r9
            defpackage.wx4.L(r11)     // Catch: java.lang.Throwable -> Lb1
            goto L9c
        L4f:
            ads_mobile_sdk.b71 r9 = r0.b
            java.lang.Object r10 = r0.a
            e91 r10 = (defpackage.e91) r10
            defpackage.wx4.L(r11)     // Catch: java.lang.Throwable -> Lb1
            goto L8f
        L59:
            java.lang.Object r9 = r0.a
            r10 = r9
            e91 r10 = (defpackage.e91) r10
            defpackage.wx4.L(r11)
            goto L70
        L62:
            defpackage.wx4.L(r11)
            r0.a = r10
            r0.e = r6
            java.lang.Object r11 = r9.b(r0)
            if (r11 != r8) goto L70
            goto Lc5
        L70:
            ev4 r11 = (defpackage.ev4) r11
            boolean r9 = r11 instanceof ads_mobile_sdk.ip0
            if (r9 == 0) goto L79
            ads_mobile_sdk.ip0 r11 = (ads_mobile_sdk.ip0) r11
            return r11
        L79:
            r11.getClass()
            ads_mobile_sdk.op0 r11 = (ads_mobile_sdk.op0) r11
            java.lang.Object r9 = r11.b
            ads_mobile_sdk.b71 r9 = (ads_mobile_sdk.b71) r9
            r0.a = r10     // Catch: java.lang.Throwable -> Lb1
            r0.b = r9     // Catch: java.lang.Throwable -> Lb1
            r0.e = r5     // Catch: java.lang.Throwable -> Lb1
            java.lang.Object r11 = r9.d(r0)     // Catch: java.lang.Throwable -> Lb1
            if (r11 != r8) goto L8f
            goto Lc5
        L8f:
            r0.a = r9     // Catch: java.lang.Throwable -> Lb1
            r0.b = r7     // Catch: java.lang.Throwable -> Lb1
            r0.e = r4     // Catch: java.lang.Throwable -> Lb1
            java.lang.Object r11 = r10.invoke(r9, r0)     // Catch: java.lang.Throwable -> Lb1
            if (r11 != r8) goto L9c
            goto Lc5
        L9c:
            ev4 r11 = (defpackage.ev4) r11     // Catch: java.lang.Throwable -> Lb1
            cg2 r10 = defpackage.cg2.b
            ads_mobile_sdk.sg0 r1 = new ads_mobile_sdk.sg0
            r1.<init>(r9, r7)
            r0.a = r11
            r0.e = r3
            java.lang.Object r9 = defpackage.mk5.p0(r10, r1, r0)
            if (r9 != r8) goto Lb0
            goto Lc5
        Lb0:
            return r11
        Lb1:
            r10 = move-exception
            cg2 r11 = defpackage.cg2.b
            ads_mobile_sdk.sg0 r1 = new ads_mobile_sdk.sg0
            r1.<init>(r9, r7)
            r0.a = r10
            r0.b = r7
            r0.e = r2
            java.lang.Object r9 = defpackage.mk5.p0(r11, r1, r0)
            if (r9 != r8) goto Lc6
        Lc5:
            return r8
        Lc6:
            r9 = r10
        Lc7:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.vg0.a(ads_mobile_sdk.mg0, ee0):java.lang.Object");
    }

    public abstract Object a(String str, defpackage.ee0 ee0Var);

    /* JADX WARN: Removed duplicated region for block: B:41:0x0098 A[Catch: all -> 0x00bf, TryCatch #3 {all -> 0x00bf, blocks: (B:21:0x0048, B:39:0x0092, B:41:0x0098, B:42:0x009b), top: B:64:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009b A[Catch: all -> 0x00bf, TRY_LEAVE, TryCatch #3 {all -> 0x00bf, blocks: (B:21:0x0048, B:39:0x0092, B:41:0x0098, B:42:0x009b), top: B:64:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r9 instanceof ads_mobile_sdk.og0
            if (r0 == 0) goto L13
            r0 = r9
            ads_mobile_sdk.og0 r0 = (ads_mobile_sdk.og0) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.og0 r0 = new ads_mobile_sdk.og0
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.c
            int r1 = r0.e
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            lf0 r6 = defpackage.lf0.a
            if (r1 == 0) goto L5a
            if (r1 == r4) goto L4c
            if (r1 == r3) goto L40
            if (r1 != r2) goto L3a
            java.lang.Object r8 = r0.b
            ads_mobile_sdk.b71 r8 = (ads_mobile_sdk.b71) r8
            java.lang.Object r0 = r0.a
            yc2 r0 = (defpackage.yc2) r0
            defpackage.wx4.L(r9)     // Catch: java.lang.Throwable -> L37
            goto Lb3
        L37:
            r8 = move-exception
            goto Lc1
        L3a:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r5
        L40:
            java.lang.Object r8 = r0.b
            yc2 r8 = (defpackage.yc2) r8
            java.lang.Object r1 = r0.a
            ads_mobile_sdk.vg0 r1 = (ads_mobile_sdk.vg0) r1
            defpackage.wx4.L(r9)     // Catch: java.lang.Throwable -> Lbf
            goto L92
        L4c:
            java.lang.Object r8 = r0.b
            yc2 r8 = (defpackage.yc2) r8
            java.lang.Object r1 = r0.a
            ads_mobile_sdk.vg0 r1 = (ads_mobile_sdk.vg0) r1
            defpackage.wx4.L(r9)
            r9 = r8
            r8 = r1
            goto L6c
        L5a:
            defpackage.wx4.L(r9)
            yc2 r9 = r8.a
            r0.a = r8
            r0.b = r9
            r0.e = r4
            java.lang.Object r1 = r9.b(r0)
            if (r1 != r6) goto L6c
            goto Lb0
        L6c:
            ads_mobile_sdk.b71 r1 = r8.b     // Catch: java.lang.Throwable -> L7e
            if (r1 == 0) goto L81
            ads_mobile_sdk.bs0 r4 = r1.a     // Catch: java.lang.Throwable -> L7e
            java.util.concurrent.atomic.AtomicBoolean r4 = r4.j     // Catch: java.lang.Throwable -> L7e
            boolean r4 = r4.get()     // Catch: java.lang.Throwable -> L7e
            if (r4 == 0) goto L7b
            goto L81
        L7b:
            r0 = r9
            r8 = r1
            goto Lb3
        L7e:
            r8 = move-exception
            r0 = r9
            goto Lc1
        L81:
            r0.a = r8     // Catch: java.lang.Throwable -> L7e
            r0.b = r9     // Catch: java.lang.Throwable -> L7e
            r0.e = r3     // Catch: java.lang.Throwable -> L7e
            java.lang.Object r1 = r8.a(r5, r0)     // Catch: java.lang.Throwable -> L7e
            if (r1 != r6) goto L8e
            goto Lb0
        L8e:
            r7 = r1
            r1 = r8
            r8 = r9
            r9 = r7
        L92:
            ev4 r9 = (defpackage.ev4) r9     // Catch: java.lang.Throwable -> Lbf
            boolean r3 = r9 instanceof ads_mobile_sdk.ip0     // Catch: java.lang.Throwable -> Lbf
            if (r3 == 0) goto L9b
            ads_mobile_sdk.ip0 r9 = (ads_mobile_sdk.ip0) r9     // Catch: java.lang.Throwable -> Lbf
            goto Lb9
        L9b:
            r9.getClass()     // Catch: java.lang.Throwable -> Lbf
            ads_mobile_sdk.op0 r9 = (ads_mobile_sdk.op0) r9     // Catch: java.lang.Throwable -> Lbf
            java.lang.Object r9 = r9.b     // Catch: java.lang.Throwable -> Lbf
            ads_mobile_sdk.b71 r9 = (ads_mobile_sdk.b71) r9     // Catch: java.lang.Throwable -> Lbf
            r0.a = r8     // Catch: java.lang.Throwable -> Lbf
            r0.b = r9     // Catch: java.lang.Throwable -> Lbf
            r0.e = r2     // Catch: java.lang.Throwable -> Lbf
            java.lang.Object r0 = r1.b(r9, r0)     // Catch: java.lang.Throwable -> Lbf
            if (r0 != r6) goto Lb1
        Lb0:
            return r6
        Lb1:
            r0 = r8
            r8 = r9
        Lb3:
            ads_mobile_sdk.op0 r9 = new ads_mobile_sdk.op0     // Catch: java.lang.Throwable -> Lbd
            r9.<init>(r8)     // Catch: java.lang.Throwable -> Lbd
            r8 = r0
        Lb9:
            r8.c(r5)
            return r9
        Lbd:
            r9 = move-exception
            goto Lc2
        Lbf:
            r9 = move-exception
            goto Lc3
        Lc1:
            r9 = r8
        Lc2:
            r8 = r0
        Lc3:
            r8.c(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.vg0.b(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(ads_mobile_sdk.b71 r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.lg0
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.lg0 r0 = (ads_mobile_sdk.lg0) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.lg0 r0 = new ads_mobile_sdk.lg0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.d
            int r1 = r0.f
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L45
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            java.lang.Object r6 = r0.a
            yc2 r6 = (defpackage.yc2) r6
            defpackage.wx4.L(r8)     // Catch: java.lang.Throwable -> L2f
            goto L69
        L2f:
            r7 = move-exception
            goto L6f
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r4
        L37:
            yc2 r6 = r0.c
            ads_mobile_sdk.b71 r7 = r0.b
            java.lang.Object r1 = r0.a
            ads_mobile_sdk.vg0 r1 = (ads_mobile_sdk.vg0) r1
            defpackage.wx4.L(r8)
            r8 = r6
            r6 = r1
            goto L59
        L45:
            defpackage.wx4.L(r8)
            yc2 r8 = r6.a
            r0.a = r6
            r0.b = r7
            r0.c = r8
            r0.f = r3
            java.lang.Object r1 = r8.b(r0)
            if (r1 != r5) goto L59
            goto L67
        L59:
            r0.a = r8     // Catch: java.lang.Throwable -> L71
            r0.b = r4     // Catch: java.lang.Throwable -> L71
            r0.c = r4     // Catch: java.lang.Throwable -> L71
            r0.f = r2     // Catch: java.lang.Throwable -> L71
            java.lang.Object r6 = r6.b(r7, r0)     // Catch: java.lang.Throwable -> L71
            if (r6 != r5) goto L68
        L67:
            return r5
        L68:
            r6 = r8
        L69:
            y44 r7 = defpackage.y44.a     // Catch: java.lang.Throwable -> L2f
            r6.c(r4)
            return r7
        L6f:
            r8 = r6
            goto L73
        L71:
            r6 = move-exception
            r7 = r6
        L73:
            r8.c(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.vg0.c(ads_mobile_sdk.b71, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ads_mobile_sdk.qg0
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.qg0 r0 = (ads_mobile_sdk.qg0) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            ads_mobile_sdk.qg0 r0 = new ads_mobile_sdk.qg0
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.a
            int r1 = r0.c
            r2 = 1
            if (r1 == 0) goto L2c
            if (r1 != r2) goto L25
            defpackage.wx4.L(r5)
            goto L3a
        L25:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L2c:
            defpackage.wx4.L(r5)
            r0.c = r2
            java.lang.Object r5 = r4.b(r0)
            lf0 r4 = defpackage.lf0.a
            if (r5 != r4) goto L3a
            return r4
        L3a:
            ev4 r5 = (defpackage.ev4) r5
            y44 r4 = defpackage.y44.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.vg0.d(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ads_mobile_sdk.pg0
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.pg0 r0 = (ads_mobile_sdk.pg0) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.pg0 r0 = new ads_mobile_sdk.pg0
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r4 = r0.b
            ads_mobile_sdk.vg0 r0 = r0.a
            defpackage.wx4.L(r5)
            r5 = r4
            r4 = r0
            goto L46
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L32:
            defpackage.wx4.L(r5)
            yc2 r5 = r4.a
            r0.a = r4
            r0.b = r5
            r0.e = r2
            java.lang.Object r0 = r5.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            ads_mobile_sdk.b71 r4 = r4.b     // Catch: java.lang.Throwable -> L55
            if (r4 == 0) goto L57
            ads_mobile_sdk.bs0 r4 = r4.a     // Catch: java.lang.Throwable -> L55
            java.util.concurrent.atomic.AtomicBoolean r4 = r4.j     // Catch: java.lang.Throwable -> L55
            boolean r4 = r4.get()     // Catch: java.lang.Throwable -> L55
            if (r4 != 0) goto L57
            goto L58
        L55:
            r4 = move-exception
            goto L60
        L57:
            r2 = 0
        L58:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L55
            r5.c(r3)
            return r4
        L60:
            r5.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.vg0.c(ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        if (r6.a(r7, r0) == r5) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(ads_mobile_sdk.b71 r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.kg0
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.kg0 r0 = (ads_mobile_sdk.kg0) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.kg0 r0 = new ads_mobile_sdk.kg0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.c
            int r1 = r0.e
            r2 = 0
            r3 = 2
            r4 = 1
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L39
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.wx4.L(r8)
            goto L5c
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r2
        L31:
            ads_mobile_sdk.b71 r7 = r0.b
            ads_mobile_sdk.vg0 r6 = r0.a
            defpackage.wx4.L(r8)
            goto L4f
        L39:
            defpackage.wx4.L(r8)
            ads_mobile_sdk.b71 r8 = r6.b
            r6.b = r7
            if (r8 == 0) goto L4f
            r0.a = r6
            r0.b = r7
            r0.e = r4
            java.lang.Object r8 = r8.c(r0)
            if (r8 != r5) goto L4f
            goto L5b
        L4f:
            r0.a = r2
            r0.b = r2
            r0.e = r3
            java.lang.Object r6 = r6.a(r7, r0)
            if (r6 != r5) goto L5c
        L5b:
            return r5
        L5c:
            y44 r6 = defpackage.y44.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.vg0.b(ads_mobile_sdk.b71, ee0):java.lang.Object");
    }

    @Override // defpackage.oi4
    public final Object a(String str, String str2, defpackage.ee0 ee0Var) {
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        return a(new mg0(str, str2, uuidRandomUUID, null), ee0Var);
    }

    @Override // defpackage.oi4
    public final Object a(defpackage.fq1 fq1Var, String str, defpackage.ee0 ee0Var) throws Throwable {
        Object objA = a(new ng0(fq1Var, str, null), ee0Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0098 A[PHI: r10
      0x0098: PHI (r10v7 ads_mobile_sdk.b71) = (r10v6 ads_mobile_sdk.b71), (r10v12 ads_mobile_sdk.b71) binds: [B:37:0x0095, B:20:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.ng0 r11, defpackage.ee0 r12) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r12 instanceof ads_mobile_sdk.tg0
            if (r0 == 0) goto L13
            r0 = r12
            ads_mobile_sdk.tg0 r0 = (ads_mobile_sdk.tg0) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.tg0 r0 = new ads_mobile_sdk.tg0
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.c
            int r1 = r0.e
            y44 r2 = defpackage.y44.a
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            lf0 r9 = defpackage.lf0.a
            if (r1 == 0) goto L60
            if (r1 == r7) goto L57
            if (r1 == r6) goto L4d
            if (r1 == r5) goto L45
            if (r1 == r4) goto L41
            if (r1 == r3) goto L38
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r10)
            return r8
        L38:
            java.lang.Object r10 = r0.a
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            defpackage.wx4.L(r12)
            goto Lc1
        L41:
            defpackage.wx4.L(r12)
            goto Laa
        L45:
            java.lang.Object r10 = r0.a
            ads_mobile_sdk.b71 r10 = (ads_mobile_sdk.b71) r10
            defpackage.wx4.L(r12)     // Catch: java.lang.Throwable -> Lab
            goto L98
        L4d:
            ads_mobile_sdk.b71 r10 = r0.b
            java.lang.Object r11 = r0.a
            e91 r11 = (defpackage.e91) r11
            defpackage.wx4.L(r12)     // Catch: java.lang.Throwable -> Lab
            goto L8b
        L57:
            java.lang.Object r10 = r0.a
            r11 = r10
            e91 r11 = (defpackage.e91) r11
            defpackage.wx4.L(r12)
            goto L6e
        L60:
            defpackage.wx4.L(r12)
            r0.a = r11
            r0.e = r7
            java.lang.Object r12 = r10.b(r0)
            if (r12 != r9) goto L6e
            goto Lbf
        L6e:
            ev4 r12 = (defpackage.ev4) r12
            boolean r10 = r12 instanceof ads_mobile_sdk.ip0
            if (r10 == 0) goto L75
            return r2
        L75:
            r12.getClass()
            ads_mobile_sdk.op0 r12 = (ads_mobile_sdk.op0) r12
            java.lang.Object r10 = r12.b
            ads_mobile_sdk.b71 r10 = (ads_mobile_sdk.b71) r10
            r0.a = r11     // Catch: java.lang.Throwable -> Lab
            r0.b = r10     // Catch: java.lang.Throwable -> Lab
            r0.e = r6     // Catch: java.lang.Throwable -> Lab
            java.lang.Object r12 = r10.d(r0)     // Catch: java.lang.Throwable -> Lab
            if (r12 != r9) goto L8b
            goto Lbf
        L8b:
            r0.a = r10     // Catch: java.lang.Throwable -> Lab
            r0.b = r8     // Catch: java.lang.Throwable -> Lab
            r0.e = r5     // Catch: java.lang.Throwable -> Lab
            java.lang.Object r11 = r11.invoke(r10, r0)     // Catch: java.lang.Throwable -> Lab
            if (r11 != r9) goto L98
            goto Lbf
        L98:
            cg2 r11 = defpackage.cg2.b
            ads_mobile_sdk.ug0 r12 = new ads_mobile_sdk.ug0
            r12.<init>(r10, r8)
            r0.a = r8
            r0.e = r4
            java.lang.Object r10 = defpackage.mk5.p0(r11, r12, r0)
            if (r10 != r9) goto Laa
            goto Lbf
        Laa:
            return r2
        Lab:
            r11 = move-exception
            cg2 r12 = defpackage.cg2.b
            ads_mobile_sdk.ug0 r1 = new ads_mobile_sdk.ug0
            r1.<init>(r10, r8)
            r0.a = r11
            r0.b = r8
            r0.e = r3
            java.lang.Object r10 = defpackage.mk5.p0(r12, r1, r0)
            if (r10 != r9) goto Lc0
        Lbf:
            return r9
        Lc0:
            r10 = r11
        Lc1:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.vg0.a(ads_mobile_sdk.ng0, ee0):java.lang.Object");
    }

    public Object a(b71 b71Var, defpackage.ee0 ee0Var) {
        return y44.a;
    }
}
