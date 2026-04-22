package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class co3 extends h73 implements e91 {
    public long[] u;
    public int v;
    public int w;
    public int x;
    public /* synthetic */ Object y;
    public final /* synthetic */ do3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co3(do3 do3Var, ee0 ee0Var) {
        super(2, ee0Var);
        this.z = do3Var;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        co3 co3Var = new co3(this.z, ee0Var);
        co3Var.y = obj;
        return co3Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((co3) create((ig3) obj, (ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007e -> B:26:0x0093). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00bc -> B:37:0x00be). Please report as a decompilation issue!!! */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws java.lang.Throwable {
        /*
            r22 = this;
            r0 = r22
            do3 r1 = r0.z
            long r2 = r1.a
            long r4 = r1.c
            long r6 = r1.b
            int r8 = r0.x
            r9 = 0
            r12 = 64
            r13 = 3
            r14 = 2
            r16 = 0
            r18 = 1
            r10 = 1
            lf0 r11 = defpackage.lf0.a
            if (r8 == 0) goto L4b
            if (r8 == r10) goto L3c
            if (r8 == r14) goto L32
            if (r8 != r13) goto L2c
            int r1 = r0.v
            java.lang.Object r6 = r0.y
            ig3 r6 = (defpackage.ig3) r6
            defpackage.wx4.L(r23)
            r7 = r13
            goto Lbe
        L2c:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r0)
            return r9
        L32:
            int r1 = r0.v
            java.lang.Object r8 = r0.y
            ig3 r8 = (defpackage.ig3) r8
            defpackage.wx4.L(r23)
            goto L93
        L3c:
            int r1 = r0.w
            int r8 = r0.v
            long[] r15 = r0.u
            java.lang.Object r13 = r0.y
            ig3 r13 = (defpackage.ig3) r13
            defpackage.wx4.L(r23)
            int r8 = r8 + r10
            goto L59
        L4b:
            defpackage.wx4.L(r23)
            java.lang.Object r8 = r0.y
            r13 = r8
            ig3 r13 = (defpackage.ig3) r13
            long[] r15 = r1.d
            if (r15 == 0) goto L70
            int r1 = r15.length
            r8 = 0
        L59:
            if (r8 >= r1) goto L70
            r2 = r15[r8]
            java.lang.Long r4 = new java.lang.Long
            r4.<init>(r2)
            r0.y = r13
            r0.u = r15
            r0.v = r8
            r0.w = r1
            r0.x = r10
            r13.d(r4, r0)
            return r11
        L70:
            int r1 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r1 == 0) goto L96
            r8 = r13
            r1 = 0
        L76:
            if (r1 >= r12) goto L95
            long r20 = r18 << r1
            long r20 = r6 & r20
            int r13 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r13 == 0) goto L93
            long r2 = (long) r1
            long r4 = r4 + r2
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r4)
            r0.y = r8
            r0.u = r9
            r0.v = r1
            r0.x = r14
            r8.d(r2, r0)
            return r11
        L93:
            int r1 = r1 + r10
            goto L76
        L95:
            r13 = r8
        L96:
            int r1 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r1 == 0) goto Lc1
            r6 = r13
            r15 = 0
        L9c:
            if (r15 >= r12) goto Lc1
            long r7 = r18 << r15
            long r7 = r7 & r2
            int r1 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r1 == 0) goto Lbc
            long r1 = (long) r15
            long r4 = r4 + r1
            r1 = 64
            long r4 = r4 + r1
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r4)
            r0.y = r6
            r0.u = r9
            r0.v = r15
            r7 = 3
            r0.x = r7
            r6.d(r1, r0)
            return r11
        Lbc:
            r7 = 3
            r1 = r15
        Lbe:
            int r15 = r1 + 1
            goto L9c
        Lc1:
            y44 r0 = defpackage.y44.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.co3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
