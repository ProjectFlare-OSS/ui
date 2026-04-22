package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b32 implements z82 {
    public z82[] a;

    @Override // defpackage.z82
    public final f13 a(Class cls) {
        for (z82 z82Var : this.a) {
            if (z82Var.b(cls)) {
                return z82Var.a(cls);
            }
        }
        ki4.t("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.z82
    public final boolean b(Class cls) {
        for (z82 z82Var : this.a) {
            if (z82Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
