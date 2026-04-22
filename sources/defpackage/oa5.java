package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oa5 extends mb5 {
    public final /* synthetic */ int e;
    public final /* synthetic */ a85 f;
    public final /* synthetic */ gc5 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa5(gc5 gc5Var, a85 a85Var, int i) {
        super(gc5Var, true);
        this.e = i;
        switch (i) {
            case 1:
                this.f = a85Var;
                Objects.requireNonNull(gc5Var);
                this.g = gc5Var;
                super(gc5Var, true);
                break;
            case 2:
                this.f = a85Var;
                Objects.requireNonNull(gc5Var);
                this.g = gc5Var;
                super(gc5Var, true);
                break;
            case 3:
                this.f = a85Var;
                Objects.requireNonNull(gc5Var);
                this.g = gc5Var;
                super(gc5Var, true);
                break;
            case 4:
                this.f = a85Var;
                Objects.requireNonNull(gc5Var);
                this.g = gc5Var;
                super(gc5Var, true);
                break;
            default:
                this.f = a85Var;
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
                g85Var.getGmpAppId(this.f);
                break;
            case 1:
                g85 g85Var2 = this.g.g;
                n95.j(g85Var2);
                g85Var2.getCachedAppInstanceId(this.f);
                break;
            case 2:
                g85 g85Var3 = this.g.g;
                n95.j(g85Var3);
                g85Var3.generateEventId(this.f);
                break;
            case 3:
                g85 g85Var4 = this.g.g;
                n95.j(g85Var4);
                g85Var4.getCurrentScreenName(this.f);
                break;
            default:
                g85 g85Var5 = this.g.g;
                n95.j(g85Var5);
                g85Var5.getCurrentScreenClass(this.f);
                break;
        }
    }

    @Override // defpackage.mb5
    public final void b() {
        int i = this.e;
        a85 a85Var = this.f;
        switch (i) {
            case 0:
                a85Var.s(null);
                break;
            case 1:
                a85Var.s(null);
                break;
            case 2:
                a85Var.s(null);
                break;
            case 3:
                a85Var.s(null);
                break;
            default:
                a85Var.s(null);
                break;
        }
    }
}
