package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m41 {
    public final xa0 a;
    public final ed b;
    public final mc2 c;
    public final mc2 d;
    public boolean e;

    public m41(xa0 xa0Var, ed edVar) {
        this.a = xa0Var;
        this.b = edVar;
        int i = gd3.a;
        this.c = new mc2();
        this.d = new mc2();
    }

    public final void a() {
        if (this.e) {
            return;
        }
        vc vcVar = new vc(0, this, m41.class, "invalidateNodes", "invalidateNodes()V", 0, 2);
        ec2 ec2Var = this.b.t0;
        if (ec2Var.g(vcVar) < 0) {
            ec2Var.a(vcVar);
        }
        this.e = true;
    }
}
