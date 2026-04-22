package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ff3 {
    public final Object a;
    public final f91 b;
    public final f91 c;
    public final Object d;
    public final dv3 e;
    public final f91 f;
    public Object g;
    public int h = -1;
    public final /* synthetic */ hf3 i;

    public ff3(hf3 hf3Var, Object obj, f91 f91Var, f91 f91Var2, n9 n9Var, dv3 dv3Var, f91 f91Var3) {
        this.i = hf3Var;
        this.a = obj;
        this.b = f91Var;
        this.c = f91Var2;
        this.d = n9Var;
        this.e = dv3Var;
        this.f = f91Var3;
    }

    public final void a() {
        Object obj = this.g;
        if (obj instanceof cf3) {
            ((cf3) obj).h(this.h, this.i.a);
            return;
        }
        vp0 vp0Var = obj instanceof vp0 ? (vp0) obj : null;
        if (vp0Var != null) {
            vp0Var.a();
        }
    }
}
