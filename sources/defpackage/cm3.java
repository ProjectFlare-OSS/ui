package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cm3 implements fm1 {
    public final ad2 a = ll0.a();
    public final ye2 b = new ye2(6);
    public final kt c = new kt(4, new lf(2, null, 1));

    public cm3(String str) {
    }

    @Override // defpackage.fm1
    public final Object a(ge0 ge0Var) {
        return new Integer(((AtomicInteger) this.b.b).get());
    }

    @Override // defpackage.fm1
    public final Object b(fl0 fl0Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r8 == r5) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0, types: [cm3] */
    /* JADX WARN: Type inference failed for: r6v1, types: [yc2] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4, types: [yc2] */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // defpackage.fm1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.q81 r7, defpackage.ge0 r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.am3
            if (r0 == 0) goto L13
            r0 = r8
            am3 r0 = (defpackage.am3) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            am3 r0 = new am3
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L41
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            java.lang.Object r6 = r0.t
            yc2 r6 = (defpackage.yc2) r6
            defpackage.wx4.L(r8)     // Catch: java.lang.Throwable -> L2f
            goto L60
        L2f:
            r7 = move-exception
            goto L64
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r4
        L37:
            ad2 r6 = r0.u
            java.lang.Object r7 = r0.t
            q81 r7 = (defpackage.q81) r7
            defpackage.wx4.L(r8)
            goto L53
        L41:
            defpackage.wx4.L(r8)
            r0.t = r7
            ad2 r6 = r6.a
            r0.u = r6
            r0.x = r3
            java.lang.Object r8 = r6.b(r0)
            if (r8 != r5) goto L53
            goto L5f
        L53:
            r0.t = r6     // Catch: java.lang.Throwable -> L2f
            r0.u = r4     // Catch: java.lang.Throwable -> L2f
            r0.x = r2     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = r7.invoke(r0)     // Catch: java.lang.Throwable -> L2f
            if (r8 != r5) goto L60
        L5f:
            return r5
        L60:
            r6.c(r4)
            return r8
        L64:
            r6.c(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm3.c(q81, ge0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fm1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.e91 r6, defpackage.ge0 r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.bm3
            if (r0 == 0) goto L13
            r0 = r7
            bm3 r0 = (defpackage.bm3) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            bm3 r0 = new bm3
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.v
            int r1 = r0.x
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            boolean r5 = r0.u
            ad2 r6 = r0.t
            defpackage.wx4.L(r7)     // Catch: java.lang.Throwable -> L2a
            goto L52
        L2a:
            r7 = move-exception
            goto L5d
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r3
        L32:
            defpackage.wx4.L(r7)
            ad2 r5 = r5.a
            boolean r7 = r5.f()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r7)     // Catch: java.lang.Throwable -> L58
            r0.t = r5     // Catch: java.lang.Throwable -> L58
            r0.u = r7     // Catch: java.lang.Throwable -> L58
            r0.x = r2     // Catch: java.lang.Throwable -> L58
            java.lang.Object r6 = r6.invoke(r1, r0)     // Catch: java.lang.Throwable -> L58
            lf0 r0 = defpackage.lf0.a
            if (r6 != r0) goto L4e
            return r0
        L4e:
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
        L52:
            if (r5 == 0) goto L57
            r6.c(r3)
        L57:
            return r7
        L58:
            r6 = move-exception
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
        L5d:
            if (r5 == 0) goto L62
            r6.c(r3)
        L62:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm3.d(e91, ge0):java.lang.Object");
    }

    @Override // defpackage.fm1
    public final i31 e() {
        return this.c;
    }
}
