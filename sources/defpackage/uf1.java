package defpackage;

import com.tombayley.volumepanel.room.AppDatabase;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uf1 extends ta4 {
    public final jc4 b;
    public final yl3 c;
    public final yl3 d;
    public final aw3 e;
    public AppDatabase f;
    public final s73 g;

    public uf1(jc4 jc4Var) {
        jc4Var.getClass();
        this.b = jc4Var;
        this.c = new yl3(2);
        this.d = new yl3("ca-app-pub-3982333830511491/2245736537");
        this.e = new aw3(new r5(8));
        this.g = (s73) y25.r().j();
    }

    @Override // defpackage.ta4
    public final void b() {
        this.c.f();
        this.d.f();
    }

    public final wb2 c() {
        return (wb2) this.e.getValue();
    }

    public final boolean d() {
        return this.b.b.a;
    }

    public final wb2 e() {
        return dk0.g(this.b.b());
    }

    public final void f(zk3 zk3Var) {
        nm0 nm0Var = pp0.a;
        mk5.T(cb1.a, v22.a, new i5(this, zk3Var, (ee0) null, 17), 2);
    }
}
