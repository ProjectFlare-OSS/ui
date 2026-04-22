package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f54 extends bf0 {
    public static final f54 c = new f54();

    @Override // defpackage.bf0
    public final void U(ye0 ye0Var, Runnable runnable) {
        nm0.d.c.c(runnable, true, false);
    }

    @Override // defpackage.bf0
    public final void V(ye0 ye0Var, Runnable runnable) {
        nm0.d.c.c(runnable, true, true);
    }

    @Override // defpackage.bf0
    public final bf0 X(int i, String str) {
        z34.j(i);
        return i >= mx3.d ? str != null ? new gd2(this, str) : this : super.X(i, str);
    }

    @Override // defpackage.bf0
    public final String toString() {
        return "Dispatchers.IO";
    }
}
