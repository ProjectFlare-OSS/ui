package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e41 extends dv3 implements e91 {
    public /* synthetic */ int t;

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        e41 e41Var = new e41(2, ee0Var);
        e41Var.t = ((Number) obj).intValue();
        return e41Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((e41) create(Integer.valueOf(((Number) obj).intValue()), (ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        return Boolean.valueOf(this.t > 0);
    }
}
