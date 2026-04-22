package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f71 extends ei2 {
    public final /* synthetic */ m71 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f71(m71 m71Var) {
        super(false);
        this.W = m71Var;
    }

    @Override // defpackage.ei2
    public final void handleOnBackPressed() {
        m71 m71Var = this.W;
        m71Var.y(true);
        if (m71Var.h.isEnabled()) {
            m71Var.P();
        } else {
            m71Var.g.c();
        }
    }
}
