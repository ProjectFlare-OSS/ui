package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o01 extends dv3 implements e91 {
    public final /* synthetic */ xp2 A;
    public final /* synthetic */ xp2 B;
    public long t;
    public int u;
    public /* synthetic */ Object v;
    public final /* synthetic */ k01 w;
    public final /* synthetic */ mq2 x;
    public final /* synthetic */ sc2 y;
    public final /* synthetic */ xp2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o01(k01 k01Var, mq2 mq2Var, sc2 sc2Var, xp2 xp2Var, xp2 xp2Var2, xp2 xp2Var3, ee0 ee0Var) {
        super(2, ee0Var);
        this.w = k01Var;
        this.x = mq2Var;
        this.y = sc2Var;
        this.z = xp2Var;
        this.A = xp2Var2;
        this.B = xp2Var3;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        o01 o01Var = new o01(this.w, this.x, this.y, this.z, this.A, this.B, ee0Var);
        o01Var.v = obj;
        return o01Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((o01) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0265 A[LOOP:1: B:70:0x0263->B:71:0x0265, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02cc  */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r49) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 906
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o01.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
