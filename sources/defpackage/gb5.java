package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gb5 extends mb5 {
    public final /* synthetic */ boolean e;
    public final /* synthetic */ gc5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb5(gc5 gc5Var, boolean z) {
        super(gc5Var, true);
        this.e = z;
        Objects.requireNonNull(gc5Var);
        this.f = gc5Var;
    }

    @Override // defpackage.mb5
    public final void a() {
        g85 g85Var = this.f.g;
        n95.j(g85Var);
        g85Var.setDataCollectionEnabled(this.e);
    }
}
