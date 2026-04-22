package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z31 implements j31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ v33 b;

    public /* synthetic */ z31(v33 v33Var, int i) {
        this.a = i;
        this.b = v33Var;
    }

    @Override // defpackage.j31
    public final Object emit(Object obj, ee0 ee0Var) {
        int i = this.a;
        v33 v33Var = this.b;
        switch (i) {
            case 0:
                v33Var.a = obj;
                throw new g(this);
            default:
                v33Var.a = obj;
                throw new g(this);
        }
    }
}
