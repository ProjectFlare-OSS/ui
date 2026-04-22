package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tq2 implements s14, c13 {
    public final e91 a;
    public final lb3 b;
    public final AtomicInteger c;
    public r14 d;

    public tq2(e91 e91Var, lb3 lb3Var) {
        lb3Var.getClass();
        this.a = e91Var;
        this.b = lb3Var;
        this.c = new AtomicInteger(0);
    }

    @Override // defpackage.s14
    public final Object a(r14 r14Var, e91 e91Var, dv3 dv3Var) {
        return this.a.invoke(new sq2(this, r14Var, e91Var, null), dv3Var);
    }

    @Override // defpackage.s14
    public final Boolean b(ee0 ee0Var) {
        return Boolean.valueOf(this.d != null || this.b.I());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.au2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.String r7, defpackage.q81 r8, defpackage.ge0 r9) throws java.lang.Exception {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.qq2
            if (r0 == 0) goto L13
            r0 = r9
            qq2 r0 = (defpackage.qq2) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            qq2 r0 = new qq2
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L3c
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.wx4.L(r9)
            return r9
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r4
        L31:
            q81 r7 = r0.u
            r8 = r7
            q81 r8 = (defpackage.q81) r8
            java.lang.String r7 = r0.t
            defpackage.wx4.L(r9)
            goto L4f
        L3c:
            defpackage.wx4.L(r9)
            r0.t = r7
            r9 = r8
            q81 r9 = (defpackage.q81) r9
            r0.u = r9
            r0.x = r3
            java.lang.Boolean r9 = r6.b(r0)
            if (r9 != r5) goto L4f
            goto L6a
        L4f:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L6c
            rq2 r9 = new rq2
            r9.<init>(r6, r7, r8, r4)
            r0.t = r4
            r0.u = r4
            r0.x = r2
            e91 r6 = r6.a
            java.lang.Object r6 = r6.invoke(r9, r0)
            if (r6 != r5) goto L6b
        L6a:
            return r5
        L6b:
            return r6
        L6c:
            lb3 r6 = r6.b
            rb3 r6 = r6.R(r7)
            java.lang.Object r7 = r8.invoke(r6)     // Catch: java.lang.Throwable -> L7a
            defpackage.rj2.k(r6, r4)
            return r7
        L7a:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> L7c
        L7c:
            r8 = move-exception
            defpackage.rj2.k(r6, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq2.c(java.lang.String, q81, ge0):java.lang.Object");
    }

    @Override // defpackage.c13
    public final lb3 d() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.r14 r8, defpackage.e91 r9, defpackage.ge0 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.pq2
            if (r0 == 0) goto L13
            r0 = r10
            pq2 r0 = (defpackage.pq2) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            pq2 r0 = new pq2
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.u
            int r1 = r0.w
            java.lang.String r2 = "ROLLBACK TRANSACTION"
            r3 = 0
            java.util.concurrent.atomic.AtomicInteger r4 = r7.c
            r5 = 1
            lb3 r6 = r7.b
            if (r1 == 0) goto L36
            if (r1 != r5) goto L30
            int r5 = r0.t
            defpackage.wx4.L(r10)     // Catch: java.lang.Throwable -> L2e
            goto L74
        L2e:
            r8 = move-exception
            goto L88
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r3
        L36:
            defpackage.wx4.L(r10)
            int r10 = r8.ordinal()
            if (r10 == 0) goto L54
            if (r10 == r5) goto L4e
            r1 = 2
            if (r10 != r1) goto L4a
            java.lang.String r10 = "BEGIN EXCLUSIVE TRANSACTION"
            defpackage.sg0.v(r6, r10)
            goto L59
        L4a:
            defpackage.ki4.a()
            return r3
        L4e:
            java.lang.String r10 = "BEGIN IMMEDIATE TRANSACTION"
            defpackage.sg0.v(r6, r10)
            goto L59
        L54:
            java.lang.String r10 = "BEGIN DEFERRED TRANSACTION"
            defpackage.sg0.v(r6, r10)
        L59:
            int r10 = r4.incrementAndGet()
            if (r10 <= 0) goto L61
            r7.d = r8
        L61:
            oq2 r8 = new oq2     // Catch: java.lang.Throwable -> L2e
            r10 = 0
            r8.<init>(r10, r7)     // Catch: java.lang.Throwable -> L2e
            r0.t = r5     // Catch: java.lang.Throwable -> L2e
            r0.w = r5     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r10 = r9.invoke(r8, r0)     // Catch: java.lang.Throwable -> L2e
            lf0 r8 = defpackage.lf0.a
            if (r10 != r8) goto L74
            return r8
        L74:
            int r8 = r4.decrementAndGet()
            if (r8 != 0) goto L7c
            r7.d = r3
        L7c:
            if (r5 == 0) goto L84
            java.lang.String r7 = "END TRANSACTION"
            defpackage.sg0.v(r6, r7)
            return r10
        L84:
            defpackage.sg0.v(r6, r2)
            return r10
        L88:
            throw r8     // Catch: java.lang.Throwable -> L89
        L89:
            r9 = move-exception
            int r10 = r4.decrementAndGet()     // Catch: android.database.SQLException -> L93
            if (r10 != 0) goto L95
            r7.d = r3     // Catch: android.database.SQLException -> L93
            goto L95
        L93:
            r7 = move-exception
            goto L99
        L95:
            defpackage.sg0.v(r6, r2)     // Catch: android.database.SQLException -> L93
            goto L9c
        L99:
            defpackage.sg0.f(r8, r7)
        L9c:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq2.e(r14, e91, ge0):java.lang.Object");
    }
}
