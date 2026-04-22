package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fl0 extends dv3 implements e91 {
    public t33 t;
    public int u;
    public /* synthetic */ Object v;
    public final /* synthetic */ t33 w;
    public final /* synthetic */ gl0 x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl0(t33 t33Var, gl0 gl0Var, Object obj, boolean z, ee0 ee0Var) {
        super(2, ee0Var);
        this.w = t33Var;
        this.x = gl0Var;
        this.y = obj;
        this.z = z;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        fl0 fl0Var = new fl0(this.w, this.x, this.y, this.z, ee0Var);
        fl0Var.v = obj;
        return fl0Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((fl0) create((yz0) obj, (ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0054, code lost:
    
        if (r6.b(r2, r8) == r7) goto L16;
     */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            int r0 = r8.u
            r1 = 0
            java.lang.Object r2 = r8.y
            gl0 r3 = r8.x
            t33 r4 = r8.w
            r5 = 2
            r6 = 1
            lf0 r7 = defpackage.lf0.a
            if (r0 == 0) goto L27
            if (r0 == r6) goto L1d
            if (r0 != r5) goto L17
            defpackage.wx4.L(r9)
            goto L57
        L17:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r1
        L1d:
            t33 r0 = r8.t
            java.lang.Object r6 = r8.v
            yz0 r6 = (defpackage.yz0) r6
            defpackage.wx4.L(r9)
            goto L42
        L27:
            defpackage.wx4.L(r9)
            java.lang.Object r9 = r8.v
            yz0 r9 = (defpackage.yz0) r9
            fm1 r0 = r3.g()
            r8.v = r9
            r8.t = r4
            r8.u = r6
            java.lang.Object r0 = r0.b(r8)
            if (r0 != r7) goto L3f
            goto L56
        L3f:
            r6 = r9
            r9 = r0
            r0 = r4
        L42:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r0.a = r9
            r8.v = r1
            r8.t = r1
            r8.u = r5
            java.lang.Object r9 = r6.b(r2, r8)
            if (r9 != r7) goto L57
        L56:
            return r7
        L57:
            boolean r8 = r8.z
            if (r8 == 0) goto L6f
            hl0 r8 = r3.h
            bk0 r9 = new bk0
            if (r2 == 0) goto L66
            int r0 = r2.hashCode()
            goto L67
        L66:
            r0 = 0
        L67:
            int r1 = r4.a
            r9.<init>(r0, r1, r2)
            r8.b(r9)
        L6f:
            y44 r8 = defpackage.y44.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
