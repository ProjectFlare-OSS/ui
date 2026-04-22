package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qk0 extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public int u;
    public final /* synthetic */ gl0 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qk0(gl0 gl0Var, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.v = gl0Var;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        gl0 gl0Var = this.v;
        switch (i) {
            case 0:
                return new qk0(gl0Var, ee0Var, 0);
            case 1:
                return new qk0(gl0Var, ee0Var, 1);
            default:
                return new qk0(gl0Var, ee0Var, 2);
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        int i = this.t;
        y44 y44Var = y44.a;
        switch (i) {
        }
        return ((qk0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        if (r11 == r7) goto L22;
     */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            r10 = this;
            int r0 = r10.t
            y44 r1 = defpackage.y44.a
            r2 = -1
            r3 = 0
            r4 = 2
            r5 = 0
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            lf0 r7 = defpackage.lf0.a
            gl0 r8 = r10.v
            r9 = 1
            switch(r0) {
                case 0: goto L9d;
                case 1: goto L57;
                default: goto L12;
            }
        L12:
            hl0 r0 = r8.h
            int r1 = r10.u
            if (r1 == 0) goto L2a
            if (r1 == r9) goto L24
            if (r1 != r4) goto L20
            defpackage.wx4.L(r11)
            goto L4d
        L20:
            defpackage.xw.p(r6)
            goto L56
        L24:
            defpackage.wx4.L(r11)     // Catch: java.lang.Throwable -> L28
            goto L43
        L28:
            r10 = move-exception
            goto L51
        L2a:
            defpackage.wx4.L(r11)
            vq3 r11 = r0.a()
            boolean r11 = r11 instanceof defpackage.j01
            if (r11 == 0) goto L3a
            vq3 r5 = r0.a()
            goto L56
        L3a:
            r10.u = r9     // Catch: java.lang.Throwable -> L28
            java.lang.Object r11 = r8.h(r10)     // Catch: java.lang.Throwable -> L28
            if (r11 != r7) goto L43
            goto L4b
        L43:
            r10.u = r4
            java.lang.Object r11 = defpackage.gl0.e(r8, r3, r10)
            if (r11 != r7) goto L4d
        L4b:
            r5 = r7
            goto L56
        L4d:
            r5 = r11
            vq3 r5 = (defpackage.vq3) r5
            goto L56
        L51:
            g13 r5 = new g13
            r5.<init>(r10, r2)
        L56:
            return r5
        L57:
            int r0 = r10.u
            if (r0 == 0) goto L6c
            if (r0 == r9) goto L68
            if (r0 != r4) goto L63
            defpackage.wx4.L(r11)
            goto L9c
        L63:
            defpackage.xw.p(r6)
            r1 = r5
            goto L9c
        L68:
            defpackage.wx4.L(r11)
            goto L82
        L6c:
            defpackage.wx4.L(r11)
            o14 r11 = r8.i
            r10.u = r9
            java.lang.Object r11 = r11.c
            q70 r11 = (defpackage.q70) r11
            java.lang.Object r11 = r11.s(r10)
            if (r11 != r7) goto L7e
            goto L7f
        L7e:
            r11 = r1
        L7f:
            if (r11 != r7) goto L82
            goto L9b
        L82:
            fm1 r11 = r8.g()
            i31 r11 = r11.e()
            i31 r11 = defpackage.ow.e(r11, r2)
            xk0 r0 = new xk0
            r0.<init>(r3, r8)
            r10.u = r4
            java.lang.Object r10 = r11.collect(r0, r10)
            if (r10 != r7) goto L9c
        L9b:
            r1 = r7
        L9c:
            return r1
        L9d:
            int r0 = r10.u
            if (r0 == 0) goto Lac
            if (r0 != r9) goto La7
            defpackage.wx4.L(r11)
            goto Lb8
        La7:
            defpackage.xw.p(r6)
            r1 = r5
            goto Lb8
        Lac:
            defpackage.wx4.L(r11)
            r10.u = r9
            java.lang.Object r10 = defpackage.gl0.d(r8, r10)
            if (r10 != r7) goto Lb8
            r1 = r7
        Lb8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
