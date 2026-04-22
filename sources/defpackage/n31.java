package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n31 implements i31 {
    public final /* synthetic */ i31 a;
    public final /* synthetic */ f91 b;

    public n31(i31 i31Var, f91 f91Var) {
        this.a = i31Var;
        this.b = f91Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.i31
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(defpackage.j31 r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.m31
            if (r0 == 0) goto L13
            r0 = r10
            m31 r0 = (defpackage.m31) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            m31 r0 = new m31
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.t
            int r1 = r0.u
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            lf0 r6 = defpackage.lf0.a
            if (r1 == 0) goto L51
            if (r1 == r4) goto L42
            if (r1 == r3) goto L3a
            if (r1 != r2) goto L34
            java.lang.Object r8 = r0.w
            sb3 r8 = (defpackage.sb3) r8
            defpackage.wx4.L(r10)     // Catch: java.lang.Throwable -> L32
            goto L7c
        L32:
            r9 = move-exception
            goto L84
        L34:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r5
        L3a:
            java.lang.Object r8 = r0.w
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            defpackage.wx4.L(r10)
            goto L9c
        L42:
            j31 r9 = r0.x
            java.lang.Object r8 = r0.w
            n31 r8 = (defpackage.n31) r8
            defpackage.wx4.L(r10)     // Catch: java.lang.Throwable -> L4c
            goto L63
        L4c:
            r9 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
            goto L88
        L51:
            defpackage.wx4.L(r10)
            i31 r10 = r8.a     // Catch: java.lang.Throwable -> L4c
            r0.w = r8     // Catch: java.lang.Throwable -> L4c
            r0.x = r9     // Catch: java.lang.Throwable -> L4c
            r0.u = r4     // Catch: java.lang.Throwable -> L4c
            java.lang.Object r10 = r10.collect(r9, r0)     // Catch: java.lang.Throwable -> L4c
            if (r10 != r6) goto L63
            goto L9b
        L63:
            sb3 r10 = new sb3
            ye0 r1 = r0.getContext()
            r10.<init>(r9, r1)
            f91 r8 = r8.b     // Catch: java.lang.Throwable -> L82
            r0.w = r10     // Catch: java.lang.Throwable -> L82
            r0.x = r5     // Catch: java.lang.Throwable -> L82
            r0.u = r2     // Catch: java.lang.Throwable -> L82
            java.lang.Object r8 = r8.invoke(r10, r5, r0)     // Catch: java.lang.Throwable -> L82
            if (r8 != r6) goto L7b
            goto L9b
        L7b:
            r8 = r10
        L7c:
            r8.releaseIntercepted()
            y44 r8 = defpackage.y44.a
            return r8
        L82:
            r9 = move-exception
            r8 = r10
        L84:
            r8.releaseIntercepted()
            throw r9
        L88:
            rz3 r10 = new rz3
            r10.<init>(r8)
            f91 r9 = r9.b
            r0.w = r8
            r0.x = r5
            r0.u = r3
            java.lang.Object r9 = defpackage.jg0.f(r10, r9, r8, r0)
            if (r9 != r6) goto L9c
        L9b:
            return r6
        L9c:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n31.collect(j31, ee0):java.lang.Object");
    }
}
