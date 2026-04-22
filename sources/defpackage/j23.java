package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j23 implements vd0 {
    public final /* synthetic */ int a = 1;
    public final String b;
    public final dg c;
    public final boolean d;
    public final mg e;
    public final Object f;

    public j23(String str, dg dgVar, dg dgVar2, kg kgVar, boolean z) {
        this.b = str;
        this.c = dgVar;
        this.e = dgVar2;
        this.f = kgVar;
        this.d = z;
    }

    @Override // defpackage.vd0
    public final md0 a(u12 u12Var, f12 f12Var, pr prVar) {
        switch (this.a) {
            case 0:
                return new i23(u12Var, prVar, this);
            default:
                return new m53(u12Var, prVar, this);
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "RectangleShape{position=" + this.e + ", size=" + ((mg) this.f) + '}';
            default:
                return super.toString();
        }
    }

    public j23(String str, mg mgVar, cg cgVar, dg dgVar, boolean z) {
        this.b = str;
        this.e = mgVar;
        this.f = cgVar;
        this.c = dgVar;
        this.d = z;
    }
}
