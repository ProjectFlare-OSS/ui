package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class aq0 implements j31 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ j31 b;
    public final /* synthetic */ v33 c;

    public aq0(bq0 bq0Var, v33 v33Var, j31 j31Var) {
        this.c = v33Var;
        this.b = j31Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // defpackage.j31
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r11, defpackage.ee0 r12) throws java.lang.Throwable {
        /*
            r10 = this;
            int r0 = r10.a
            y44 r1 = defpackage.y44.a
            j31 r2 = r10.b
            r3 = 0
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            lf0 r5 = defpackage.lf0.a
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = 1
            switch(r0) {
                case 0: goto L50;
                default: goto L11;
            }
        L11:
            boolean r0 = r12 instanceof defpackage.r31
            if (r0 == 0) goto L22
            r0 = r12
            r31 r0 = (defpackage.r31) r0
            int r8 = r0.w
            r9 = r8 & r6
            if (r9 == 0) goto L22
            int r8 = r8 - r6
            r0.w = r8
            goto L27
        L22:
            r31 r0 = new r31
            r0.<init>(r10, r12)
        L27:
            java.lang.Object r12 = r0.u
            int r6 = r0.w
            if (r6 == 0) goto L3c
            if (r6 != r7) goto L37
            aq0 r10 = r0.t
            defpackage.wx4.L(r12)     // Catch: java.lang.Throwable -> L35
            goto L4a
        L35:
            r11 = move-exception
            goto L4b
        L37:
            defpackage.xw.p(r4)
            r1 = r3
            goto L4a
        L3c:
            defpackage.wx4.L(r12)
            r0.t = r10     // Catch: java.lang.Throwable -> L35
            r0.w = r7     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r2.emit(r11, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r5) goto L4a
            r1 = r5
        L4a:
            return r1
        L4b:
            v33 r10 = r10.c
            r10.a = r11
            throw r11
        L50:
            boolean r0 = r12 instanceof defpackage.zp0
            if (r0 == 0) goto L61
            r0 = r12
            zp0 r0 = (defpackage.zp0) r0
            int r8 = r0.v
            r9 = r8 & r6
            if (r9 == 0) goto L61
            int r8 = r8 - r6
            r0.v = r8
            goto L66
        L61:
            zp0 r0 = new zp0
            r0.<init>(r10, r12)
        L66:
            java.lang.Object r12 = r0.t
            int r6 = r0.v
            if (r6 == 0) goto L77
            if (r6 != r7) goto L72
            defpackage.wx4.L(r12)
            goto L93
        L72:
            defpackage.xw.p(r4)
            r1 = r3
            goto L93
        L77:
            defpackage.wx4.L(r12)
            v33 r10 = r10.c
            java.lang.Object r12 = r10.a
            n9 r3 = defpackage.yi1.b
            if (r12 == r3) goto L88
            boolean r12 = defpackage.um1.d(r12, r11)
            if (r12 != 0) goto L93
        L88:
            r10.a = r11
            r0.v = r7
            java.lang.Object r10 = r2.emit(r11, r0)
            if (r10 != r5) goto L93
            r1 = r5
        L93:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aq0.emit(java.lang.Object, ee0):java.lang.Object");
    }

    public aq0(j31 j31Var, v33 v33Var) {
        this.b = j31Var;
        this.c = v33Var;
    }
}
