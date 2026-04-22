package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eh1 extends gh1 {
    public final /* synthetic */ int d;
    public final yy e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eh1(g63 g63Var, sh2 sh2Var, je0 je0Var, yy yyVar, int i) {
        super(g63Var, sh2Var, je0Var);
        this.d = i;
        this.e = yyVar;
    }

    @Override // defpackage.gh1
    public final Object a(qh2 qh2Var, Object[] objArr) throws Throwable {
        int i = this.d;
        yy yyVar = this.e;
        switch (i) {
            case 0:
                return yyVar.h(qh2Var);
            default:
                vy vyVar = (vy) yyVar.h(qh2Var);
                ee0 ee0Var = (ee0) objArr[objArr.length - 1];
                try {
                    rz rzVar = new rz(1, y25.t(ee0Var));
                    rzVar.t();
                    rzVar.v(new et1(vyVar, 2));
                    vyVar.b(new b93(27, rzVar));
                    return rzVar.s();
                } catch (Exception e) {
                    qg0.M(e, ee0Var);
                    return lf0.a;
                }
        }
    }
}
