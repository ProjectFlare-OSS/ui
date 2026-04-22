package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class za5 extends mb5 {
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ a85 h;
    public final /* synthetic */ gc5 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za5(gc5 gc5Var, String str, String str2, boolean z, a85 a85Var) {
        super(gc5Var, true);
        this.e = str;
        this.f = str2;
        this.g = z;
        this.h = a85Var;
        Objects.requireNonNull(gc5Var);
        this.i = gc5Var;
    }

    @Override // defpackage.mb5
    public final void a() {
        g85 g85Var = this.i.g;
        n95.j(g85Var);
        g85Var.getUserProperties(this.e, this.f, this.g, this.h);
    }

    @Override // defpackage.mb5
    public final void b() {
        this.h.s(null);
    }
}
