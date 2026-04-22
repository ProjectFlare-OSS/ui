package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cv3 implements rb3 {
    public final e81 a;
    public final String b;
    public boolean c;

    public cv3(e81 e81Var, String str) {
        this.a = e81Var;
        this.b = str;
    }

    public final void b() {
        if (this.c) {
            sg0.e0(21, "statement is closed");
            throw null;
        }
    }

    @Override // defpackage.rb3
    public void k() {
        b();
    }

    @Override // defpackage.rb3
    public void reset() {
        b();
    }
}
