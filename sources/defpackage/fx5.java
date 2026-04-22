package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fx5 extends wr5 {
    public final /* synthetic */ tx5 h;

    public fx5(tx5 tx5Var) {
        this.h = tx5Var;
    }

    @Override // defpackage.wr5
    public final String c() {
        jt5 jt5Var = (jt5) this.h.a.get();
        return jt5Var == null ? "Completer object has been garbage collected, future will fail soon" : s82.q("tag=[", String.valueOf(jt5Var.a), "]");
    }
}
