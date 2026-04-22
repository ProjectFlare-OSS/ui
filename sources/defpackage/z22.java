package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z22 implements x82 {
    public x82[] a;

    @Override // defpackage.x82
    public final d13 a(Class cls) {
        for (x82 x82Var : this.a) {
            if (x82Var.b(cls)) {
                return x82Var.a(cls);
            }
        }
        ki4.t("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.x82
    public final boolean b(Class cls) {
        for (x82 x82Var : this.a) {
            if (x82Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
