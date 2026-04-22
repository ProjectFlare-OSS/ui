package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ez extends n2 {
    public final /* synthetic */ fz h;

    public ez(fz fzVar) {
        this.h = fzVar;
    }

    @Override // defpackage.n2
    public final String i() {
        dz dzVar = (dz) this.h.a.get();
        if (dzVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + dzVar.a + "]";
    }
}
