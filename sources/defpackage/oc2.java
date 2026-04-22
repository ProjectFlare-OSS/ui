package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oc2 extends h73 implements e91 {
    public int A;
    public long B;
    public int C;
    public /* synthetic */ Object D;
    public final /* synthetic */ pc2 E;
    public final /* synthetic */ na1 F;
    public na1 u;
    public pc2 v;
    public long[] w;
    public int x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc2(pc2 pc2Var, na1 na1Var, ee0 ee0Var) {
        super(2, ee0Var);
        this.E = pc2Var;
        this.F = na1Var;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        oc2 oc2Var = new oc2(this.E, this.F, ee0Var);
        oc2Var.D = obj;
        return oc2Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((oc2) create((ig3) obj, (ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004f -> B:22:0x009f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0051 -> B:14:0x0064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006d -> B:19:0x0094). Please report as a decompilation issue!!! */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
        /*
            r20 = this;
            r0 = r20
            int r1 = r0.C
            r2 = 0
            r3 = 8
            r4 = 1
            if (r1 == 0) goto L2c
            if (r1 != r4) goto L25
            int r1 = r0.A
            int r5 = r0.z
            long r6 = r0.B
            int r8 = r0.y
            int r9 = r0.x
            long[] r10 = r0.w
            pc2 r11 = r0.v
            na1 r12 = r0.u
            java.lang.Object r13 = r0.D
            ig3 r13 = (defpackage.ig3) r13
            defpackage.wx4.L(r21)
            goto L94
        L25:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r0)
            r0 = 0
            return r0
        L2c:
            defpackage.wx4.L(r21)
            java.lang.Object r1 = r0.D
            ig3 r1 = (defpackage.ig3) r1
            pc2 r5 = r0.E
            mc2 r6 = r5.b
            long[] r6 = r6.a
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto La4
            na1 r8 = r0.F
            r9 = r2
        L41:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L9f
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r1
            r1 = r2
            r18 = r10
            r11 = r5
            r10 = r6
            r5 = r12
            r12 = r8
            r8 = r9
            r9 = r7
            r6 = r18
        L64:
            if (r1 >= r5) goto L97
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r6
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L94
            int r2 = r8 << 3
            int r2 = r2 + r1
            r12.b = r2
            mc2 r3 = r11.b
            java.lang.Object[] r3 = r3.b
            r2 = r3[r2]
            r0.D = r13
            r0.u = r12
            r0.v = r11
            r0.w = r10
            r0.x = r9
            r0.y = r8
            r0.B = r6
            r0.z = r5
            r0.A = r1
            r0.C = r4
            r13.d(r2, r0)
            lf0 r0 = defpackage.lf0.a
            return r0
        L94:
            long r6 = r6 >> r3
            int r1 = r1 + r4
            goto L64
        L97:
            if (r5 != r3) goto La4
            r7 = r9
            r6 = r10
            r5 = r11
            r1 = r13
            r9 = r8
            r8 = r12
        L9f:
            if (r9 == r7) goto La4
            int r9 = r9 + 1
            goto L41
        La4:
            y44 r0 = defpackage.y44.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
