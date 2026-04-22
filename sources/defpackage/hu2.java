package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hu2 implements s14, c13 {
    public final uk5 a;
    public final wb0 b;
    public final boolean c;
    public final ql d;
    public volatile boolean e;

    public hu2(uk5 uk5Var, wb0 wb0Var, boolean z) {
        uk5Var.getClass();
        this.a = uk5Var;
        this.b = wb0Var;
        this.c = z;
        this.d = new ql();
    }

    @Override // defpackage.s14
    public final Object a(r14 r14Var, e91 e91Var, dv3 dv3Var) {
        if (this.e) {
            sg0.e0(21, "Connection is recycled");
            throw null;
        }
        jb0 jb0Var = (jb0) dv3Var.getContext().get(this.a);
        if (jb0Var != null && jb0Var.b == this) {
            return g(r14Var, e91Var, dv3Var);
        }
        sg0.e0(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    @Override // defpackage.s14
    public final Boolean b(ee0 ee0Var) {
        if (this.e) {
            sg0.e0(21, "Connection is recycled");
            throw null;
        }
        jb0 jb0Var = (jb0) ee0Var.getContext().get(this.a);
        if (jb0Var != null && jb0Var.b == this) {
            return Boolean.valueOf(!this.d.isEmpty() || this.b.a.I());
        }
        sg0.e0(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.au2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.String r7, defpackage.q81 r8, defpackage.ge0 r9) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.gu2
            if (r0 == 0) goto L13
            r0 = r9
            gu2 r0 = (defpackage.gu2) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            gu2 r0 = new gu2
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.w
            lf0 r1 = defpackage.lf0.a
            int r2 = r0.y
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L38
            if (r2 != r3) goto L32
            wb0 r7 = r0.v
            q81 r8 = r0.u
            q81 r8 = (defpackage.q81) r8
            java.lang.String r0 = r0.t
            defpackage.wx4.L(r9)
            r9 = r7
            r7 = r0
            goto L69
        L32:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r4
        L38:
            defpackage.wx4.L(r9)
            boolean r9 = r6.e
            r2 = 21
            if (r9 != 0) goto L92
            ye0 r9 = r0.getContext()
            uk5 r5 = r6.a
            we0 r9 = r9.get(r5)
            jb0 r9 = (defpackage.jb0) r9
            if (r9 == 0) goto L8c
            hu2 r9 = r9.b
            if (r9 != r6) goto L8c
            wb0 r9 = r6.b
            r0.t = r7
            r2 = r8
            q81 r2 = (defpackage.q81) r2
            r0.u = r2
            r0.v = r9
            r0.y = r3
            yc2 r2 = r9.b
            java.lang.Object r0 = r2.b(r0)
            if (r0 != r1) goto L69
            return r1
        L69:
            bu2 r0 = new bu2     // Catch: java.lang.Throwable -> L7f
            wb0 r1 = r6.b     // Catch: java.lang.Throwable -> L7f
            rb3 r7 = r1.R(r7)     // Catch: java.lang.Throwable -> L7f
            r0.<init>(r6, r7)     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r6 = r8.invoke(r0)     // Catch: java.lang.Throwable -> L81
            defpackage.rj2.k(r0, r4)     // Catch: java.lang.Throwable -> L7f
            r9.c(r4)
            return r6
        L7f:
            r6 = move-exception
            goto L88
        L81:
            r6 = move-exception
            throw r6     // Catch: java.lang.Throwable -> L83
        L83:
            r7 = move-exception
            defpackage.rj2.k(r0, r6)     // Catch: java.lang.Throwable -> L7f
            throw r7     // Catch: java.lang.Throwable -> L7f
        L88:
            r9.c(r4)
            throw r6
        L8c:
            java.lang.String r6 = "Attempted to use connection on a different coroutine"
            defpackage.sg0.e0(r2, r6)
            throw r4
        L92:
            java.lang.String r6 = "Connection is recycled"
            defpackage.sg0.e0(r2, r6)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hu2.c(java.lang.String, q81, ge0):java.lang.Object");
    }

    @Override // defpackage.c13
    public final lb3 d() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.r14 r7, defpackage.ge0 r8) throws java.lang.Throwable {
        /*
            r6 = this;
            ql r0 = r6.d
            java.lang.String r1 = "SAVEPOINT '"
            boolean r2 = r8 instanceof defpackage.du2
            if (r2 == 0) goto L17
            r2 = r8
            du2 r2 = (defpackage.du2) r2
            int r3 = r2.x
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.x = r3
            goto L1c
        L17:
            du2 r2 = new du2
            r2.<init>(r6, r8)
        L1c:
            java.lang.Object r8 = r2.v
            int r3 = r2.x
            r4 = 1
            wb0 r6 = r6.b
            r5 = 0
            if (r3 == 0) goto L38
            if (r3 != r4) goto L32
            wb0 r7 = r2.u
            r14 r2 = r2.t
            defpackage.wx4.L(r8)
            r8 = r7
            r7 = r2
            goto L4d
        L32:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r5
        L38:
            defpackage.wx4.L(r8)
            r2.t = r7
            r2.u = r6
            r2.x = r4
            yc2 r8 = r6.b
            java.lang.Object r8 = r8.b(r2)
            lf0 r2 = defpackage.lf0.a
            if (r8 != r2) goto L4c
            return r2
        L4c:
            r8 = r6
        L4d:
            int r2 = r0.c     // Catch: java.lang.Throwable -> L66
            boolean r3 = r0.isEmpty()     // Catch: java.lang.Throwable -> L66
            if (r3 == 0) goto L7a
            int r7 = r7.ordinal()     // Catch: java.lang.Throwable -> L66
            if (r7 == 0) goto L74
            if (r7 == r4) goto L6e
            r1 = 2
            if (r7 != r1) goto L68
            java.lang.String r7 = "BEGIN EXCLUSIVE TRANSACTION"
            defpackage.sg0.v(r6, r7)     // Catch: java.lang.Throwable -> L66
            goto L8e
        L66:
            r6 = move-exception
            goto L9c
        L68:
            x70 r6 = new x70     // Catch: java.lang.Throwable -> L66
            r6.<init>()     // Catch: java.lang.Throwable -> L66
            throw r6     // Catch: java.lang.Throwable -> L66
        L6e:
            java.lang.String r7 = "BEGIN IMMEDIATE TRANSACTION"
            defpackage.sg0.v(r6, r7)     // Catch: java.lang.Throwable -> L66
            goto L8e
        L74:
            java.lang.String r7 = "BEGIN DEFERRED TRANSACTION"
            defpackage.sg0.v(r6, r7)     // Catch: java.lang.Throwable -> L66
            goto L8e
        L7a:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L66
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L66
            r7.append(r2)     // Catch: java.lang.Throwable -> L66
            r1 = 39
            r7.append(r1)     // Catch: java.lang.Throwable -> L66
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L66
            defpackage.sg0.v(r6, r7)     // Catch: java.lang.Throwable -> L66
        L8e:
            cu2 r6 = new cu2     // Catch: java.lang.Throwable -> L66
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L66
            r0.addLast(r6)     // Catch: java.lang.Throwable -> L66
            y44 r6 = defpackage.y44.a     // Catch: java.lang.Throwable -> L66
            r8.c(r5)
            return r6
        L9c:
            r8.c(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hu2.e(r14, ge0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(boolean r8, defpackage.ge0 r9) throws java.lang.Throwable {
        /*
            r7 = this;
            ql r0 = r7.d
            java.lang.String r1 = "ROLLBACK TRANSACTION TO SAVEPOINT '"
            java.lang.String r2 = "RELEASE SAVEPOINT '"
            boolean r3 = r9 instanceof defpackage.eu2
            if (r3 == 0) goto L19
            r3 = r9
            eu2 r3 = (defpackage.eu2) r3
            int r4 = r3.x
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.x = r4
            goto L1e
        L19:
            eu2 r3 = new eu2
            r3.<init>(r7, r9)
        L1e:
            java.lang.Object r9 = r3.v
            int r4 = r3.x
            r5 = 1
            wb0 r7 = r7.b
            r6 = 0
            if (r4 == 0) goto L38
            if (r4 != r5) goto L32
            boolean r8 = r3.t
            wb0 r3 = r3.u
            defpackage.wx4.L(r9)
            goto L4d
        L32:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r6
        L38:
            defpackage.wx4.L(r9)
            r3.u = r7
            r3.t = r8
            r3.x = r5
            yc2 r9 = r7.b
            java.lang.Object r9 = r9.b(r3)
            lf0 r3 = defpackage.lf0.a
            if (r9 != r3) goto L4c
            return r3
        L4c:
            r3 = r7
        L4d:
            boolean r9 = r0.isEmpty()     // Catch: java.lang.Throwable -> L6c
            if (r9 != 0) goto La9
            java.lang.Object r9 = defpackage.q50.H(r0)     // Catch: java.lang.Throwable -> L6c
            cu2 r9 = (defpackage.cu2) r9     // Catch: java.lang.Throwable -> L6c
            r4 = 39
            if (r8 == 0) goto L83
            r9.getClass()     // Catch: java.lang.Throwable -> L6c
            boolean r8 = r0.isEmpty()     // Catch: java.lang.Throwable -> L6c
            if (r8 == 0) goto L6e
            java.lang.String r8 = "END TRANSACTION"
            defpackage.sg0.v(r7, r8)     // Catch: java.lang.Throwable -> L6c
            goto La3
        L6c:
            r7 = move-exception
            goto Lb1
        L6e:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6c
            r8.<init>(r2)     // Catch: java.lang.Throwable -> L6c
            int r9 = r9.a     // Catch: java.lang.Throwable -> L6c
            r8.append(r9)     // Catch: java.lang.Throwable -> L6c
            r8.append(r4)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L6c
            defpackage.sg0.v(r7, r8)     // Catch: java.lang.Throwable -> L6c
            goto La3
        L83:
            boolean r8 = r0.isEmpty()     // Catch: java.lang.Throwable -> L6c
            if (r8 == 0) goto L8f
            java.lang.String r8 = "ROLLBACK TRANSACTION"
            defpackage.sg0.v(r7, r8)     // Catch: java.lang.Throwable -> L6c
            goto La3
        L8f:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6c
            r8.<init>(r1)     // Catch: java.lang.Throwable -> L6c
            int r9 = r9.a     // Catch: java.lang.Throwable -> L6c
            r8.append(r9)     // Catch: java.lang.Throwable -> L6c
            r8.append(r4)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L6c
            defpackage.sg0.v(r7, r8)     // Catch: java.lang.Throwable -> L6c
        La3:
            y44 r7 = defpackage.y44.a     // Catch: java.lang.Throwable -> L6c
            r3.c(r6)
            return r7
        La9:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L6c
            java.lang.String r8 = "Not in a transaction"
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L6c
            throw r7     // Catch: java.lang.Throwable -> L6c
        Lb1:
            r3.c(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hu2.f(boolean, ge0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.r14 r11, defpackage.e91 r12, defpackage.ge0 r13) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r13 instanceof defpackage.fu2
            if (r0 == 0) goto L13
            r0 = r13
            fu2 r0 = (defpackage.fu2) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            fu2 r0 = new fu2
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.w
            int r1 = r0.y
            r2 = 0
            r3 = 0
            r4 = 5
            r5 = 3
            r6 = 2
            r7 = 1
            lf0 r8 = defpackage.lf0.a
            if (r1 == 0) goto L5c
            if (r1 == r7) goto L53
            if (r1 == r6) goto L4b
            if (r1 == r5) goto L45
            r10 = 4
            if (r1 == r10) goto L45
            if (r1 == r4) goto L37
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r10)
            return r2
        L37:
            java.lang.Throwable r10 = r0.u
            java.lang.Object r11 = r0.t
            java.lang.Throwable r11 = (java.lang.Throwable) r11
            defpackage.wx4.L(r13)     // Catch: android.database.SQLException -> L42
            goto Laa
        L42:
            r12 = move-exception
            goto La5
        L45:
            java.lang.Object r10 = r0.t
            defpackage.wx4.L(r13)
            return r10
        L4b:
            int r11 = r0.v
            defpackage.wx4.L(r13)     // Catch: java.lang.Throwable -> L51
            goto L81
        L51:
            r11 = move-exception
            goto L90
        L53:
            java.lang.Object r11 = r0.t
            r12 = r11
            e91 r12 = (defpackage.e91) r12
            defpackage.wx4.L(r13)
            goto L6e
        L5c:
            defpackage.wx4.L(r13)
            if (r11 != 0) goto L63
            r14 r11 = defpackage.r14.a
        L63:
            r0.t = r12
            r0.y = r7
            java.lang.Object r11 = r10.e(r11, r0)
            if (r11 != r8) goto L6e
            goto L9e
        L6e:
            oq2 r11 = new oq2     // Catch: java.lang.Throwable -> L51
            r11.<init>(r7, r10)     // Catch: java.lang.Throwable -> L51
            r0.t = r2     // Catch: java.lang.Throwable -> L51
            r0.v = r7     // Catch: java.lang.Throwable -> L51
            r0.y = r6     // Catch: java.lang.Throwable -> L51
            java.lang.Object r13 = r12.invoke(r11, r0)     // Catch: java.lang.Throwable -> L51
            if (r13 != r8) goto L80
            goto L9e
        L80:
            r11 = r7
        L81:
            if (r11 == 0) goto L84
            r3 = r7
        L84:
            r0.t = r13
            r0.y = r5
            java.lang.Object r10 = r10.f(r3, r0)
            if (r10 != r8) goto L8f
            goto L9e
        L8f:
            return r13
        L90:
            throw r11     // Catch: java.lang.Throwable -> L91
        L91:
            r12 = move-exception
            r0.t = r11     // Catch: android.database.SQLException -> La1
            r0.u = r12     // Catch: android.database.SQLException -> La1
            r0.y = r4     // Catch: android.database.SQLException -> La1
            java.lang.Object r10 = r10.f(r3, r0)     // Catch: android.database.SQLException -> La1
            if (r10 != r8) goto L9f
        L9e:
            return r8
        L9f:
            r10 = r12
            goto Laa
        La1:
            r10 = move-exception
            r9 = r12
            r12 = r10
            r10 = r9
        La5:
            if (r11 == 0) goto Lab
            defpackage.sg0.f(r11, r12)
        Laa:
            throw r10
        Lab:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hu2.g(r14, e91, ge0):java.lang.Object");
    }
}
