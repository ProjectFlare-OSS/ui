package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t53 extends v53 {
    public final /* synthetic */ int a = 0;
    public final e72 b;
    public final Object c;

    public t53(e72 e72Var, ly lyVar) {
        this.b = e72Var;
        this.c = lyVar;
    }

    @Override // defpackage.v53
    public final long a() {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                return ((ly) obj).a();
            default:
                return ((v53) obj).a();
        }
    }

    @Override // defpackage.v53
    public final e72 b() {
        switch (this.a) {
        }
        return this.b;
    }

    @Override // defpackage.v53
    public final void c(ox oxVar) {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                oxVar.getClass();
                oxVar.S((ly) obj);
                break;
            default:
                ((v53) obj).c(oxVar);
                break;
        }
    }

    public t53(v53 v53Var, e72 e72Var) {
        this.c = v53Var;
        this.b = e72Var;
    }
}
