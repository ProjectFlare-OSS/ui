package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sf2 {
    public w92 a;
    public int b;
    public wc2 c;
    public wc2 d;
    public boolean e;
    public final /* synthetic */ eo f;

    public sf2(eo eoVar, w92 w92Var, int i, wc2 wc2Var, wc2 wc2Var2, boolean z) {
        this.f = eoVar;
        this.a = w92Var;
        this.b = i;
        this.c = wc2Var;
        this.d = wc2Var2;
        this.e = z;
    }

    public final boolean a(int i, int i2) {
        wc2 wc2Var = this.c;
        int i3 = this.b;
        v92 v92Var = (v92) wc2Var.a[i + i3];
        v92 v92Var2 = (v92) this.d.a[i3 + i2];
        return um1.d(v92Var, v92Var2) || v92Var.getClass() == v92Var2.getClass();
    }
}
