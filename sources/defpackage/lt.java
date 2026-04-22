package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lt extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public int u;
    public final /* synthetic */ st v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lt(st stVar, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.v = stVar;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        st stVar = this.v;
        switch (i) {
            case 0:
                return new lt(stVar, ee0Var, 0);
            case 1:
                return new lt(stVar, ee0Var, 1);
            default:
                return new lt(stVar, ee0Var, 2);
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        int i = this.t;
        y44 y44Var = y44.a;
        kf0 kf0Var = (kf0) obj;
        ee0 ee0Var = (ee0) obj2;
        switch (i) {
        }
        return ((lt) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0072, code lost:
    
        if (r1.j(r8) == r4) goto L36;
     */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            int r0 = r8.t
            st r1 = r8.v
            r2 = 0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            lf0 r4 = defpackage.lf0.a
            r5 = 1
            y44 r6 = defpackage.y44.a
            switch(r0) {
                case 0: goto L4b;
                case 1: goto L2e;
                default: goto Lf;
            }
        Lf:
            int r0 = r8.u
            if (r0 == 0) goto L1e
            if (r0 != r5) goto L1a
            defpackage.wx4.L(r9)
        L18:
            r2 = r6
            goto L2d
        L1a:
            defpackage.xw.p(r3)
            goto L2d
        L1e:
            defpackage.wx4.L(r9)
            zq3 r9 = r1.k
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r8.u = r5
            r9.emit(r0, r8)
            if (r6 != r4) goto L18
            r2 = r4
        L2d:
            return r2
        L2e:
            int r0 = r8.u
            if (r0 == 0) goto L3c
            if (r0 != r5) goto L38
            defpackage.wx4.L(r9)
            goto L49
        L38:
            defpackage.xw.p(r3)
            goto L4a
        L3c:
            defpackage.wx4.L(r9)
            r8.u = r5
            java.lang.Object r8 = r1.j(r8)
            if (r8 != r4) goto L49
            r2 = r4
            goto L4a
        L49:
            r2 = r6
        L4a:
            return r2
        L4b:
            int r0 = r8.u
            r7 = 2
            if (r0 == 0) goto L60
            if (r0 == r5) goto L5c
            if (r0 != r7) goto L58
            defpackage.wx4.L(r9)
            goto L76
        L58:
            defpackage.xw.p(r3)
            goto L77
        L5c:
            defpackage.wx4.L(r9)
            goto L6c
        L60:
            defpackage.wx4.L(r9)
            r8.u = r5
            java.lang.Object r9 = defpackage.st.f(r1, r8)
            if (r9 != r4) goto L6c
            goto L74
        L6c:
            r8.u = r7
            java.lang.Object r8 = r1.j(r8)
            if (r8 != r4) goto L76
        L74:
            r2 = r4
            goto L77
        L76:
            r2 = r6
        L77:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lt.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
