package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m34 extends dv3 implements e91 {
    public final /* synthetic */ ah2[] A;
    public final /* synthetic */ n34 B;
    public final /* synthetic */ s14 C;
    public ah2[] t;
    public n34 u;
    public s14 v;
    public int w;
    public int x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m34(ah2[] ah2VarArr, n34 n34Var, s14 s14Var, ee0 ee0Var) {
        super(2, ee0Var);
        this.A = ah2VarArr;
        this.B = n34Var;
        this.C = s14Var;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        return new m34(this.A, this.B, this.C, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((m34) create((oq2) obj, (ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        if (defpackage.n34.c(r7, r6, r12, r11) == r10) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0057, code lost:
    
        r5 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:27:0x0073). Please report as a decompilation issue!!! */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            r11 = this;
            int r0 = r11.z
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L21
            if (r0 == r3) goto Lb
            if (r0 != r2) goto L1b
        Lb:
            int r0 = r11.y
            int r4 = r11.x
            int r5 = r11.w
            s14 r6 = r11.v
            n34 r7 = r11.u
            ah2[] r8 = r11.t
            defpackage.wx4.L(r12)
            goto L57
        L1b:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r11)
            return r1
        L21:
            defpackage.wx4.L(r12)
            ah2[] r12 = r11.A
            int r0 = r12.length
            r4 = 0
            n34 r5 = r11.B
            s14 r6 = r11.C
            r8 = r12
            r12 = r4
            r7 = r5
        L2f:
            if (r4 >= r0) goto L75
            r5 = r8[r4]
            int r9 = r12 + 1
            int r5 = r5.ordinal()
            if (r5 == 0) goto L72
            lf0 r10 = defpackage.lf0.a
            if (r5 == r3) goto L5d
            if (r5 != r2) goto L59
            r11.t = r8
            r11.u = r7
            r11.v = r6
            r11.w = r9
            r11.x = r4
            r11.y = r0
            r11.z = r2
            java.lang.Object r12 = defpackage.n34.d(r7, r6, r12, r11)
            if (r12 != r10) goto L56
            goto L71
        L56:
            r5 = r9
        L57:
            r12 = r5
            goto L73
        L59:
            defpackage.ki4.a()
            return r1
        L5d:
            r11.t = r8
            r11.u = r7
            r11.v = r6
            r11.w = r9
            r11.x = r4
            r11.y = r0
            r11.z = r3
            java.lang.Object r12 = defpackage.n34.c(r7, r6, r12, r11)
            if (r12 != r10) goto L56
        L71:
            return r10
        L72:
            r12 = r9
        L73:
            int r4 = r4 + r3
            goto L2f
        L75:
            y44 r11 = defpackage.y44.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m34.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
