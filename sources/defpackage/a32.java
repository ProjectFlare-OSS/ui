package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a32 implements y82 {
    public y82[] a;

    @Override // defpackage.y82
    public final e13 a(Class cls) {
        for (y82 y82Var : this.a) {
            if (y82Var.b(cls)) {
                return y82Var.a(cls);
            }
        }
        ki4.t("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.y82
    public final boolean b(Class cls) {
        for (y82 y82Var : this.a) {
            if (y82Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
