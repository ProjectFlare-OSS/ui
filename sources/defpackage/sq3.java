package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sq3 extends dv3 implements f91 {
    public int t;
    public /* synthetic */ j31 u;
    public /* synthetic */ int v;
    public final /* synthetic */ tq3 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq3(tq3 tq3Var, ee0 ee0Var) {
        super(3, ee0Var);
        this.w = tq3Var;
    }

    @Override // defpackage.f91
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        sq3 sq3Var = new sq3(this.w, (ee0) obj3);
        sq3Var.u = (j31) obj;
        sq3Var.v = iIntValue;
        return sq3Var.invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r0.emit(defpackage.kk3.a, r8) == r7) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007b, code lost:
    
        if (r0.emit(defpackage.kk3.c, r8) != r7) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061 A[PHI: r0
      0x0061: PHI (r0v3 j31) = (r0v2 j31), (r0v6 j31) binds: [B:25:0x005e, B:13:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071 A[PHI: r0
      0x0071: PHI (r0v4 j31) = (r0v3 j31), (r0v7 j31) binds: [B:28:0x006e, B:12:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            int r0 = r8.t
            r1 = 0
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            lf0 r7 = defpackage.lf0.a
            if (r0 == 0) goto L33
            if (r0 == r6) goto L2f
            if (r0 == r5) goto L29
            if (r0 == r4) goto L23
            if (r0 == r3) goto L1d
            if (r0 != r2) goto L17
            goto L2f
        L17:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r1
        L1d:
            j31 r0 = r8.u
            defpackage.wx4.L(r9)
            goto L71
        L23:
            j31 r0 = r8.u
            defpackage.wx4.L(r9)
            goto L61
        L29:
            j31 r0 = r8.u
            defpackage.wx4.L(r9)
            goto L54
        L2f:
            defpackage.wx4.L(r9)
            goto L7e
        L33:
            defpackage.wx4.L(r9)
            j31 r0 = r8.u
            int r9 = r8.v
            if (r9 <= 0) goto L47
            r8.t = r6
            kk3 r9 = defpackage.kk3.a
            java.lang.Object r8 = r0.emit(r9, r8)
            if (r8 != r7) goto L7e
            goto L7d
        L47:
            r8.u = r0
            r8.t = r5
            r5 = 0
            java.lang.Object r9 = defpackage.rx.s(r5, r8)
            if (r9 != r7) goto L54
            goto L7d
        L54:
            r8.u = r0
            r8.t = r4
            kk3 r9 = defpackage.kk3.b
            java.lang.Object r9 = r0.emit(r9, r8)
            if (r9 != r7) goto L61
            goto L7d
        L61:
            r8.u = r0
            r8.t = r3
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.Object r9 = defpackage.rx.s(r3, r8)
            if (r9 != r7) goto L71
            goto L7d
        L71:
            r8.u = r1
            r8.t = r2
            kk3 r9 = defpackage.kk3.c
            java.lang.Object r8 = r0.emit(r9, r8)
            if (r8 != r7) goto L7e
        L7d:
            return r7
        L7e:
            y44 r8 = defpackage.y44.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sq3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
