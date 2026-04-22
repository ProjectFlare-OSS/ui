package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bl0 extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public int u;
    public /* synthetic */ boolean v;
    public final /* synthetic */ gl0 w;
    public final /* synthetic */ int x;
    public Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bl0(gl0 gl0Var, int i, ee0 ee0Var, int i2) {
        super(2, ee0Var);
        this.t = i2;
        this.w = gl0Var;
        this.x = i;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        int i2 = this.x;
        gl0 gl0Var = this.w;
        switch (i) {
            case 0:
                bl0 bl0Var = new bl0(gl0Var, i2, ee0Var, 0);
                bl0Var.v = ((Boolean) obj).booleanValue();
                return bl0Var;
            default:
                bl0 bl0Var2 = new bl0(gl0Var, i2, ee0Var, 1);
                bl0Var2.v = ((Boolean) obj).booleanValue();
                return bl0Var2;
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        int i = this.t;
        y44 y44Var = y44.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        ee0 ee0Var = (ee0) obj2;
        switch (i) {
        }
        return ((bl0) create(bool, ee0Var)).invokeSuspend(y44Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            int r0 = r9.t
            int r1 = r9.x
            r2 = 0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            lf0 r4 = defpackage.lf0.a
            r5 = 1
            r6 = 2
            gl0 r7 = r9.w
            switch(r0) {
                case 0: goto L62;
                default: goto L10;
            }
        L10:
            int r0 = r9.u
            if (r0 == 0) goto L28
            if (r0 == r5) goto L22
            if (r0 != r6) goto L1e
            java.lang.Object r9 = r9.y
            defpackage.wx4.L(r10)
            goto L4d
        L1e:
            defpackage.xw.p(r3)
            goto L61
        L22:
            boolean r0 = r9.v
            defpackage.wx4.L(r10)
            goto L38
        L28:
            defpackage.wx4.L(r10)
            boolean r0 = r9.v
            r9.v = r0
            r9.u = r5
            java.lang.Object r10 = r7.i(r9)
            if (r10 != r4) goto L38
            goto L48
        L38:
            if (r0 == 0) goto L54
            fm1 r0 = r7.g()
            r9.y = r10
            r9.u = r6
            java.lang.Object r9 = r0.a(r9)
            if (r9 != r4) goto L4a
        L48:
            r2 = r4
            goto L61
        L4a:
            r8 = r10
            r10 = r9
            r9 = r8
        L4d:
            java.lang.Number r10 = (java.lang.Number) r10
            int r1 = r10.intValue()
            r10 = r9
        L54:
            bk0 r2 = new bk0
            if (r10 == 0) goto L5d
            int r9 = r10.hashCode()
            goto L5e
        L5d:
            r9 = 0
        L5e:
            r2.<init>(r9, r1, r10)
        L61:
            return r2
        L62:
            int r0 = r9.u
            if (r0 == 0) goto L80
            if (r0 == r5) goto L78
            if (r0 != r6) goto L74
            boolean r0 = r9.v
            java.lang.Object r9 = r9.y
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            defpackage.wx4.L(r10)
            goto Laa
        L74:
            defpackage.xw.p(r3)
            goto Lc0
        L78:
            boolean r0 = r9.v
            defpackage.wx4.L(r10)     // Catch: java.lang.Throwable -> L7e
            goto L90
        L7e:
            r10 = move-exception
            goto L93
        L80:
            defpackage.wx4.L(r10)
            boolean r0 = r9.v
            r9.v = r0     // Catch: java.lang.Throwable -> L7e
            r9.u = r5     // Catch: java.lang.Throwable -> L7e
            java.lang.Object r10 = defpackage.gl0.f(r7, r0, r9)     // Catch: java.lang.Throwable -> L7e
            if (r10 != r4) goto L90
            goto La5
        L90:
            vq3 r10 = (defpackage.vq3) r10     // Catch: java.lang.Throwable -> L7e
            goto Lb7
        L93:
            if (r0 == 0) goto Lb1
            fm1 r1 = r7.g()
            r9.y = r10
            r9.v = r0
            r9.u = r6
            java.lang.Object r9 = r1.a(r9)
            if (r9 != r4) goto La7
        La5:
            r2 = r4
            goto Lc0
        La7:
            r8 = r10
            r10 = r9
            r9 = r8
        Laa:
            java.lang.Number r10 = (java.lang.Number) r10
            int r1 = r10.intValue()
            r10 = r9
        Lb1:
            g13 r9 = new g13
            r9.<init>(r10, r1)
            r10 = r9
        Lb7:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)
            gm2 r2 = new gm2
            r2.<init>(r10, r9)
        Lc0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
