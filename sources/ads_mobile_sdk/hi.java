package ads_mobile_sdk;

import defpackage.kk4;
import defpackage.tu4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hi {
    public final ki2 a;
    public final qa3 b;
    public final fw c;
    public final kk4 d;
    public final cm0 e;
    public final tu4 f;

    public hi(ki2 ki2Var, qa3 qa3Var, fw fwVar, kk4 kk4Var, cm0 cm0Var, tu4 tu4Var) {
        ki2Var.getClass();
        qa3Var.getClass();
        fwVar.getClass();
        kk4Var.getClass();
        cm0Var.getClass();
        tu4Var.getClass();
        this.a = ki2Var;
        this.b = qa3Var;
        this.c = fwVar;
        this.d = kk4Var;
        this.e = cm0Var;
        this.f = tu4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0092 A[Catch: all -> 0x00a2, TryCatch #0 {all -> 0x00a2, blocks: (B:31:0x008b, B:33:0x0092, B:35:0x0099, B:37:0x009d, B:39:0x00a1, B:42:0x00a4, B:43:0x00a9, B:44:0x00aa, B:45:0x00b1, B:46:0x00b2, B:47:0x00b9, B:48:0x00ba), top: B:53:0x008b }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ba A[Catch: all -> 0x00a2, TRY_LEAVE, TryCatch #0 {all -> 0x00a2, blocks: (B:31:0x008b, B:33:0x0092, B:35:0x0099, B:37:0x009d, B:39:0x00a1, B:42:0x00a4, B:43:0x00a9, B:44:0x00aa, B:45:0x00b1, B:46:0x00b2, B:47:0x00b9, B:48:0x00ba), top: B:53:0x008b }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(android.net.Uri r10, defpackage.ee0 r11) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r11 instanceof ads_mobile_sdk.di
            if (r0 == 0) goto L13
            r0 = r11
            ads_mobile_sdk.di r0 = (ads_mobile_sdk.di) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.di r0 = new ads_mobile_sdk.di
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            ads_mobile_sdk.p23 r9 = r0.b
            ads_mobile_sdk.p23 r10 = r0.a
            defpackage.wx4.L(r11)     // Catch: java.lang.Throwable -> L2a
            goto L76
        L2a:
            r11 = move-exception
            goto L8b
        L2c:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r9)
            return r3
        L32:
            defpackage.wx4.L(r11)
            ads_mobile_sdk.iq0 r11 = ads_mobile_sdk.iq0.CUI_NAME_REGISTER_ATTRIBUTION_SOURCE
            java.util.WeakHashMap r1 = ads_mobile_sdk.c33.a
            cw0 r1 = defpackage.cw0.a
            ads_mobile_sdk.p23 r11 = ads_mobile_sdk.c33.a(r11, r1, r2)
            sj4 r1 = ads_mobile_sdk.dr0.f     // Catch: java.lang.Throwable -> L87
            ads_mobile_sdk.cm0 r4 = r9.e     // Catch: java.lang.Throwable -> L87
            r4.getClass()     // Catch: java.lang.Throwable -> L87
            java.lang.String r5 = "gads:source_registration_timeout_in_millis"
            int r6 = defpackage.es0.d     // Catch: java.lang.Throwable -> L87
            gs0 r6 = defpackage.gs0.MINUTES     // Catch: java.lang.Throwable -> L87
            long r6 = defpackage.as4.G(r2, r6)     // Catch: java.lang.Throwable -> L87
            es0 r8 = new es0     // Catch: java.lang.Throwable -> L87
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L87
            ads_mobile_sdk.pl r6 = ads_mobile_sdk.vl.j     // Catch: java.lang.Throwable -> L87
            java.lang.Object r4 = r4.a(r5, r8, r6)     // Catch: java.lang.Throwable -> L87
            es0 r4 = (defpackage.es0) r4     // Catch: java.lang.Throwable -> L87
            long r4 = r4.a     // Catch: java.lang.Throwable -> L87
            ads_mobile_sdk.ei r6 = new ads_mobile_sdk.ei     // Catch: java.lang.Throwable -> L87
            r6.<init>(r9, r10, r3)     // Catch: java.lang.Throwable -> L87
            r0.a = r11     // Catch: java.lang.Throwable -> L87
            r0.b = r11     // Catch: java.lang.Throwable -> L87
            r0.e = r2     // Catch: java.lang.Throwable -> L87
            java.lang.Object r9 = r1.a(r4, r6, r0)     // Catch: java.lang.Throwable -> L87
            lf0 r10 = defpackage.lf0.a
            if (r9 != r10) goto L73
            return r10
        L73:
            r10 = r11
            r11 = r9
            r9 = r10
        L76:
            ev4 r11 = (defpackage.ev4) r11     // Catch: java.lang.Throwable -> L2a
            boolean r0 = r11 instanceof ads_mobile_sdk.ip0     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L83
            r0 = r11
            ads_mobile_sdk.ip0 r0 = (ads_mobile_sdk.ip0) r0     // Catch: java.lang.Throwable -> L2a
            r1 = 0
            ads_mobile_sdk.r33.a(r0, r1)     // Catch: java.lang.Throwable -> L2a
        L83:
            defpackage.t83.g(r9, r3)
            return r11
        L87:
            r9 = move-exception
            r10 = r11
            r11 = r9
            r9 = r10
        L8b:
            r10.b(r11)     // Catch: java.lang.Throwable -> La2
            boolean r0 = r11 instanceof defpackage.gm4     // Catch: java.lang.Throwable -> La2
            if (r0 != 0) goto Lba
            r10.a(r11)     // Catch: java.lang.Throwable -> La2
            boolean r10 = r11 instanceof defpackage.i04     // Catch: java.lang.Throwable -> La2
            if (r10 != 0) goto Lb2
            boolean r10 = r11 instanceof java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> La2
            if (r10 != 0) goto Laa
            boolean r10 = r11 instanceof ads_mobile_sdk.tp0     // Catch: java.lang.Throwable -> La2
            if (r10 == 0) goto La4
            throw r11     // Catch: java.lang.Throwable -> La2
        La2:
            r10 = move-exception
            goto Lbb
        La4:
            ads_mobile_sdk.bp0 r10 = new ads_mobile_sdk.bp0     // Catch: java.lang.Throwable -> La2
            r10.<init>(r11)     // Catch: java.lang.Throwable -> La2
            throw r10     // Catch: java.lang.Throwable -> La2
        Laa:
            ads_mobile_sdk.vo0 r10 = new ads_mobile_sdk.vo0     // Catch: java.lang.Throwable -> La2
            java.util.concurrent.CancellationException r11 = (java.util.concurrent.CancellationException) r11     // Catch: java.lang.Throwable -> La2
            r10.<init>(r11)     // Catch: java.lang.Throwable -> La2
            throw r10     // Catch: java.lang.Throwable -> La2
        Lb2:
            ads_mobile_sdk.xq0 r10 = new ads_mobile_sdk.xq0     // Catch: java.lang.Throwable -> La2
            i04 r11 = (defpackage.i04) r11     // Catch: java.lang.Throwable -> La2
            r10.<init>(r11)     // Catch: java.lang.Throwable -> La2
            throw r10     // Catch: java.lang.Throwable -> La2
        Lba:
            throw r11     // Catch: java.lang.Throwable -> La2
        Lbb:
            throw r10     // Catch: java.lang.Throwable -> Lbc
        Lbc:
            r11 = move-exception
            defpackage.t83.g(r9, r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.hi.a(android.net.Uri, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(android.net.Uri r6, defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof ads_mobile_sdk.fi
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.fi r0 = (ads_mobile_sdk.fi) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.fi r0 = new ads_mobile_sdk.fi
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.b
            int r1 = r0.d
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            android.net.Uri r6 = r0.a
            defpackage.wx4.L(r7)
            goto L55
        L27:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            r5 = 0
            return r5
        L2e:
            defpackage.wx4.L(r7)
            ads_mobile_sdk.cm0 r7 = r5.e
            r7.getClass()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            ads_mobile_sdk.fl r3 = ads_mobile_sdk.vl.b
            java.lang.String r4 = "gads:attribution_reporting:enabled"
            java.lang.Object r7 = r7.a(r4, r1, r3)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L65
            r0.a = r6
            r0.d = r2
            java.lang.Object r7 = r5.a(r6, r0)
            lf0 r5 = defpackage.lf0.a
            if (r7 != r5) goto L55
            return r5
        L55:
            ev4 r7 = (defpackage.ev4) r7
            boolean r5 = r7 instanceof ads_mobile_sdk.op0
            if (r5 == 0) goto L62
            ads_mobile_sdk.op0 r7 = (ads_mobile_sdk.op0) r7
            java.lang.Object r5 = r7.b
            r6 = r5
            android.net.Uri r6 = (android.net.Uri) r6
        L62:
            r6.getClass()
        L65:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.hi.b(android.net.Uri, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(android.net.Uri r6, defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof ads_mobile_sdk.gi
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.gi r0 = (ads_mobile_sdk.gi) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.gi r0 = new ads_mobile_sdk.gi
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.c
            int r1 = r0.e
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L29
            android.net.Uri r6 = r0.b
            ads_mobile_sdk.hi r5 = r0.a
            defpackage.wx4.L(r7)
            goto L59
        L29:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            r5 = 0
            return r5
        L30:
            defpackage.wx4.L(r7)
            ads_mobile_sdk.cm0 r7 = r5.e
            r7.getClass()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            ads_mobile_sdk.fl r3 = ads_mobile_sdk.vl.b
            java.lang.String r4 = "gads:attribution_reporting:enabled"
            java.lang.Object r7 = r7.a(r4, r1, r3)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L9f
            r0.a = r5
            r0.b = r6
            r0.e = r2
            java.lang.Object r7 = r5.a(r6, r0)
            lf0 r0 = defpackage.lf0.a
            if (r7 != r0) goto L59
            return r0
        L59:
            ev4 r7 = (defpackage.ev4) r7
            boolean r0 = r7 instanceof ads_mobile_sdk.op0
            if (r0 == 0) goto L82
            ads_mobile_sdk.ki2 r5 = r5.a
            ads_mobile_sdk.op0 r7 = (ads_mobile_sdk.op0) r7
            java.lang.Object r6 = r7.b
            android.net.Uri r6 = (android.net.Uri) r6
            java.lang.String r6 = r6.toString()
            r6.getClass()
            java.net.URL r7 = new java.net.URL
            r7.<init>(r6)
            java.lang.String r6 = r7.toString()
            r6.getClass()
            android.net.Uri r6 = android.net.Uri.parse(r6)
            ads_mobile_sdk.ki2.a(r5, r6)
            goto Lbb
        L82:
            ads_mobile_sdk.ki2 r5 = r5.a
            java.lang.String r6 = r6.toString()
            r6.getClass()
            java.net.URL r7 = new java.net.URL
            r7.<init>(r6)
            java.lang.String r6 = r7.toString()
            r6.getClass()
            android.net.Uri r6 = android.net.Uri.parse(r6)
            ads_mobile_sdk.ki2.a(r5, r6)
            goto Lbb
        L9f:
            ads_mobile_sdk.ki2 r5 = r5.a
            java.lang.String r6 = r6.toString()
            r6.getClass()
            java.net.URL r7 = new java.net.URL
            r7.<init>(r6)
            java.lang.String r6 = r7.toString()
            r6.getClass()
            android.net.Uri r6 = android.net.Uri.parse(r6)
            ads_mobile_sdk.ki2.a(r5, r6)
        Lbb:
            y44 r5 = defpackage.y44.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.hi.c(android.net.Uri, ee0):java.lang.Object");
    }
}
