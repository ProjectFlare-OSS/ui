package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x13 {
    public ca0 a;
    public int b;
    public pb c;
    public e91 d;
    public int e;
    public dc2 f;
    public lc2 g;

    public x13(ca0 ca0Var) {
        this.a = ca0Var;
    }

    public final boolean a() {
        if (this.a != null) {
            pb pbVar = this.c;
            if (pbVar != null ? pbVar.a() : false) {
                return true;
            }
        }
        return false;
    }

    public final in1 b(Object obj) {
        in1 in1VarN;
        ca0 ca0Var = this.a;
        return (ca0Var == null || (in1VarN = ca0Var.n(this, obj)) == null) ? in1.a : in1VarN;
    }

    public final void c() {
        ca0 ca0Var = this.a;
        if (ca0Var != null) {
            ca0Var.o = true;
            ca0Var.r.h();
        }
        this.a = null;
        this.f = null;
        this.g = null;
        this.d = null;
    }

    public final void d(boolean z) {
        int i = this.b;
        this.b = z ? i | 32 : i & (-33);
    }
}
