package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sq extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public int u;
    public final /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq(kv kvVar, int i, ee0 ee0Var) {
        super(2, ee0Var);
        this.t = 8;
        this.v = kvVar;
        this.u = i;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        Object obj2 = this.v;
        switch (i) {
            case 0:
                return new sq((tq) obj2, ee0Var, 0);
            case 1:
                return new sq((q7) obj2, ee0Var, 1);
            case 2:
                return new sq((d23) obj2, ee0Var, 2);
            case 3:
                return new sq((pt) obj2, ee0Var, 3);
            case 4:
                return new sq((kn1) obj2, ee0Var, 4);
            case 5:
                return new sq((do1) obj2, ee0Var, 5);
            case 6:
                return new sq((x52) obj2, ee0Var, 6);
            case 7:
                return new sq((q70) obj2, ee0Var, 7);
            case 8:
                return new sq((kv) obj2, this.u, ee0Var);
            default:
                return new sq((nz4) obj2, ee0Var, 9);
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.t;
        y44 y44Var = y44.a;
        kf0 kf0Var = (kf0) obj;
        ee0 ee0Var = (ee0) obj2;
        switch (i) {
            case 0:
                return ((sq) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
            case 1:
                return ((sq) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
            case 2:
                return ((sq) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
            case 3:
                return ((sq) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
            case 4:
                return ((sq) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
            case 5:
                return ((sq) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
            case 6:
                return ((sq) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
            case 7:
                return ((sq) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
            case 8:
                ((sq) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
                return y44Var;
            default:
                return new sq((nz4) this.v, ee0Var, 9).invokeSuspend(y44Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x021a, code lost:
    
        if (defpackage.cf1.u(r7, r15, r1, r5, r14) == r4) goto L130;
     */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sq.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sq(Object obj, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.v = obj;
    }
}
