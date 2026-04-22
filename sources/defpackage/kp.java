package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kp implements iz {
    public final jp[] a;

    public kp(jp[] jpVarArr) {
        this.a = jpVarArr;
    }

    public final void a() {
        for (jp jpVar : this.a) {
            vp0 vp0Var = jpVar.f;
            if (vp0Var == null) {
                um1.w("handle");
                throw null;
            }
            vp0Var.a();
        }
    }

    @Override // defpackage.iz
    public final void b(Throwable th) {
        a();
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
