package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jb5 extends mb5 {
    public final /* synthetic */ int e;
    public final /* synthetic */ qb5 f;
    public final /* synthetic */ gc5 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb5(gc5 gc5Var, qb5 qb5Var, int i) {
        super(gc5Var, true);
        this.e = i;
        switch (i) {
            case 1:
                this.f = qb5Var;
                Objects.requireNonNull(gc5Var);
                this.g = gc5Var;
                super(gc5Var, true);
                break;
            default:
                this.f = qb5Var;
                Objects.requireNonNull(gc5Var);
                this.g = gc5Var;
                break;
        }
    }

    @Override // defpackage.mb5
    public final void a() {
        switch (this.e) {
            case 0:
                g85 g85Var = this.g.g;
                n95.j(g85Var);
                g85Var.registerOnMeasurementEventListener(this.f);
                break;
            default:
                g85 g85Var2 = this.g.g;
                n95.j(g85Var2);
                g85Var2.unregisterOnMeasurementEventListener(this.f);
                break;
        }
    }
}
